# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

This is an MVP web system for a small bus travel agency (Agência Rodoviária) that allows clients to interactively select seats and administrators to manage all agency operations.

**Key Requirements:**
- PWA (Progressive Web Application) for client interface
- Support for up to 3 simultaneous accesses (low concurrency)
- Critical business rule: **1 passenger = 1 seat** with robust conflict prevention
- Real-time seat selection persistence
- PDF report generation and contract upload functionality

## Technology Stack

- **Backend:** Spring Boot 3.5.7 with Java 25
- **Database:** PostgreSQL (production), H2 (development)
- **ORM:** Spring Data JPA
- **Build Tool:** Maven (use `./mvnw` wrapper)
- **Utilities:** Lombok for boilerplate reduction

## Common Commands

### Running the Application
```bash
# Run with Maven wrapper (recommended)
./mvnw spring-boot:run

# On Windows
mvnw.cmd spring-boot:run
```

### Building
```bash
# Clean and package
./mvnw clean package

# Skip tests
./mvnw clean package -DskipTests
```

### Testing
```bash
# Run all tests
./mvnw test

# Run specific test class
./mvnw test -Dtest=ClassNameTest

# Run specific test method
./mvnw test -Dtest=ClassNameTest#methodName
```

### Database
- H2 Console (when using H2): http://localhost:8080/h2-console
- Configure database connection in `src/main/resources/application.properties`

## Domain Model Architecture

The system is built around a seat reservation workflow with the following core entities:

### Core Entity Relationships

```
Usuario (User)
  └─> Reserva (Reservation) [as titular/holder]
        ├─> Viagem (Trip)
        │     └─> MapaAssento (Seat Map)
        │           └─> ConfiguracaoAssento (Seat Configuration)
        │
        └─> Passageiro (Passenger) [1 to many]
              └─> AssentoReservado (Reserved Seat) [1 to 1]
```

### Key Entities

**MapaAssento (Seat Map)**
- Template/blueprint for bus seat layouts
- Defines rows, columns, and total capacity
- Contains ConfiguracaoAssento items that specify which positions are seats vs. corridors
- Reusable across multiple trips
- Location: `src/main/java/com/hubpedro/agenciarodoviaria/model/entity/MapaAssento.java`

**ConfiguracaoAssento (Seat Configuration)**
- Defines individual positions within a MapaAssento
- Each position has: line, column, identifier (e.g., "A1"), and TipoPosicao (ASSENTO, CORREDOR, VAZIO)
- The `disponivel` flag indicates if a seat position can be used
- Location: `src/main/java/com/hubpedro/agenciarodoviaria/model/entity/ConfiguracaoAssento.java`

**Viagem (Trip)**
- Represents a specific bus trip with origin, destination, departure/arrival times
- Links to a MapaAssento to define available seats
- Has a `valorUnitario` (unit price) for pricing calculations
- StatusViagem enum: tracks trip status
- Location: `src/main/java/com/hubpedro/agenciarodoviaria/model/entity/Viagem.java`

**Reserva (Reservation)**
- The contract/booking made by a titular (Usuario)
- Contains multiple Passageiros (passengers)
- Stores `valorTotal` (total value), `statusPagamento` (payment status)
- Can store `contratoAssinado` (signed contract) as binary PDF
- Location: `src/main/java/com/hubpedro/agenciarodoviaria/model/entity/Reserva.java`

**Passageiro (Passenger)**
- Individual passenger within a Reserva
- Contains personal information (nome, cpf, rg, etc.)
- TipoPassageiro enum: TITULAR or DEPENDENTE
- Links to exactly one AssentoReservado (enforcing the 1:1 rule)
- Location: `src/main/java/com/hubpedro/agenciarodoviaria/model/entity/Passageiro.java`

