# README

Este projeto implementa um sistema de reserva de voos utilizando Spring Boot, MySQL, AWS Cognito e SNS. Veja detalhes completos da arquitetura, entidades, fluxos e integrações no arquivo `DOCUMENTACAO.md`.

## Estrutura de Pastas do Projeto

```
Airline-Booking-PromptProject/
├── ANALISE_NEGOCIO.md
├── DOCUMENTACAO.md
├── README.md
├── pom.xml
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/airlines/catalog/
│   │   │        ├── controller/
│   │   │        ├── service/
│   │   │        ├── repository/
│   │   │        ├── model/
│   │   │        ├── dto/
│   │   │        ├── exception/
│   │   │        └── config/
│   │   └── resources/
│   │        └── application.properties
│   └── test/
│       └── java/com/airlines/catalog/test/
└── target/
    └── ... (arquivos gerados pelo build)
```

## Como executar
1. Configure o arquivo `application.properties` com os dados do seu ambiente (MySQL, Cognito, SNS, etc).
2. Compile e execute o projeto com Maven ou sua IDE Java favorita.
3. Acesse os endpoints REST para consultar voos e realizar reservas.

## Endpoints principais
- `GET /flight` — Consulta voos disponíveis (requer autenticação Cognito)
- `POST /reserve` — Realiza reserva de voo (requer autenticação Cognito)

## Documentação
- Documentação detalhada: veja `DOCUMENTACAO.md`
- Análise de regras de negócio e casos de uso: veja `ANALISE_NEGOCIO.md`

## Sobre o Desenvolvimento e Ambiente

Este projeto é o meu primeiro sistema desenvolvido utilizando Inteligências Artificiais para apoio ao desenvolvimento, para mim uma experiencia increvelmente positiva:

- **Q Developer**: Auxílio na codificação e geração de código Java/Spring Boot.
- **GitHub Copilot**: Suporte à documentação, sugestões e versionamento.

O ambiente de desenvolvimento utilizado inclui:
- **IDE IntelliJ IDEA**: Para desenvolvimento Java e Spring Boot.
- **Visual Studio Code (VS Code)**: Para edição de arquivos, documentação e integração com IA.
- **Git**: Para versionamento de código.

Essas ferramentas e IAs proporcionaram maior produtividade, qualidade e automação no processo de desenvolvimento e documentação deste sistema.

---

*Projeto baseado em workshop AWS. Para dúvidas, consulte a documentação ou o workshop de referência.*
