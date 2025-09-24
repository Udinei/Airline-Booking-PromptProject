# Documentação do Sistema de Reserva de Voos

## Visão Geral
O sistema implementa uma API REST para reserva de voos, utilizando Spring Boot, banco de dados MySQL, autenticação via AWS Cognito e notificações via SNS. A arquitetura segue boas práticas de microsserviços e integra serviços AWS para autenticação e mensageria.

## Arquitetura
- **Backend:** Java Spring Boot
- **Banco de Dados:** MySQL
- **Autenticação:** AWS Cognito
- **Mensageria:** AWS SNS
- **Infraestrutura:** Configurável via `application.properties`

## Principais Componentes

### Entidades
- **Flight:** Representa um voo, com atributos como data, horário, aeroportos, número do voo, preço, assentos, companhia aérea.
- **Reservation:** Reserva de voo, associada a um passageiro e a um voo, com status, classe, preço, pagamento, contato.
- **Passenger:** Dados do passageiro (nome, gênero, adulto).
- **Airport:** Dados do aeroporto (código, nome, cidade, localidade).

### DTOs
- **FlightDetails:** Detalhes completos de um voo, incluindo informações dos aeroportos de origem e destino.
- **ReservationDetails:** Dados necessários para realizar uma reserva, incluindo informações do passageiro, voo, contato e pagamento.

### Repositórios
- **FlightRepository:** Consulta voos por data, origem e destino.
- **ReservationRepository:** CRUD de reservas.
- **PassengerRepository:** CRUD de passageiros.
- **AirportRepository:** Consulta aeroportos por código.

### Serviços
- **FlightDetailsService:** Busca voos disponíveis e monta detalhes completos.
- **FlightBooking:** Realiza a lógica de reserva, verifica disponibilidade, atualiza assentos, salva passageiros e reservas, integra com SNS.

### Controller
- **FlightReservation:**
  - `GET /flight`: Busca voos disponíveis (autenticado via Cognito).
  - `POST /reserve`: Realiza reserva de voo (autenticado via Cognito).

### Exceções e Validações
- **GlobalExceptionHandler:** Trata erros de validação e retorna mensagens amigáveis.
- **FlightNotFoundException, RequestedSeatsNotAvailable, AuthenticationException:** Exceções customizadas para regras de negócio e autenticação.

## Integrações AWS
- **Cognito:** Autenticação JWT, validação de token no backend.
- **SNS:** Notificação de sucesso de reserva.
- **RDS:** Persistência dos dados em MySQL.

## Fluxo de Reserva
1. Usuário autentica via Cognito e obtém token JWT.
2. Consulta voos disponíveis (`GET /flight`).
3. Envia dados da reserva (`POST /reserve`), incluindo informações do passageiro e pagamento.
4. Backend valida token, verifica disponibilidade, salva dados e publica notificação SNS.
5. Retorna confirmação e código da reserva.

## Configuração
Arquivo `application.properties`:
- Parâmetros de conexão com MySQL
- IDs do Cognito, SNS, região AWS

## Referências e Boas Práticas
- Baseado no [AWS Workshop Spring Boot com Cognito, SNS e RDS](https://catalog.us-east-1.prod.workshops.aws/workshops/1e7e7e7c-2e7e-4e7e-8e7e-7e7e7e7e7e7e/en-US)
- Segue modelo C4 (ver arquivo `c4model.drawio`)
- Validação robusta de dados e tratamento de exceções
- Separação clara de responsabilidades (Controller, Service, Repository, Model)

---

*Documentação gerada automaticamente a partir do código-fonte e complementada com melhores práticas AWS. Para detalhes de infraestrutura, consulte o workshop AWS acima.*
