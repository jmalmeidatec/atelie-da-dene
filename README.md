# atelie-da-dene
Projeto Sprint 3 - Site Ateliê da Dene com back-end Java e banco MySQL
# Ateliê da Dene — Sprint 3

Aplicação web desenvolvida para o **Ateliê da Dene**, reunindo apresentação institucional, cardápio, canais de contato e cadastro de clientes integrado a uma API REST em Java e banco de dados MySQL.

## Integrantes
- **José Matheus Rocha de Almeida** — RA: `207052026` — Curso: Engenharia de Software
- **Gustavo Del Busso Caires** — RA: `216452026` — Curso: Engenharia de Software
- **Yasmin Souza de Oliveira** — RA: `202892026` — Curso: Engenharia de Software

## Problema e Solução
- **Problema:** Apesar de já vender doces e contar com presença nas redes sociais (como o Instagram), o ateliê não possuía um portfólio web próprio e estruturado para centralizar os produtos e ampliar a visibilidade do trabalho.
- **Solução:** Desenvolvimento de um site com navegação por seções e formulário de cadastro conectado via JSON a um back-end em Java, salvando os registros na tabela `clientes` do banco `atelie_da_dene` no MySQL.

## Público-alvo e Impacto Social
- **Cliente / Público-alvo:** O Ateliê da Dene e clientes que buscam doces artesanais com sabor caseiro, feitos com cuidado e dedicação. Voltados a todos os públicos, com foco especial no ambiente familiar.
- **Impacto social:** Impacta diretamente a empreendedora (a criadora do ateliê) ao oferecer uma vitrine digital dedicada para fortalecer sua presença online e apoiar a geração de renda, além de facilitar o acesso do público a produtos artesanais e servir como referência para futuros pequenos empreendedores de confeitaria.

## Páginas / Seções e Funcionalidades
- **Menu lateral:** navegação rápida entre as seções da página.
- **Início:** apresentação principal e destaques.
- **Sobre:** história e proposta artesanal do Ateliê da Dene.
- **Cardápio:** exibição dos doces, descrições e valores.
- **Contatos:** canais de atendimento (WhatsApp, Instagram e telefone).
- **Cadastro:** formulário com validação e envio para persistência no MySQL.

## Tecnologias Utilizadas
- **Front-end:** HTML5, CSS3, JavaScript
- **Back-end:** Java, JDBC
- **Banco de dados:** MySQL (via XAMPP)

## Estrutura do Projeto
- `AtelieDaDene/` — `index.html`, `style.css`, `script.js` e imagens do site
- `AtelieDaDeneBackEnd/` — `ServidorAPI.java`, `Cliente.java`, `ClienteDAO.java`, `Conexao.java`, `App.java` e conector MySQL
- `README.md` — documentação do projeto

## Como Executar Localmente
1. Inicie o **Apache** e o **MySQL** no XAMPP e garanta que o banco `atelie_da_dene` e a tabela `clientes` estejam criados.
2. Execute a classe `ServidorAPI` no Java.
3. Abra o site no navegador via servidor local e teste o cadastro.