# 🔧 GIT FLOW COM IA

## 🎯 Objetivo
Padronizar o fluxo de versionamento com suporte da IA, garantindo segurança e controle humano.

---

## 🧩 Fluxo obrigatório

Para toda alteração, a IA deve:

1. Sugerir nome da branch
2. Sugerir mensagens de commit
3. Listar arquivos alterados
4. Gerar descrição completa de PR

---

## ⚠️ Regra de Segurança

- A IA NÃO deve executar push automaticamente sem confirmação explícita
- O desenvolvedor deve revisar antes do push

---

## 🚀 Ação assistida

A IA deve gerar comandos prontos para execução:

Exemplo:

git checkout -b feature/user-auth  
git add .  
git commit -m "feat: add JWT authentication"  
git push origin feature/user-auth

---

## 🎯 Instrução Final

Sempre que finalizar uma alteração:

- Gere os comandos git necessários
- Aguarde confirmação antes de qualquer execução crítica