**AssentoReservado (Reserved Seat)**
- Represents the actual seat reservation for a specific trip
- Links to: Viagem, Reserva, and Passageiro (1:1 relationship)
- Has unique constraint on (viagem_id, identificador) to prevent double-booking
- Uses `@Version` for optimistic locking (concurrency control)
- StatusAssento enum: LIVRE, RESERVADO, BLOQUEADO
- Location: `src/main/java/com/hubpedro/agenciarodoviaria/model/entity/AssentoReservado.java`

**Usuario (User)**
- Can be ADMIN or CLIENTE (TipoUsuario enum)
- When type is CLIENTE, they can act as titular (holder) of Reservas
- Can store profile photo as binary data
- Location: `src/main/java/com/hubpedro/agenciarodoviaria/model/entity/Usuario.java`

### Critical Business Logic

**Seat Reservation Constraint:**
- The system MUST enforce: 1 Passageiro = 1 AssentoReservado
- Use the `@Version` field in AssentoReservado for optimistic locking to prevent concurrent seat selection conflicts
- The unique constraint on (viagem_id, identificador) ensures no seat is double-booked

**Seat Map vs Reserved Seats:**
- MapaAssento + ConfiguracaoAssento define the TEMPLATE (what seats exist in the bus)
- AssentoReservado represents ACTUAL reservations for a specific trip
- When displaying available seats for a trip, query AssentoReservado filtered by that Viagem

## Project Structure

```
src/main/java/com/hubpedro/agenciarodoviaria/
├── model/
│   ├── entity/          # JPA entities (domain model)
│   ├── enums/           # Status and type enumerations
│   └── dto/             # Data Transfer Objects (to be implemented)
├── repository/          # Spring Data JPA repositories
├── service/             # Business logic layer (to be implemented)
├── controller/          # REST API endpoints (to be implemented)
├── security/            # Authentication/authorization (to be implemented)
├── config/              # Spring configuration classes
├── exception/           # Custom exceptions and error handling
└── util/                # Utility classes
```

## Development Guidelines

### When Adding New Features

1. **Services Layer:** Business logic should go in service classes, not controllers
2. **DTOs:** Use DTOs for API requests/responses to avoid exposing entities directly
3. **Validation:** Add validation annotations to DTOs and entities
4. **Exception Handling:** Create custom exceptions in the exception package for business rule violations
5. **Transactions:** Use `@Transactional` on service methods that modify data

### Seat Reservation Implementation

When implementing seat selection:
- Always check AssentoReservado.status before allowing reservation
- Use optimistic locking (version field) to handle concurrent updates
- Validate that the seat belongs to the correct MapaAssento for the Viagem
- Ensure Passageiro count matches AssentoReservado count in a Reserva
- Calculate Reserva.valorTotal based on Viagem.valorUnitario × number of passengers

### PDF Generation

The system needs to:
- Generate trip reports (passenger list with seat numbers and documents)
- Store uploaded signed contracts in Reserva.contratoAssinado
- Consider using libraries like iText or Apache PDFBox

## Database Considerations

- Use PostgreSQL for production (configured in pom.xml)
- H2 database available for development/testing
- Schema is auto-generated from JPA entities
- All timestamps should use LocalDateTime
- Binary data (photos, PDFs) stored as LOB/byte arrays

## Missing Implementation

The following packages exist but are currently empty and need implementation:
- `controller/` - REST API endpoints for all CRUD operations
- `service/` - Business logic for reservations, seat selection, user management
- `security/` - Spring Security configuration for ADMIN/CLIENTE roles
- `dto/` - Request/response objects for API
- `exception/` - Custom exception handling
- `config/` - Additional configuration (CORS, security, etc.)
- `util/` - Helper utilities (PDF generation, date formatting, etc.)

## Testing

- Test class location: `src/test/java/com/hubpedro/agenciarodoviaria/`
- Use Spring Boot's testing annotations: `@SpringBootTest`, `@DataJpaTest`, `@WebMvcTest`
- Consider integration tests for complex seat reservation scenarios
