# 📌 FEATURE: Cadastro de Usuários

## 🎯 Objetivo
Permitir o gerenciamento completo de usuários no sistema, incluindo criação, consulta, atualização e remoção, com persistência em banco de dados.

---

## 📊 Entidade: User

Campos:
- id (Long)
- name (String)
- email (String)
- password (String)

---

## 📋 Regras de Negócio

- Name é obrigatório
- Email é obrigatório e deve ser único
- Password é obrigatória
- Password deve ser armazenada de forma segura (criptografada com BCrypt)
- Não permitir cadastro com email duplicado

---

## 🔐 Regras de Segurança

- A password nunca deve ser retornada na API
- A password nunca deve ser armazenada em texto puro
- Utilizar BCrypt para criptografia de senha

---

## ⚠️ Persistência

- Todos os dados devem ser persistidos em banco utilizando JPA/Hibernate
- Repository deve ser utilizado para todas as operações de acesso a dados
- Não utilizar armazenamento em memória como solução final

---

## 🔌 API

### POST /users
Criar um novo usuário

Request:
- name
- email
- password

Response:
- id
- name
- email

---

### GET /users
Listar todos os usuários

Response:
- lista de usuários (sem password)

---

### GET /users/{id}
Buscar usuário por ID

---

### PUT /users/{id}
Atualizar usuário

---

### DELETE /users/{id}
Remover usuário

---

## ⚠️ Validações

- name não pode ser vazio
- email deve ter formato válido
- password não pode ser vazio

---

## 🚫 Restrições

- Nunca expor password na API
- Não permitir emails duplicados

---

## ✅ Critérios de Aceite

- Usuário válido é criado com sucesso
- Email duplicado retorna erro
- Password não é exposta na API
- Password é armazenada criptografada com BCrypt
- Todas as operações CRUD funcionam corretamente