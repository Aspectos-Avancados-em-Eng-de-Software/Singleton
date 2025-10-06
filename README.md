# Implementação do Padrão de Projeto: Singleton

O Singleton é um padrão de projeto criacional que garante que uma classe tenha apenas uma instância e fornece um ponto de acesso global a essa instância. Ele é útil para gerenciar recursos compartilhados, como arquivos de configuração, conexões de banco de dados ou gerenciadores de log, evitando o uso de variáveis globais.

Os componentes principais do padrão são:

- **Construtor Privado:** Impede que a classe seja instanciada a partir de fora dela mesma.
- **Instância Estática Privada:** Uma variável estática que armazena a única instância da classe.
- **Método Estático Público (getInstance()):** Um método global que retorna a instância única. Ele é responsável por criar a instância na primeira chamada e retorná-la em todas as chamadas subsequentes.

## Cenário Aplicado: Configurações de um Jogo
Para esta implementação, foi escolhido o cenário de um gerenciador de configurações para um jogo. A ideia é que exista um único objeto responsável por armazenar e fornecer configurações globais, como nível de dificuldade e idioma, que podem ser acessadas de qualquer parte do código do jogo.

A estrutura ficou definida da seguinte forma:
- Singleton Class: ConfiguracaoJogo
- Atributos: dificuldade, idioma
- Instância única: instance
- Ponto de Acesso Global: getInstance()

### Estrutura do Projeto
O projeto foi organizado utilizando a estrutura padrão do Maven.

```
├──pom.xml
└──src/
    ├── main/java/padroescriacao/singleton/
    │   └── ConfiguracaoJogo.java      # A classe Singleton
    └── test/java/padroescriacao/singleton/
        └── ConfiguracaoJogoTest.java  
```

### Diagrama
![Diagrama Singleton](diagrama_singleton.png)

### Tecnologias Utilizadas
- Java 11: Linguagem de programação principal.
- Maven 3.8+: Ferramenta de automação de build e gerenciamento de dependências.
- JUnit 5: Framework para a escrita e execução de testes unitários.