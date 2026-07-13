import dao.CursoDAO;
import dao.EstudanteDAO;
import modelo.Curso;
import modelo.Estudante;
import modelo.Vinculo;

import java.util.Scanner;

public class Main {

    private static Scanner scanner = new Scanner(System.in);
    private static CursoDAO cursoDAO = new CursoDAO();
    private static EstudanteDAO estudanteDAO = new EstudanteDAO();

    public static void main(String[] args) {
        int opcao;

        do {
            System.out.println("\n===== SISTEMA ACADÊMICO =====");
            System.out.println("1 - Gerenciar os Cursos");
            System.out.println("2 - Gerenciar os Estudantes");
            System.out.println("3 - Gerenciar Vínculos");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    menuCursos();
                    break;
                case 2:
                    menuEstudantes();
                    break;
                case 3:
                    menuVinculos(); 
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    // ===== MENU CURSOS =====
    private static void menuCursos() {
        int opcao;
        do {
            System.out.println("\n--- CURSOS ---");
            System.out.println("1 - Adicionar");
            System.out.println("2 - Buscar");
            System.out.println("3 - Atualizar");
            System.out.println("4 - Remover");
            System.out.println("0 - Voltar");
            System.out.print("---> ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    adicionarCurso();
                    break;
                case 2:
                    buscarCurso();
                    break;
                case 3:
                    atualizarCurso();
                    break;
                case 4:
                    removerCurso();
                    break;
            }
        } while (opcao != 0);
    }

    // ----- MENU DOS ESTUDANTES -----
    private static void menuEstudantes() {
        int opcao;
        do {
            System.out.println("\n--- ESTUDANTES ---");
            System.out.println("1 - Adicionar");
            System.out.println("2 - Buscar");
            System.out.println("3 - Atualizar");
            System.out.println("4 - Remover");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    adicionarEstudante();
                    break;
                case 2:
                    buscarEstudante();
                    break;
                case 3:
                    atualizarEstudante();
                    break;
                case 4:
                    removerEstudante();
                    break;
            }
        } while (opcao != 0);
    }

    // ===== Menu dos Vínculos =====
    /*
    Vínculo não é uma coleção separada (está dentro do array vínculos do estudante), então
    precisamos sempre saber DE QUAL estudante estamos falando. Por isso usamos matricula uma vez só
    no inicio do meno, e reaproveitamos  isso nas outras opções
    */
    private static void menuVinculos(){
        System.out.println("Matrícula do estudante: ");
        String matricula = scanner.nextLine();

        int opcao;
        do{
            System.out.println("\n=== Vínculos do estudante: " + matricula + " ===");
            System.out.println("1 - Adicionar vínculo");
            System.out.println("2 - Buscar vínculo (por curso)");
            System.out.println("3 - Atualizar vínculo");
            System.out.println("4 - Remover vínculo");
            System.out.println("0 - Voltar");
            System.out.println("---> ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    adicionarVinculo(matricula);
                    break;
                case 2:
                    buscarVinculo(matricula);
                    break;
                case 3:
                    atualizarVinculo(matricula);
                    break;
                case 4:
                    removerVinculo(matricula);
                    break;
            }
        } while (opcao != 0);
    }


    // ----- MÉTODOS DO CURSO -----
    private static void adicionarCurso() {
        Curso c = new Curso();
        System.out.print("ID: ");
        c.setIdCurso(scanner.nextInt());
        scanner.nextLine();
        System.out.print("Nome: ");
        c.setNome(scanner.nextLine());
        System.out.print("Grau: ");
        c.setGrau(scanner.nextLine());
        System.out.print("Turno: ");
        c.setTurno(scanner.nextLine());
        System.out.print("Campus: ");
        c.setCampus(scanner.nextLine());
        System.out.print("Nível: ");
        c.setNivel(scanner.nextLine());
        cursoDAO.adicionar(c);
    }

    private static void buscarCurso() {
        System.out.print("ID do Curso: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        Curso c = new Curso();
        c.setIdCurso(id);
        cursoDAO.leitura(c);
    }

    private static void atualizarCurso() {
        Curso c = new Curso();
        System.out.print("ID do Curso: ");
        c.setIdCurso(scanner.nextInt());
        scanner.nextLine();
        System.out.print("Novo Nome: ");
        c.setNome(scanner.nextLine());
        System.out.print("Novo Grau: ");
        c.setGrau(scanner.nextLine());
        System.out.print("Novo Turno: ");
        c.setTurno(scanner.nextLine());
        System.out.print("Novo Campus: ");
        c.setCampus(scanner.nextLine());
        System.out.print("Novo Nível: ");
        c.setNivel(scanner.nextLine());
        cursoDAO.atualizar(c);
    }

    private static void removerCurso() {
        System.out.print("ID do Curso: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        Curso c = new Curso();
        c.setIdCurso(id);
        cursoDAO.remover(c);
    }

    // ----- MÉTODOS DOS ESTUDANTES -----
    private static void adicionarEstudante() {
        Estudante e = new Estudante();
        System.out.print("Matrícula: ");
        e.setMatricula(scanner.nextLine());

        System.out.print("CPF: ");
        e.setCpf(scanner.nextLong());
        scanner.nextLine();
        
        System.out.print("Nome: ");
        e.setNome(scanner.nextLine());
        
        System.out.print("Data Nascimento (YYYY-MM-DD): ");
        e.setDataNascimento(scanner.nextLine());
        
        System.out.print("Email: ");
        e.setEmail(scanner.nextLine());
        
        System.out.print("Telefone: ");
        e.setTelefone(scanner.nextLine());
        
        System.out.print("Login: ");
        e.setLogin(scanner.nextLine());
        
        System.out.print("Senha: ");
        e.setSenha(scanner.nextLine());
        
        System.out.print("MC: ");
        e.setMc(scanner.nextDouble());
        
        System.out.print("Ano Ingresso: ");
        e.setAnoIngresso(scanner.nextInt());
        scanner.nextLine();
        
        estudanteDAO.adicionar(e);
    }

    private static void buscarEstudante() {
        System.out.print("Matrícula: ");
        String matricula = scanner.nextLine();
        
        Estudante e = new Estudante();
        e.setMatricula(matricula);
        estudanteDAO.leitura(e);
    }

    private static void atualizarEstudante() {
        Estudante e = new Estudante();
        
        System.out.print("Matrícula: ");
        e.setMatricula(scanner.nextLine());
        
        System.out.print("Novo CPF: ");
        e.setCpf(scanner.nextLong());
        scanner.nextLine();
        
        System.out.print("Novo Nome: ");
        e.setNome(scanner.nextLine());
        
        System.out.print("Nova Data Nascimento: ");
        e.setDataNascimento(scanner.nextLine());
        
        System.out.print("Novo Email: ");
        e.setEmail(scanner.nextLine());
        
        System.out.print("Novo Telefone: ");
        e.setTelefone(scanner.nextLine());
        
        System.out.print("Novo Login: ");
        e.setLogin(scanner.nextLine());
        
        System.out.print("Nova Senha: ");
        e.setSenha(scanner.nextLine());
        
        System.out.print("Novo MC: ");
        e.setMc(scanner.nextDouble());
        
        System.out.print("Novo Ano Ingresso: ");
        e.setAnoIngresso(scanner.nextInt());
        scanner.nextLine();
        
        estudanteDAO.atualizar(e);
    }

    private static void removerEstudante() {
        System.out.print("Matrícula: ");
        String matricula = scanner.nextLine();
        
        Estudante e = new Estudante();
        e.setMatricula(matricula);
        estudanteDAO.remover(e);
    }

    // Métodos do vínculo
    // CREATE do vínculo usa $push por trás para inserir um novo elemento no array
    // sem mexer nos vínculos já existentes
    private static void adicionarVinculo(String matricula){
        Vinculo v = new Vinculo();

        System.out.println("ID do Curso: ");
        v.setCursoId(scanner.nextInt());
        scanner.nextLine();

        System.out.println("Status (Ativo/Concluído/Trancado): ");
        v.setStatus(scanner.nextLine());

        System.out.println("Data de Entrada(YYYY - MM - DD): ");
        v.setDataEntrada(scanner.nextLine());

        //Data  de saída pode ser vazia se o estudante ainda estiver cursando
        System.out.println("Data de saída (YYYY-MM-DD, ou deixe vazio se ainda ativo): ");
        String saida = scanner.nextLine();
        v.setDataSaida(saida.isBlank() ? null : saida);

        estudanteDAO.adicionarVinculo(matricula, v);
    }

    // Read do vínculo: busca isolada, só mostra o vínculo daquele curso específic
    // sem precisar imprimir o estudante inteiro de novo
    private static void buscarVinculo(String matricula){
        System.out.println("ID do curso do vínculo: ");
        int cursoId = scanner.nextInt();
        scanner.nextLine();

        estudanteDAO.leituraVinculo(matricula, cursoId);
    }

    // Update do vínculo: só pede status e data de saída porque a data de entrada
    // não faz sentido mudar depois que o vínculo já existe
    private static void atualizarVinculo(String matricula){
        System.out.println("ID do Curso do vínculo a atualizar: ");
        int cursoId = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Novo Status: ");
        String status = scanner.nextLine();

        System.out.println("Nova Data de saída (ou deixe vazio): ");
        String saida = scanner.nextLine();

        estudanteDAO.atualizarVinculo(matricula, status, saida.isBlank() ? null : saida, cursoId);
    }

    // Delete do vínculo: usa $pull por trás para tirar só o elemento daquele 
    // curso_id do array, sem apagar o estudante nem os outros vínculos dele
    private static void removerVinculo(String matricula){
        System.out.println("ID do Curso do vínculo a remover: ");
        int cursoId = scanner.nextInt();
        scanner.nextLine();

        estudanteDAO.removerVinculo(matricula, cursoId);
    }
}