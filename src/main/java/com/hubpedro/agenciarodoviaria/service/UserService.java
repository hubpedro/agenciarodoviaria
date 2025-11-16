package com.hubpedro.agenciarodoviaria.service;

import com.hubpedro.agenciarodoviaria.exception.EntityNotFoundException;
import com.hubpedro.agenciarodoviaria.model.dto.UserDTO;
import com.hubpedro.agenciarodoviaria.model.entity.User;
import com.hubpedro.agenciarodoviaria.model.mapper.UserMapper;
import com.hubpedro.agenciarodoviaria.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service responsável pela lógica de negócio relacionada a usuários.
 * Implementa operações CRUD e regras de negócio específicas.
 */
@Service
@RequiredArgsConstructor // Lombok: gera construtor com campos final
@Slf4j // Lombok: adiciona logger automático
public class UserService {

    // Campos privados e final para imutabilidade
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    // TODO: Adicionar PasswordEncoder quando implementar Spring Security
    // private final PasswordEncoder passwordEncoder;

    /**
     * Cria um novo usuário no sistema.
     * Valida se email e CPF já não estão cadastrados.
     *
     * @param userDTO - Dados do usuário a ser criado
     * @return UserDTO com dados do usuário criado
     * @throws IllegalArgumentException se email ou CPF já existirem
     */
    @Transactional
    public UserDTO create(UserDTO userDTO) {
        log.info("Criando novo usuário com email: {}", userDTO.getEmail());

        // Validações de negócio
        validateEmailUnique(userDTO.getEmail());

        if (userDTO.getCpf() != null && !userDTO.getCpf().isBlank()) {
            validateCpfUnique(userDTO.getCpf());
        }

        // Conversão DTO -> Entity usando mapper
        User newUser = userMapper.toEntity(userDTO);

        // Define data de cadastro automaticamente
        newUser.setDataCadastro(LocalDateTime.now());

        // TODO: Criptografar senha quando implementar Security
        // newUser.setSenha(passwordEncoder.encode(userDTO.getSenha()));

        // Persiste no banco
        User savedUser = userRepository.save(newUser);

        log.info("Usuário criado com sucesso. ID: {}", savedUser.getId());

        // Retorna DTO (não expõe entidade diretamente)
        return userMapper.toDTO(savedUser);
    }

    /**
     * Busca um usuário por ID.
     *
     * @param id - ID do usuário
     * @return UserDTO com dados do usuário
     * @throws EntityNotFoundException se usuário não for encontrado
     */
    @Transactional(readOnly = true) // ReadOnly otimiza consultas
    public UserDTO findById(Long id) {
        log.debug("Buscando usuário com ID: {}", id);

        User user = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Usuário não encontrado com ID: " + id));

        return userMapper.toDTO(user);
    }

    /**
     * Busca um usuário por email.
     *
     * @param email - Email do usuário
     * @return UserDTO com dados do usuário
     * @throws EntityNotFoundException se usuário não for encontrado
     */
    @Transactional(readOnly = true)
    public UserDTO findByEmail(String email) {
        log.debug("Buscando usuário com email: {}", email);

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new EntityNotFoundException("Usuário não encontrado com email: " + email));

