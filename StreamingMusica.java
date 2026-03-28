import java.util.ArrayList;
import java.util.Scanner;

public class StreamingMusica {
    // Banco de dados central do sistema usando a Classe Musica
    static ArrayList<Musica> bancoDeMusicas = new ArrayList<>();
    static Usuario usuarioAtivo = new Usuario();
    static Scanner scanner = new Scanner(System.in);
    
    // Lista de gêneros permitidos conforme o enunciado
    static final String[] GENEROS_VALIDOS = {"Pop", "Rock", "Jazz", "Eletrônica", "Hip-Hop", "Clássica"};

    public static void main(String[] args) {
        usuarioAtivo.nome = "Robin"; // Nome do usuário do sistema
        
        int opcao;
        do {
            exibirMenu();
            opcao = lerInteiro();
            processarOpcao(opcao);
        } while (opcao != 0);
        
        System.out.println("Sistema encerrado. Até logo!");
    }

    static void exibirMenu() {
        System.out.println("\n=== SISTEMA DE STREAMING DE MÚSICA (OO) ===");
        System.out.println("1. Cadastrar música");
        System.out.println("2. Listar todas as músicas");
        System.out.println("3. Buscar música (Título/Artista)");
        System.out.println("4. Criar playlist");
        System.out.println("5. Gerenciar playlists");
        System.out.println("6. Exibir estatísticas");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }

    static void processarOpcao(int opcao) {
        switch (opcao) {
            case 1 -> cadastrarMusica();
            case 2 -> listarTodasMusicas();
            case 3 -> buscarMusica();
            case 4 -> criarPlaylist();
            case 5 -> gerenciarPlaylists();
            case 6 -> exibirEstatisticas();
            case 0 -> {}
            default -> System.out.println("Opção inválida!");
        }
    }

    // --- FUNCIONALIDADES ---

    static void cadastrarMusica() {
        Musica nova = new Musica();
        
        System.out.print("Título: ");
        nova.titulo = scanner.nextLine();
        
        System.out.print("Artista: ");
        nova.artista = scanner.nextLine();
        
        System.out.print("Duração (em segundos): ");
        nova.duracaoSegundos = lerInteiro();
        
        System.out.println("Escolha o Gênero:");
        for(int i = 0; i < GENEROS_VALIDOS.length; i++) {
            System.out.println((i+1) + ". " + GENEROS_VALIDOS[i]);