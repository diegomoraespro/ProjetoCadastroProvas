💡 Sistema de Agendamento de Provas para Professores

✨ Visão Geral do Projeto

Este projeto, desenvolvido como parte do trabalho da disciplina de POO de SI, tem como principal objetivo modernizar e otimizar o processo de agendamento de provas acadêmicas. A inovação reside em prover uma ferramenta intuitiva e acessível via aplicação desktop (JavaFX), que atende diretamente à necessidade dos professores de gerenciar seus horários de avaliação de forma organizada, evitando conflitos de datas e sobreposição de turmas.

O sistema visa ser o primeiro passo para a digitalização completa do processo de agendamento dentro do ambiente universitário.

🎯 Funcionalidades Principais

O sistema é dividido em duas áreas principais:

👨‍🏫 Área do Professor/Usuário (Login)
Login Seguro: Acesso exclusivo via Login e Senha (autenticação).

Agendamento de Provas: Seleção da disciplina, turma e definição da data/horário da prova.

Visualização de Agendamentos: Consulta aos próprios agendamentos realizados.

Gerenciamento Pessoal: Possibilidade de editar/excluir/filtrar seus agendamentos.


👑 Área Administrativa (Admin)

Cadastro de Disciplinas: Inclusão e gestão das disciplinas oferecidas pela faculdade.

Cadastro de Turmas: Criação e manutenção dos dados das turmas (ex: 1º Período).

Cadastro de Cursos:Criação e manutenção dos dados dos cursos (ex: Sistema de Informação).


💻 Tecnologias Utilizadas

Este projeto foi desenvolvido utilizando as seguintes tecnologias:

Linguagem: Java
Framework UI: JavaFX (para a interface gráfica desktop).

Banco de Dados: MySQL.

Ferramenta de Build: Maven.

IDE: IntelliJ IDEA.


🚀 Como Executar o Projeto
Para rodar este projeto em sua máquina local, siga os passos abaixo:

Pré-requisitos: Certifique-se de ter o JDK 11+ instalado.

Clone o Repositório:

```Bash
git clone https://github.com/diegomoraespro/ProjetoCadastroProvas.git
```

Configuração do Banco de Dados:

Configure e inicie o serviço do seu banco de dados db_agendamento_provas.

Importe o script SQL para criar as tabelas o arquivo está em 

````
/ProjetoCadastroProvas/src/main/resources/database/script.sql
````

Execução:

Abra o projeto na sua IDE.

Execute a classe principal App.java.

📝 Melhorias Futuras
Notificações automáticas de conflito de datas.

Geração de relatórios de agendamentos (em PDF ou CSV).

Implementação de filtros de busca mais avançados.


Observação: Este foi o meu primeiro projeto utilizando o JavaFX, e foi uma excelente experiência de aprendizado e aplicação de conceitos de programação orientada a objetos e integração com banco de dados.











