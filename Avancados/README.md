# JAVA BÁSICO - PARTE 6 | JAVA PROFISSIONAL

Esta pasta contém 15 exemplos mais elaborados, inspirados na aplicação profissional dos assuntos da apostila e nos exemplos voltados ao mercado de trabalho. Eles complementam — não substituem — os exercícios introdutórios da pasta `Simples`.

## Organização
- `completo.java`: menu com 15 exemplos profissionais, métodos separados e `switch`, seguindo o padrão do arquivo principal da Faccat.
- Código Java sem comentários, conforme solicitado.
- Os exemplos usam cenários como pedidos, clientes, produtos, estoque, pagamentos, relatórios e APIs.

## Execução
Nas Partes 2 a 5, compile com Java 17 ou superior:
```bash
javac completo.java
java completo
```

Na Parte 6, o menu compila com JDK puro. Os exemplos JDBC 14 e 15 exigem MySQL ativo, Connector/J no classpath e a tabela `clientes` com coluna `nome`. Os exemplos de arquivos criam dados nas pastas de execução.

Na Parte 7, o arquivo é um roteiro técnico profissional para os 15 tópicos da apostila. Configurações Spring Security, JWT, Docker, OpenAPI e Testcontainers são explicadas no próprio fluxo do menu; a execução real desses componentes exige projeto Spring Boot e dependências apropriadas, não apenas uma classe Java de console.
