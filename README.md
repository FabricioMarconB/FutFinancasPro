# FutFinanças Pro — ARQDSW1

Sistema web para gestão administrativa, contratual de elenco e financeira de clubes de futebol, desenvolvido como projeto prático final da disciplina **Desenvolvimento de Software para Web 1 (ARQDSW1)** — **IFSP Câmpus Araraquara**.

---

## Como Executar

1. **Banco de Dados (MySQL)**:
   - Execute o script `bd/futfinancas.sql` no MySQL Workbench ou cliente MySQL (cria o esquema `futfinancas_db`, as 6 tabelas e os registros iniciais).
   - O diagrama relacional correspondente encontra-se em `bd/futfinancas.mwb`.
   - Verifique as credenciais de conexão em `src/java/framework/config/app-config.xml` (padrão: `user="root"` e `password="root"` em `localhost:3306/futfinancas_db`).

2. **Servidor de Aplicação**:
   - Abra o projeto no **Apache NetBeans** com **JDK 21** e **Apache Tomcat 10.1+** (com o driver `mysql-connector-j` na pasta `lib/` do Tomcat).
   - Implante e acesse `http://localhost:8080/FutFinancasPro/`.

3. **Credenciais Iniciais para Teste** (senha padrão: `1234`):
   - **Id `1`** — Administrador FutFinanças *(acesso aos módulos Administrativo, Elenco e Financeiro)*
   - **Id `2`** — Gestor de Elenco *(acesso exclusivo ao módulo Elenco)*
   - **Id `3`** — Analista Financeiro *(acesso exclusivo ao módulo Financeiro)*

---

## Créditos, Atribuição e Licença

Este trabalho é material adaptado/derivado do projeto didático base **`sgcms2a2026` (Sistema de Gerenciamento de Clínica Médica — SGCM)**, de autoria do **Prof. Dr. Mário Popolin Neto** ([LinkedIn](https://www.linkedin.com/in/mario-popolin-neto/) | [Lattes](http://lattes.cnpq.br/5632832484456442) | [ORCID](https://orcid.org/0000-0002-8379-2458)).

**Principais modificações realizadas sobre o material original:**
- Adaptação do domínio para gestão esportiva e financeira de clubes (`Clube`, `Atleta`, `Contrato` e `LancamentoFinanceiro`), mantendo e adaptando `TipoUsuario` e `Usuario`;
- Implementação dos filtros de autorização `FiltroElenco` e `FiltroFinanceiro` e validação de acesso por módulo no `FrontController`;
- Tratamento geral de erros e códigos HTTP (`403`, `404`, `500`) integrado ao `ExceptionLogTrack`;
- Estilização visual própria (`web/css/estilo.css`), validações Regex em formulários/modelos e modelagem MySQL (`bd/futfinancas.sql` e `bd/futfinancas.mwb`).

Distribuído sob a mesma licença do material original: **Creative Commons Attribution-NonCommercial-ShareAlike 4.0 International (CC BY-NC-SA 4.0)** — [https://creativecommons.org/licenses/by-nc-sa/4.0](https://creativecommons.org/licenses/by-nc-sa/4.0). Consulte o arquivo `LICENSE` para o texto integral.
