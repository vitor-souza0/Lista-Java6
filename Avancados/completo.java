import java.io.*;
import java.nio.file.*;
import java.sql.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Logger;

public class completo {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Logger logger = Logger.getLogger(completo.class.getName());

    public static void main(String[] args) {
        int opcao;
        do {
            System.out.println("===== JAVA BÁSICO - PARTE 6 | JAVA PROFISSIONAL =====");
            for (int i = 1; i <= 15; i++) System.out.println(i + " - Exemplo profissional " + i);
            System.out.println("0 - Sair");
            System.out.print("Escolha um exemplo: ");
            opcao = lerInteiro();
            switch (opcao) {
                case 1: exercicio1(); break;
                case 2: exercicio2(); break;
                case 3: exercicio3(); break;
                case 4: exercicio4(); break;
                case 5: exercicio5(); break;
                case 6: exercicio6(); break;
                case 7: exercicio7(); break;
                case 8: exercicio8(); break;
                case 9: exercicio9(); break;
                case 10: exercicio10(); break;
                case 11: exercicio11(); break;
                case 12: exercicio12(); break;
                case 13: exercicio13(); break;
                case 14: exercicio14(); break;
                case 15: exercicio15(); break;
                case 0: System.out.println("Programa encerrado."); break;
                default: System.out.println("Opção inválida.");
            }
            System.out.println();
        } while (opcao != 0);
    }

    private static int lerInteiro() {
        while (!scanner.hasNextInt()) {
            System.out.print("Digite um número inteiro válido: ");
            scanner.nextLine();
        }
        int valor = scanner.nextInt();
        scanner.nextLine();
        return valor;
    }

    public static void exercicio1() {
        Path arquivo = Path.of("relatorio-vendas.txt");
        try {
            Files.writeString(arquivo, "PED-100 | 250.00\nPED-101 | 180.00\n");
            System.out.println(Files.readString(arquivo));
        } catch (IOException e) {
            logger.severe("Falha ao gravar ou ler relatório: " + e.getMessage());
        }
    }

    public static void exercicio2() {
        Path arquivo = Path.of("relatorio-vendas.txt");
        try {
            if (Files.exists(arquivo)) {
                System.out.println("Caminho: " + arquivo.toAbsolutePath());
                System.out.println("Tamanho: " + Files.size(arquivo));
                System.out.println("Modificado: " + Files.getLastModifiedTime(arquivo));
            } else {
                System.out.println("Gere primeiro o relatório no exemplo 1.");
            }
        } catch (IOException e) {
            logger.severe("Falha ao consultar metadados: " + e.getMessage());
        }
    }

    public static void exercicio3() {
        try {
            Path pasta = Path.of("dados", "clientes");
            Files.createDirectories(pasta);
            System.out.println("Diretório disponível: " + pasta.toAbsolutePath());
        } catch (IOException e) {
            logger.severe("Falha ao criar diretório: " + e.getMessage());
        }
    }

