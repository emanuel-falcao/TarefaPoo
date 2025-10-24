public class PessoaJuridica extends Pessoa {

    private String cnpj;
    private String nomeFantasia;

    // CORREÇÃO: Renomeado 'chpj' para 'cnpj' (para manter a consistência)
    public PessoaJuridica(String nome, String endereco, String cnpj, String nomeFantasia) {
        super(nome, endereco);
        this.cnpj = cnpj;
        this.nomeFantasia = nomeFantasia;
    }

    // metodo especifico pessoa juridica
    public void emitirNotaFiscal(){
        // CORREÇÃO: Adicionado o '+' para concatenar as Strings
        System.out.println("Nota fiscal emitida em nome de :" + getNome() + " (CNPJ : "+ cnpj + ")");
    }

    // implementação do metdo abstrato
    @Override
    public void identificarTipo() {
        System.out.println("Tipo: Pessoa Jurídica");
    }

    @Override
    public void exibirInformacoes(){
        super.exibirInformacoes();
        System.out.println("CNPJ: "+ cnpj);
        System.out.println("Nome Fantasia: "+ nomeFantasia);
    }
}

