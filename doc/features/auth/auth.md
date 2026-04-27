# 📌 FEATURE: Autenticação (JWT)

## 🎯 Objetivo
Implementar autenticação de usuários utilizando JWT (JSON Web Token), garantindo segurança, escalabilidade e arquitetura desacoplada.

---

## 📊 Dependência de Domínio

Esta feature depende da entidade User já definida no sistema.

Campos relevantes:
- id
- email
- password

---

## 📋 Regras de Negócio

- O usuário deve autenticar utilizando email e password
- O sistema deve validar as credenciais consultando o banco de dados
- Caso as credenciais sejam válidas, um token JWT deve ser gerado
- Caso inválidas, retornar erro de autenticação (HTTP 401)
- A password deve ser comparada utilizando BCrypt
- Não gerar token para usuários inexistentes

---

## 🔐 Regras de Segurança

- Utilizar autenticação stateless com JWT
- Não armazenar sessão no servidor
- Password deve estar armazenada criptografada com BCrypt
- JWT deve ser assinado com chave secreta segura
- Token não deve conter informações sensíveis (ex: password)
- Token deve possuir tempo de expiração (exp)

---

## ⚙️ Configuração Técnica

- Utilizar Spring Security
- Criar configuração de segurança separada (SecurityConfig)
- Implementar filtro JWT para interceptar requisições
- Configurar rotas públicas e protegidas

## 🔐 Regras de Acesso

Rotas públicas:
- POST /auth/login
- POST /users (cadastro de usuário)

Rotas protegidas:
- Todas as demais rotas devem exigir autenticação via JWT

---

## 🧩 Componentes Obrigatórios

A implementação deve conter obrigatoriamente:

- AuthController → responsável pelos endpoints de autenticação
- AuthService → responsável pela lógica de autenticação
- UserRepository → acesso a dados
- JwtService (ou JwtProvider) → geração e validação do token
- SecurityConfig → configuração do Spring Security
- JwtAuthenticationFilter → validação do token em cada request

---

## 🔌 API

### POST /auth/login

Request:
- email
- password

Response:
- token (String)

---

## ⚠️ Validações

- email não pode ser vazio
- password não pode ser vazio
- validar formato do email

---

## 🚫 Restrições

- Nunca retornar password em nenhuma resposta
- Não permitir autenticação sem validação de credenciais
- Não armazenar estado de sessão no servidor
- Não utilizar criptografia fraca (ex: MD5)

---

## ✅ Critérios de Aceite

- Usuário válido recebe token JWT
- Usuário inválido recebe HTTP 401
- Token é gerado corretamente com expiração
- Rotas protegidas exigem token válido
- Token inválido ou expirado deve ser rejeitado
- Password nunca é exposta