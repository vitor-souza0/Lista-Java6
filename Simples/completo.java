import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.FileTime;
import java.sql.*;
import java.util.Scanner;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Logger;
import java.util.stream.Stream;

public class completo {

    private static final Scanner scanner = new Scanner(System.in);
    private static final Logger logger = Logger.getLogger(completo.class.getName());

    public static void main(String[] args) {
        int opcao;
        do {
            System.out.println("===== JAVA BÁSICO - PARTE 6: JAVA PROFISSIONAL =====");
            for (int i = 1; i <= 15; i++) System.out.println(i + " - Exercício " + i);
            System.out.println("0 - Sair");
            System.out.print("Escolha um exercício: ");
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
        while (!scanner.hasNextInt()) { System.out.print("Digite um inteiro válido: "); scanner.nextLine(); }
        int valor = scanner.nextInt(); scanner.nextLine(); return valor;
    }

    private static String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine();
    }

    public static void exercicio1() {
        Path arquivo = Path.of("dados", "exercicio01.txt");
        try {
            Files.createDirectories(arquivo.getParent());
            Files.writeString(arquivo, "Java com Files.writeString e Files.readString.");
            System.out.println(Files.readString(arquivo));
        } catch (IOException e) {
            System.out.println("Falha ao manipular o arquivo: " + e.getMessage());
        }
    }

    public static void exercicio2() {
        Path arquivo = Path.of(lerTexto("Caminho do arquivo: ").trim());
        try {
            if (!Files.exists(arquivo)) {
                System.out.println("Arquivo não encontrado.");
                return;
            }
            FileTime modificacao = Files.getLastModifiedTime(arquivo);
            System.out.println("Caminho absoluto: " + arquivo.toAbsolutePath());
            System.out.println("Tamanho: " + Files.size(arquivo) + " bytes");
            System.out.println("Última modificação: " + modificacao);
        } catch (IOException e) {
            System.out.println("Falha ao consultar arquivo: " + e.getMessage());
        }
    }

    public static void exercicio3() {
        try {
            Path pasta = Path.of("dados", "alunos");
            Files.createDirectories(pasta);
            System.out.println("Diretório criado ou já existente: " + pasta.toAbsolutePath());
        } catch (IOException e) {
            System.out.println("Falha ao criar diretórios: " + e.getMessage());
        }
    }