    public static void exercicio4() {
        Path origem = Path.of("relatorio-vendas.txt");
        Path destino = Path.of("backup", "relatorio-vendas.txt");
        try {
            if (!Files.exists(origem)) Files.writeString(origem, "Relatório de vendas");
            Files.createDirectories(destino.getParent());
            Files.copy(origem, destino, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Backup criado em: " + destino.toAbsolutePath());
        } catch (IOException e) {
            logger.severe("Falha no backup: " + e.getMessage());
        }
    }

    public static void exercicio5() {
        Path pasta = Path.of("backup");
        try {
            if (Files.exists(pasta)) {
                try (var arquivos = Files.list(pasta)) {
                    arquivos.forEach(System.out::println);
                }
            } else {
                System.out.println("Pasta de backup ainda não existe.");
            }
        } catch (IOException e) {
            logger.severe("Falha ao listar backup: " + e.getMessage());
        }
    }

    public static void exercicio6() {
        AtomicInteger processados = new AtomicInteger();
        Runnable tarefa = () -> {
            for (int i = 0; i < 3; i++) {
                processados.incrementAndGet();
                System.out.println(Thread.currentThread().getName() + " processou um registro.");
            }
        };
        Thread t1 = new Thread(tarefa, "Importador-1");
        Thread t2 = new Thread(tarefa, "Importador-2");
        t1.start();
        t2.start();
        try {
            t1.join();
            t2.join();
            System.out.println("Registros processados: " + processados.get());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            logger.warning("Processamento interrompido.");
        }
    }

    public static void exercicio7() {
        AtomicInteger estoqueAtual = new AtomicInteger(100);
        estoqueAtual.addAndGet(-12);
        estoqueAtual.addAndGet(5);
        System.out.println("Estoque atualizado: " + estoqueAtual.get());
    }

    public static void exercicio8() {
        int resultado = somar(20, 22);
        if (resultado != 42) throw new AssertionError("Resultado inesperado.");
        System.out.println("Teste de soma aprovado: " + resultado);
    }

    private static int somar(int a, int b) {
        return a + b;
    }

    public static void exercicio9() {
        System.out.println("Projeto Maven: use mvn test para executar os testes automatizados.");
        System.out.println("A dependência JUnit está configurada no pom.xml da pasta Simples.");
    }

    public static void exercicio10() {
        logger.info("Rotina de fechamento diário iniciada.");
    }

    public static void exercicio11() {
        Path arquivo = Path.of("relatorio-vendas.txt");
        try {
            if (!Files.exists(arquivo)) Files.writeString(arquivo, "PED-100\n\nPED-101\nPED-102\n");
            long linhas = Files.lines(arquivo).filter(l -> !l.isBlank()).count();
            System.out.println("Linhas preenchidas: " + linhas);
        } catch (IOException e) {
            logger.severe("Falha ao contar linhas: " + e.getMessage());
        }
    }

    public static void exercicio12() {
        Path pasta = Path.of(".");
        try (var caminhos = Files.walk(pasta)) {
            long total = caminhos.filter(Files::isRegularFile)
                    .filter(p -> p.toString().endsWith(".java")).count();
            System.out.println("Arquivos Java encontrados: " + total);
        } catch (IOException e) {
            logger.severe("Falha ao percorrer diretórios: " + e.getMessage());
        }
    }

    public static void exercicio13() {
        Path entrada = Path.of("entrada");
        Path processados = Path.of("processados");
        try {
            Files.createDirectories(entrada);
            Files.createDirectories(processados);
            Path arquivo = entrada.resolve("pedidos.txt");
            if (!Files.exists(arquivo)) Files.writeString(arquivo, "PED-200");
            try (var arquivos = Files.list(entrada)) {
                arquivos.filter(p -> p.toString().endsWith(".txt")).forEach(p -> {
                    try {
                        Files.move(p, processados.resolve(p.getFileName()), StandardCopyOption.REPLACE_EXISTING);
                        System.out.println("Processado: " + p.getFileName());
                    } catch (IOException e) {
                        logger.warning("Não foi possível mover " + p + ": " + e.getMessage());
                    }
                });
            }
        } catch (IOException e) {
            logger.severe("Falha no processamento de arquivos: " + e.getMessage());
        }
    }

    public static void exercicio14() {
        System.out.print("URL JDBC [jdbc:mysql://localhost:3306/escola]: ");
        String url = scanner.nextLine().trim();
        if (url.isBlank()) url = "jdbc:mysql://localhost:3306/escola";
        System.out.print("Usuário MySQL: ");
        String usuario = scanner.nextLine();
        System.out.print("Senha MySQL: ");
        String senha = scanner.nextLine();
        try (Connection conexao = DriverManager.getConnection(url, usuario, senha)) {
            DatabaseMetaData meta = conexao.getMetaData();
            System.out.println("Banco conectado: " + meta.getDatabaseProductName());
        } catch (SQLException e) {
            logger.severe("Falha na conexão JDBC: " + e.getMessage());
        }
    }

    public static void exercicio15() {
        System.out.print("URL JDBC [jdbc:mysql://localhost:3306/escola]: ");
        String url = scanner.nextLine().trim();
        if (url.isBlank()) url = "jdbc:mysql://localhost:3306/escola";
        System.out.print("Usuário MySQL: ");
        String usuario = scanner.nextLine();
        System.out.print("Senha MySQL: ");
        String senha = scanner.nextLine();
        System.out.print("Nome do cliente: ");
        String nome = scanner.nextLine();
        try (Connection conexao = DriverManager.getConnection(url, usuario, senha);
             PreparedStatement comando = conexao.prepareStatement("INSERT INTO clientes (nome) VALUES (?)")) {
            comando.setString(1, nome);
            int inseridos = comando.executeUpdate();
            System.out.println("Clientes cadastrados: " + inseridos);
        } catch (SQLException e) {
            logger.severe("Falha ao inserir cliente: " + e.getMessage());
        }
    }
}
