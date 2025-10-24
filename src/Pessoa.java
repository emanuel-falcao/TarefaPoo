public abstract class Pessoa {
    private String nome;
    private String endereco;

    public Pessoa(String nome, String endereco) {
        this.nome = nome;
        this.endereco = endereco;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    // metodo comum a todas as pessoas
    public void exibirInformacoes(){
        System.out.println("Nome :" + nome);
        System.out.println("Endereço :" + endereco);
    }

    // metodo abstrato implementados por subclasses
    public abstract void identificarTipo();
}