    public static void exercicio4() {
        Path origem = Path.of(lerTexto("Caminho do arquivo que será copiado: ").trim());
        Path backup = Path.of("backup");
        try {
            if (!Files.isRegularFile(origem)) {
                System.out.println("Arquivo de origem não encontrado.");
                return;
            }
            Files.createDirectories(backup);
            Path destino = backup.resolve(origem.getFileName());
            Files.copy(origem, destino, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Cópia criada em: " + destino.toAbsolutePath());
        } catch (IOException e) {
            System.out.println("Falha ao copiar arquivo: " + e.getMessage());
        }
    }

    public static void exercicio5() {
        try (Stream<Path> arquivos = Files.list(Path.of("."))) {
            arquivos.forEach(caminho -> System.out.println(caminho.getFileName()));
        } catch (IOException e) {
            System.out.println("Falha ao listar diretório: " + e.getMessage());
        }
    }

    public static void exercicio6() {
        Thread primeira = new Thread(() -> {
            for (int i = 0; i < 3; i++) System.out.println(Thread.currentThread().getName());
        }, "Thread-1");
        Thread segunda = new Thread(() -> {
            for (int i = 0; i < 3; i++) System.out.println(Thread.currentThread().getName());
        }, "Thread-2");
        primeira.start();
        segunda.start();
        try {
            primeira.join();
            segunda.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("A execução foi interrompida.");
        }
    }

    public static void exercicio7() {
        AtomicInteger contador = new AtomicInteger(0);
        for (int i = 0; i < 100; i++) contador.incrementAndGet();
        System.out.println("Contador: " + contador.get());
    }

    public static void exercicio8() {
        System.out.println("Resultado de soma(8, 5): " + soma(8, 5));
        System.out.println("O teste JUnit está em src/test/java/CompletoTest.java.");
    }

    public static int soma(int a, int b) {
        return a + b;
    }

    public static void exercicio9() {
        System.out.println("Projeto Maven configurado na pasta deste projeto.");
        System.out.println("Execute: ./mvnw test");
        System.out.println("No Windows: mvnw.cmd test");
    }

    public static void exercicio10() {
        logger.info("Aplicação Java iniciada com java.util.logging.");
    }

    public static void exercicio11() {
        Path arquivo = Path.of(lerTexto("Caminho do arquivo: ").trim());
        try (Stream<String> linhas = Files.lines(arquivo)) {
            long quantidade = linhas.filter(linha -> !linha.isBlank()).count();
            System.out.println("Linhas não vazias: " + quantidade);
        } catch (IOException e) {
            System.out.println("Falha ao ler arquivo: " + e.getMessage());
        }
    }

    public static void exercicio12() {
        Path pasta = Path.of(lerTexto("Caminho da pasta: ").trim());
        if (!Files.isDirectory(pasta)) {
            System.out.println("Diretório não encontrado.");
            return;
        }
        try (Stream<Path> caminhos = Files.walk(pasta)) {
            long quantidade = caminhos.filter(Files::isRegularFile)
                    .filter(caminho -> caminho.getFileName().toString().endsWith(".java"))
                    .count();
            System.out.println("Arquivos .java encontrados: " + quantidade);
        } catch (IOException e) {
            System.out.println("Falha ao percorrer diretório: " + e.getMessage());
        }
    }

    public static void exercicio13() {
        Path entrada = Path.of("entrada");
        Path processados = Path.of("processados");
        try {
            Files.createDirectories(entrada);
            Files.createDirectories(processados);
            int quantidade = 0;
            try (Stream<Path> arquivos = Files.list(entrada)) {
                for (Path arquivo : arquivos.filter(Files::isRegularFile)
                        .filter(caminho -> caminho.getFileName().toString().toLowerCase().endsWith(".txt")).toList()) {
                    Files.move(arquivo, processados.resolve(arquivo.getFileName()), StandardCopyOption.REPLACE_EXISTING);
                    quantidade++;
                }
            }
            System.out.println("Arquivos .txt movidos: " + quantidade);
        } catch (IOException e) {
            System.out.println("Falha ao mover arquivos: " + e.getMessage());
        }
    }

    public static void exercicio14() {
        try (Connection conexao = abrirConexao()) {
            if (conexao == null) return;
            DatabaseMetaData metadata = conexao.getMetaData();
            System.out.println("SGBD: " + metadata.getDatabaseProductName());
            System.out.println("Versão: " + metadata.getDatabaseProductVersion());
            System.out.println("Banco/Catálogo: " + conexao.getCatalog());
            System.out.println("URL: " + metadata.getURL());
        } catch (SQLException e) {
            System.out.println("Falha na conexão MySQL: " + e.getMessage());
        }
    }

    public static void exercicio15() {
        String nome = lerTexto("Nome do cliente: ");
        String email = lerTexto("E-mail do cliente: ");
        String sql = "INSERT INTO clientes (nome, email) VALUES (?, ?)";
        try (Connection conexao = abrirConexao()) {
            if (conexao == null) return;
            try (PreparedStatement comando = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                comando.setString(1, nome);
                comando.setString(2, email);
                int linhas = comando.executeUpdate();
                System.out.println("Registros inseridos: " + linhas);
                try (ResultSet chaves = comando.getGeneratedKeys()) {
                    if (chaves.next()) System.out.println("ID gerado: " + chaves.getLong(1));
                }
            }
        } catch (SQLException e) {
            System.out.println("Falha ao inserir cliente: " + e.getMessage());
        }
    }

    private static Connection abrirConexao() throws SQLException {
        String url = lerTexto("URL JDBC [jdbc:mysql://localhost:3306/escola]: ").trim();
        if (url.isEmpty()) url = "jdbc:mysql://localhost:3306/escola";
        String usuario = lerTexto("Usuário MySQL: ");
        String senha = lerTexto("Senha MySQL: ");
        return DriverManager.getConnection(url, usuario, senha);
    }
}
