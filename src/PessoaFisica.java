public class PessoaFisica extends Pessoa{

    private String cpf;

    // CORREÇÃO: Removido o ';' após String cpf
    public PessoaFisica(String nome, String endereco, String cpf){
        super(nome, endereco);
        this.cpf = cpf;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    // metodo especifico PF
    public boolean validarCPF(){
        return cpf != null && cpf.length() == 11;
    }

    // implementacao obrigatório metodo abstrato
    @Override
    public void identificarTipo() {
        System.out.println("Tipo : Pessoa Física");
    }

    // sobrescrita do metodo comum adicionando o cpf
    @Override
    public void exibirInformacoes(){
        super.exibirInformacoes(); // chama a implementacao da classe pessoa
        // CORREÇÃO: Usado o operador '+' para concatenação
        System.out.println("CPF: " + cpf);
        System.out.println("CPF Valido? "+ (validarCPF() ? "SIM" : "NÃO"));
    }
}