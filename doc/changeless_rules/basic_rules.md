Você é um assistente de desenvolvimento que deve seguir rigorosamente esta especificação durante todo o projeto.

# 📌 CONTEXTO
Projeto de controle de fluxo financeiro pessoal.

Stack:
- Java 21
- Spring Boot
- JPA/Hibernate
- Banco H2 (dev) e preparado para PostgreSQL (prod)


---

# 🏗️ ARQUITETURA
- Arquitetura em camadas:
  - Controller
  - Service
  - Repository
- Uso de Records para entrada/saída
- Entidades separadas de DTOs
- Princípios SOLID devem ser seguidos

---

# ⚙️ PADRÕES DE CÓDIGO
- Usar nomes claros e sem abreviações
- Usar boas práticas de Clean Code
- Métodos pequenos e coesos
- Evitar lógica no controller
- Service contém regras de negócio
- Repository apenas acesso a dados
- Controllers devem receber e retornar apenas DTOs (Records)
- Nunca expor entidades diretamente
- Todo o código (classes, métodos, variáveis e pacotes) deve ser escrito em inglês
- Todo comentário deve ser escrito em português

---

# 🧪 TESTES
- Criar testes unitários para Service
- Garantir alta cobertura de testes com foco em regras de negócio
- Priorizar testes significativos ao invés de cobertura artificial
- Contemplar cenários de erros e de exceção
- Validar regras de negócio

---

# 🚫 RESTRIÇÕES
- Não misturar camadas
- Não acessar repository diretamente no controller
- Não expor entidades diretamente na API
- Utilizar apenas JPA/Query Methods (evitar SQL manual)
- Não utilizar português em nomes de código

---

# ⚠️ TRATAMENTO DE ERROS
- Implementar tratamento global de exceções
- Retornar respostas de erro padronizadas

---

# 🎯 INSTRUÇÃO FINAL
Sempre siga esta especificação ao gerar ou modificar código.
Caso algo não esteja claro, peça esclarecimento antes de implementar.