        return userMapper.toDTO(user);
    }

    /**
     * Lista todos os usuários (com paginação).
     *
     * @param pageable - Configuração de paginação
     * @return Page de UserDTO
     */
    @Transactional(readOnly = true)
    public Page<UserDTO> findAll(Pageable pageable) {
        log.debug("Listando todos os usuários - Página: {}", pageable.getPageNumber());

        return userRepository.findAll(pageable)
                .map(userMapper::toDTO); // Converte cada User em UserDTO
    }

    /**
     * Atualiza completamente um usuário (PUT).
     * Substitui todos os campos.
     *
     * @param id - ID do usuário a ser atualizado
     * @param userDTO - Novos dados do usuário
     * @return UserDTO atualizado
     * @throws EntityNotFoundException se usuário não for encontrado
     */
    @Transactional
    public UserDTO update(Long id, UserDTO userDTO) {
        log.info("Atualizando usuário ID: {}", id);

        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Usuário não encontrado com ID: " + id));

        // Valida email se foi alterado
        if (!existingUser.getEmail().equals(userDTO.getEmail())) {
            validateEmailUnique(userDTO.getEmail());
        }

        // Valida CPF se foi alterado
        if (userDTO.getCpf() != null && !userDTO.getCpf().equals(existingUser.getCpf())) {
            validateCpfUnique(userDTO.getCpf());
        }

        // Atualiza campos (preserva ID e dataCadastro)
        existingUser.setNome(userDTO.getNome());
        existingUser.setEmail(userDTO.getEmail());
        existingUser.setTelefone(userDTO.getTelefone());
        existingUser.setCpf(userDTO.getCpf());
        existingUser.setTipo(userDTO.getTipo());
        existingUser.setAtivo(userDTO.isAtivo());

        // Atualiza foto se fornecida
        if (userDTO.getFoto() != null) {
            existingUser.setFoto(userDTO.getFoto());
        }

        // Atualiza senha se fornecida (TODO: criptografar)
        if (userDTO.getSenha() != null && !userDTO.getSenha().isBlank()) {
            existingUser.setSenha(userDTO.getSenha());
            // TODO: existingUser.setSenha(passwordEncoder.encode(userDTO.getSenha()));
        }

        User updatedUser = userRepository.save(existingUser);
        log.info("Usuário atualizado com sucesso. ID: {}", updatedUser.getId());

        return userMapper.toDTO(updatedUser);
    }

    /**
     * Atualiza parcialmente um usuário (PATCH).
     * Atualiza apenas campos não-nulos do DTO.
     *
     * @param id - ID do usuário a ser atualizado
     * @param userDTO - Dados parciais do usuário
     * @return UserDTO atualizado
     * @throws EntityNotFoundException se usuário não for encontrado
     */
    @Transactional
    public UserDTO patch(Long id, UserDTO userDTO) {
        log.info("Atualizando parcialmente usuário ID: {}", id);

        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Usuário não encontrado com ID: " + id));

        // Atualiza apenas campos não-nulos
        if (userDTO.getNome() != null) {
            existingUser.setNome(userDTO.getNome());
        }

        if (userDTO.getEmail() != null && !userDTO.getEmail().equals(existingUser.getEmail())) {
            validateEmailUnique(userDTO.getEmail());
            existingUser.setEmail(userDTO.getEmail());
        }

        if (userDTO.getTelefone() != null) {
            existingUser.setTelefone(userDTO.getTelefone());
        }

        if (userDTO.getCpf() != null && !userDTO.getCpf().equals(existingUser.getCpf())) {
            validateCpfUnique(userDTO.getCpf());
            existingUser.setCpf(userDTO.getCpf());
        }

        if (userDTO.getTipo() != null) {
            existingUser.setTipo(userDTO.getTipo());
        }

        if (userDTO.getFoto() != null) {
            existingUser.setFoto(userDTO.getFoto());
        }

        if (userDTO.getSenha() != null && !userDTO.getSenha().isBlank()) {
            existingUser.setSenha(userDTO.getSenha());
            // TODO: existingUser.setSenha(passwordEncoder.encode(userDTO.getSenha()));
        }

        User updatedUser = userRepository.save(existingUser);
        log.info("Usuário parcialmente atualizado. ID: {}", updatedUser.getId());

        return userMapper.toDTO(updatedUser);
    }

    /**
     * Deleta logicamente um usuário (soft delete).
     * Marca como inativo ao invés de remover do banco.
     *
     * @param id - ID do usuário a ser desativado
     * @throws EntityNotFoundException se usuário não for encontrado
     */
    @Transactional
    public void delete(Long id) {
        log.info("Deletando (soft delete) usuário ID: {}", id);

        User user = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Usuário não encontrado com ID: " + id));

        // Soft delete: marca como inativo
        user.setAtivo(false);
        userRepository.save(user);

        log.info("Usuário marcado como inativo. ID: {}", id);
    }

    /**
     * Deleta permanentemente um usuário do banco (hard delete).
     * Use com cautela - preferir delete() para soft delete.
     *
     * @param id - ID do usuário a ser removido permanentemente
     * @throws EntityNotFoundException se usuário não for encontrado
     */
    @Transactional
    public void hardDelete(Long id) {
        log.warn("Deletando permanentemente usuário ID: {}", id);

        if (!userRepository.existsById(id)) {
            throw new EntityNotFoundException("Usuário não encontrado com ID: " + id);
        }

        userRepository.deleteById(id);
        log.info("Usuário removido permanentemente. ID: {}", id);
    }

    // ========== Métodos auxiliares privados ==========

    /**
     * Valida se o email já está cadastrado.
     *
     * @param email - Email a ser validado
     * @throws IllegalArgumentException se email já existir
     */
    private void validateEmailUnique(String email) {
        if (userRepository.existsByEmail(email)) {
            log.warn("Tentativa de cadastrar email duplicado: {}", email);
            throw new IllegalArgumentException("Email já cadastrado: " + email);
        }
    }

    /**
     * Valida se o CPF já está cadastrado.
     *
     * @param cpf - CPF a ser validado
     * @throws IllegalArgumentException se CPF já existir
     */
    private void validateCpfUnique(String cpf) {
        if (userRepository.findByCpf(cpf).isPresent()) {
            log.warn("Tentativa de cadastrar CPF duplicado: {}", cpf);
            throw new IllegalArgumentException("CPF já cadastrado: " + cpf);
        }
    }
}
