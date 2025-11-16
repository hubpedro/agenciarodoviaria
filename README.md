# Sistema de Gestão para Agência Rodoviária

## 📋 Visão Geral

Sistema web completo desenvolvido como **MVP (Produto Mínimo Viável)** para uma pequena agência de viagens rodoviárias.

**Objetivo Principal:** Permitir que clientes selecionem seus assentos de forma interativa e que o administrador gerencie todas as operações da agência de forma eficiente.

---

## 🎯 Escopo do MVP

### 👤 Módulo Cliente (Interface Responsiva - PWA Instalável)

- [ ] **Autenticação**
  - [ ] Login com e-mail e senha
  - [ ] Funcionalidade de recuperação/troca de senha

- [ ] **Gestão de Viagem**
  - [ ] Visualização da seção "Minha próxima viagem"
  - [ ] Mapa visual de assentos com indicação clara de disponibilidade
  - [ ] Lista de passageiros associados à reserva

- [ ] **Seleção de Assentos**
  - [ ] Regra robusta: **1 passageiro = 1 assento**
  - [ ] Persistência em tempo real
  - [ ] Prevenção de conflitos de seleção simultânea

---

### 🔧 Módulo Admin (Painel de Gerenciamento)

> ⚠️ **Nota:** Interface não responsiva no MVP

#### CRUD de Clientes
- [ ] Criar, ler, atualizar e deletar clientes
- [ ] Gerenciamento de dados básicos
- [ ] Upload de foto do cliente

#### CRUD de Viagens
- [ ] Cadastro de destino
- [ ] Configuração de datas (partida e chegada)
- [ ] Definição de valor unitário da viagem

#### CRUD de Mapas de Assentos
- [ ] Criação de modelos de mapas (ex: 46 lugares 2x2)
- [ ] Configuração de linhas e colunas
- [ ] Identificação de assentos e corredores

#### CRUD de Reservas/Contratos
- [ ] **1.** Associação de viagem ao contrato
- [ ] **2.** Vinculação do mapa de assentos
- [ ] **3.** Definição do titular e quantidade de passageiros
- [ ] **4.** Cadastro de dependentes
- [ ] **5.** Cálculo automático do valor total da reserva
- [ ] **6.** Gestão do status de pagamento
- [ ] **7.** Upload de contrato em PDF
- [ ] **8.** Geração de relatório detalhado por viagem (PDF):
  - Número do assento
  - Nome do passageiro
  - Documentos do passageiro
  - Contato do passageiro

---

## 🛠️ Requisitos Técnicos

- [ ] Sistema desenvolvido como **PWA (Progressive Web Application)** instalável
- [ ] Suporte para até **3 acessos simultâneos** (baixa concorrência)
- [ ] Repositório de código completo
- [ ] Documentação detalhada para deploy

---

## ✅ Critérios de Aceite

- [ ] Seleção de assentos de ponta a ponta com proteção robusta contra conflitos
- [ ] Geração correta e precisa de relatórios em PDF por viagem
- [ ] Funcionalidade completa de upload e visualização de contratos em PDF
- [ ] Cálculo automático do valor total da reserva
- [ ] Capacidade de atualização do status de pagamento

---

## 📦 Entregáveis

- [ ] PWA publicado em ambiente de **homologação**
- [ ] PWA publicado em ambiente de **produção**
- [ ] Repositório de código completo
- [ ] Documentação detalhada (incluindo deploy e estrutura de dados)
- [ ] Rotina/template para geração de arquivos PDF
- [ ] Usuário administrador configurado com dados fictícios para testes

---

## 💻 Tecnologias Utilizadas

### Backend
- Java 17+
- Spring Boot
- Spring Data JPA
- Spring Security
- PostgreSQL / MySQL

### Frontend
- React / Angular / Vue.js (definir)
- PWA Service Workers

### Ferramentas
- Maven
- Docker
- Git

> **Justificativa das tecnologias:** [A ser preenchido]

---

## 🚀 Como Executar

```bash
# Clone o repositório
git clone [URL_DO_REPOSITORIO]

# Navegue até o diretório
cd agenciarodoviaria

# Execute o projeto
./mvnw spring-boot:run
```

---

## 📄 Licença

[Definir licença]

---

## 👥 Contribuidores

[Lista de contribuidores]