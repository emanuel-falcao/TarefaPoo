public class TestePessoa {

    public static void main(String[] args) {

        System.out.println("------Criando Pessoa Físca------");

        PessoaFisica pf = new PessoaFisica("Ana Silva", "Rua A, 100", "12345678910");

        pf.identificarTipo();
        pf.exibirInformacoes();
        System.out.println("------------------");


        System.out.println("------Criando Pessoa Juridica------");


        PessoaJuridica pj = new PessoaJuridica("Software SA", "Rua B, 500", "1112131415", "Soft Soluções");

        pj.identificarTipo();
        pj.exibirInformacoes();
        // Chamada do método específico
        pj.emitirNotaFiscal();
        System.out.println("------------------");
    }
}


