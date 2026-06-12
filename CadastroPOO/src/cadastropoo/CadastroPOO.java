import model.*;
import java.util.Scanner;

public class CadastroPOO {

    static PessoaFisicaRepo repoFisica = new PessoaFisicaRepo();
    static PessoaJuridicaRepo repoJuridica = new PessoaJuridicaRepo();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // =============================================
        // PROCEDIMENTO 1 - Teste dos repositórios
        // =============================================
        System.out.println("=== TESTE DOS REPOSITÓRIOS ===\n");

        // Pessoas Físicas
        PessoaFisicaRepo repo1 = new PessoaFisicaRepo();
        repo1.inserir(new PessoaFisica(1, "Ana Paula", "123.456.789-00", 28));
        repo1.inserir(new PessoaFisica(2, "Carlos Silva", "987.654.321-00", 35));

        try {
            repo1.persistir("fisica.bin");
            System.out.println("Pessoas físicas salvas com sucesso.");
        } catch (Exception e) {
            System.out.println("Erro ao salvar: " + e.getMessage());
        }

        PessoaFisicaRepo repo2 = new PessoaFisicaRepo();
        try {
            repo2.recuperar("fisica.bin");
            System.out.println("\nPessoas Físicas recuperadas:");
            for (PessoaFisica pf : repo2.obterTodos()) {
                pf.exibir();
                System.out.println("---");
            }
        } catch (Exception e) {
            System.out.println("Erro ao recuperar: " + e.getMessage());
        }

        // Pessoas Jurídicas
        PessoaJuridicaRepo repo3 = new PessoaJuridicaRepo();
        repo3.inserir(new PessoaJuridica(1, "Tech Soluções LTDA", "12.345.678/0001-99"));
        repo3.inserir(new PessoaJuridica(2, "Comércio Brasil S.A.", "98.765.432/0001-11"));

        try {
            repo3.persistir("juridica.bin");
            System.out.println("\nPessoas jurídicas salvas com sucesso.");
        } catch (Exception e) {
            System.out.println("Erro ao salvar: " + e.getMessage());
        }

        PessoaJuridicaRepo repo4 = new PessoaJuridicaRepo();
        try {
            repo4.recuperar("juridica.bin");
            System.out.println("\nPessoas Jurídicas recuperadas:");
            for (PessoaJuridica pj : repo4.obterTodos()) {
                pj.exibir();
                System.out.println("---");
            }
        } catch (Exception e) {
            System.out.println("Erro ao recuperar: " + e.getMessage());
        }

        // =============================================
        // PROCEDIMENTO 2 - Cadastro em modo texto
        // =============================================
        System.out.println("\n=== SISTEMA DE CADASTRO ===");

