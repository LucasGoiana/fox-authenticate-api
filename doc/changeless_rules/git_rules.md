# 📌 FEATURE: Geração Automática de Pull Request

## 🎯 Objetivo
Garantir que toda alteração realizada no projeto seja acompanhada por uma descrição completa de Pull Request (PR), permitindo rastreabilidade, revisão e entendimento das mudanças.

---

## 📋 Regras Gerais

- Toda modificação de código deve gerar uma descrição de PR
- A descrição deve ser clara, objetiva e completa
- O conteúdo deve ser gerado automaticamente com base nas alterações realizadas

---

## 🧩 Estrutura Obrigatória do PR

Toda PR deve conter obrigatoriamente:

### 🏷️ Título
- Deve resumir a alteração em uma frase clara
- Deve seguir padrão: [FEATURE], [FIX], [REFACTOR], [SECURITY]

---

### 📝 Descrição

Deve conter:

1. **Contexto**
    - O que motivou a mudança

2. **O que foi feito**
    - Lista detalhada das alterações realizadas

3. **Arquivos afetados**
    - Lista dos principais arquivos modificados

4. **Impacto**
    - O que muda no sistema
    - Possíveis riscos

5. **Como testar**
    - Passos para validar a funcionalidade

---

## 🔐 Regras de Qualidade

- Não omitir alterações relevantes
- Não gerar descrições genéricas
- Explicar decisões técnicas quando necessário
- Garantir consistência com o SDD do projeto

---

## ⚙️ Integração com Git

- Toda alteração deve sugerir:
    - Nome de branch
    - Mensagem de commit
    - Conteúdo do PR

---

## 🎯 Instrução Final

Sempre que modificar ou criar código:

- Gere automaticamente:
    - Nome da branch
    - Commit message
    - Descrição completa de PR
    - git push abrindo um pr para branch master

- O conteúdo deve estar pronto para uso direto no GitHub