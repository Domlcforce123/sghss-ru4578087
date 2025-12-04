# SGHSS — Sistema de Gestão Hospitalar e de Serviços de Saúde

**Aluno:** Lucas de Oliveira Coelho — RU: 4578087  
**Disciplina:** Desenvolvimento Backend

## Descrição
Projeto desenvolvido para a disciplina: backend em Java Spring Boot. Funcionalidades: autenticação (JWT), CRUD de pacientes e gerenciamento de consultas.

## Como rodar localmente

1. Clonar:
```bash
git clone https://github.com/SEU_USUARIO/sghss.git
cd sghss
```

2. Definir variável de ambiente (opcional — para segurança):
```bash
export APP_JWT_SECRET='uma_chave_secreta_qualquer'
```
Em Windows PowerShell:
```powershell
$env:APP_JWT_SECRET="uma_chave_secreta_qualquer"
```

3. Rodar:
```bash
mvn spring-boot:run
```

4. Endpoints principais:
- `POST /auth/register` — registrar usuário
- `POST /auth/login` — gerar token JWT
- `POST /pacientes` — criar paciente (Authorization: Bearer &lt;token&gt;)
- `GET /pacientes` — listar pacientes
- `POST /consultas` — criar consulta
- `GET /consultas` — listar consultas

## Testes
Importar o arquivo `insomnia/insomnia_export.json` (se fornecido) e executar as requisições conforme seção de testes no PDF.

## Observações
- O projeto usa H2 em memória por padrão. Para usar MySQL/Postgres, ajuste `application.properties`.
- Por segurança, recomenda-se definir `APP_JWT_SECRET` via variável de ambiente em produção.