        int opcao;
        do {
            System.out.println("\n1 - Incluir");
            System.out.println("2 - Alterar");
            System.out.println("3 - Excluir");
            System.out.println("4 - Exibir por ID");
            System.out.println("5 - Exibir todos");
            System.out.println("6 - Salvar dados");
            System.out.println("7 - Recuperar dados");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1 -> incluir();
                case 2 -> alterar();
                case 3 -> excluir();
                case 4 -> obterPorId();
                case 5 -> exibirTodos();
                case 6 -> salvar();
                case 7 -> recuperar();
                case 0 -> System.out.println("Encerrando o sistema...");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    static int escolherTipo() {
        System.out.println("1 - Pessoa Física");
        System.out.println("2 - Pessoa Jurídica");
        System.out.print("Tipo: ");
        int tipo = sc.nextInt();
        sc.nextLine();
        return tipo;
    }

    static void incluir() {
        int tipo = escolherTipo();
        System.out.print("ID: ");
        int id = sc.nextInt(); sc.nextLine();
        System.out.print("Nome: ");
        String nome = sc.nextLine();

        if (tipo == 1) {
            System.out.print("CPF: ");
            String cpf = sc.nextLine();
            System.out.print("Idade: ");
            int idade = sc.nextInt(); sc.nextLine();
            repoFisica.inserir(new PessoaFisica(id, nome, cpf, idade));
            System.out.println("Pessoa Física incluída com sucesso.");
        } else {
            System.out.print("CNPJ: ");
            String cnpj = sc.nextLine();
            repoJuridica.inserir(new PessoaJuridica(id, nome, cnpj));
            System.out.println("Pessoa Jurídica incluída com sucesso.");
        }
    }

    static void alterar() {
        int tipo = escolherTipo();
        System.out.print("ID: ");
        int id = sc.nextInt(); sc.nextLine();

        if (tipo == 1) {
            PessoaFisica pf = repoFisica.obter(id);
            if (pf == null) { System.out.println("Não encontrado."); return; }
            System.out.println("Dados atuais:"); pf.exibir();
            System.out.print("Novo nome: ");
            String nome = sc.nextLine();
            System.out.print("Novo CPF: ");
            String cpf = sc.nextLine();
            System.out.print("Nova idade: ");
            int idade = sc.nextInt(); sc.nextLine();
            repoFisica.alterar(new PessoaFisica(id, nome, cpf, idade));
            System.out.println("Alterado com sucesso.");
        } else {
            PessoaJuridica pj = repoJuridica.obter(id);
            if (pj == null) { System.out.println("Não encontrado."); return; }
            System.out.println("Dados atuais:"); pj.exibir();
            System.out.print("Novo nome: ");
            String nome = sc.nextLine();
            System.out.print("Novo CNPJ: ");
            String cnpj = sc.nextLine();
            repoJuridica.alterar(new PessoaJuridica(id, nome, cnpj));
            System.out.println("Alterado com sucesso.");
        }
    }

    static void excluir() {
        int tipo = escolherTipo();
        System.out.print("ID: ");
        int id = sc.nextInt(); sc.nextLine();
        if (tipo == 1) repoFisica.excluir(id);
        else repoJuridica.excluir(id);
        System.out.println("Excluído com sucesso.");
    }

    static void obterPorId() {
        int tipo = escolherTipo();
        System.out.print("ID: ");
        int id = sc.nextInt(); sc.nextLine();
        if (tipo == 1) {
            PessoaFisica pf = repoFisica.obter(id);
            if (pf != null) pf.exibir();
            else System.out.println("Não encontrado.");
        } else {
            PessoaJuridica pj = repoJuridica.obter(id);
            if (pj != null) pj.exibir();
            else System.out.println("Não encontrado.");
        }
    }

    static void exibirTodos() {
        int tipo = escolherTipo();
        if (tipo == 1) {
            var lista = repoFisica.obterTodos();
            if (lista.isEmpty()) { System.out.println("Nenhum registro."); return; }
            for (PessoaFisica pf : lista) { pf.exibir(); System.out.println("---"); }
        } else {
            var lista = repoJuridica.obterTodos();
            if (lista.isEmpty()) { System.out.println("Nenhum registro."); return; }
            for (PessoaJuridica pj : lista) { pj.exibir(); System.out.println("---"); }
        }
    }

    static void salvar() {
        System.out.print("Prefixo dos arquivos: ");
        String prefixo = sc.nextLine();
        try {
            repoFisica.persistir(prefixo + ".fisica.bin");
            repoJuridica.persistir(prefixo + ".juridica.bin");
            System.out.println("Dados salvos com sucesso.");
        } catch (Exception e) {
            System.out.println("Erro ao salvar: " + e.getMessage());
        }
    }

    static void recuperar() {
        System.out.print("Prefixo dos arquivos: ");
        String prefixo = sc.nextLine();
        try {
            repoFisica.recuperar(prefixo + ".fisica.bin");
            repoJuridica.recuperar(prefixo + ".juridica.bin");
            System.out.println("Dados recuperados com sucesso.");
        } catch (Exception e) {
            System.out.println("Erro ao recuperar: " + e.getMessage());
        }
    }
}
