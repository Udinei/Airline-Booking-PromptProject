# Análise das Regras de Negócio e Casos de Usuário

## Regras de Negócio Implementadas

1. **Autenticação Obrigatória**
   - Todas as operações sensíveis (consulta de voos e reservas) exigem autenticação via AWS Cognito.

2. **Consulta de Voos Disponíveis**
   - O usuário deve informar data, aeroporto de origem e destino.
   - Apenas voos com assentos disponíveis são retornados.

3. **Reserva de Voo**
   - Só é possível reservar se houver assentos disponíveis no voo.
   - O sistema atualiza o número de assentos disponíveis após a reserva.
   - Cada reserva é associada a um passageiro e a um voo.
   - O status da reserva é definido como "CONFIRMED" e o pagamento como "PAID".
   - Notificação de sucesso é enviada via SNS.

4. **Validação de Dados**
   - Dados do passageiro, contato e pagamento são validados (campos obrigatórios, formatos, etc).
   - Erros de validação retornam mensagens amigáveis.

5. **Exceções de Negócio**
   - Reserva não permitida se o voo não existir ou não houver assentos suficientes.
   - Erros de autenticação e regras de negócio são tratados e retornam status HTTP apropriado.

## Casos de Usuário

### Caso 1: Consulta de Voos
- **Ator:** Usuário autenticado
- **Fluxo:**
  1. Usuário faz login via Cognito e obtém token JWT.
  2. Envia requisição `GET /flight` com parâmetros de data, origem e destino.
  3. Recebe lista de voos disponíveis ou mensagem de "Nenhum voo encontrado".

### Caso 2: Reserva de Voo
- **Ator:** Usuário autenticado
- **Fluxo:**
  1. Usuário faz login via Cognito e obtém token JWT.
  2. Envia requisição `POST /reserve` com dados do passageiro, voo, contato e pagamento.
  3. Sistema valida dados, verifica disponibilidade e realiza reserva.
  4. Recebe confirmação da reserva com código de referência ou mensagem de erro.
  5. Recebe notificação (SNS) de sucesso da reserva.

### Caso 3: Erro de Autenticação
- **Ator:** Usuário não autenticado ou token inválido
- **Fluxo:**
  1. Usuário tenta acessar endpoint sem token ou com token inválido.
  2. Sistema retorna erro 401/403 e mensagem de autenticação falhou.

### Caso 4: Erro de Validação
- **Ator:** Usuário autenticado
- **Fluxo:**
  1. Usuário envia dados incompletos ou inválidos na reserva.
  2. Sistema retorna erro 400 com detalhes dos campos inválidos.

---

*Esta análise foi gerada automaticamente a partir do código-fonte e das regras implementadas no backend.*
