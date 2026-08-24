package aula20260824Heranca;
public class Funcionario {
    private String nome;
    private String cargo;
    private String empresa;

    public Funcionario(String nome, String cargo, String empresa) {
        this.nome = nome;
        this.cargo = cargo;
        this.empresa = empresa;
    }
    
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getCargo() {
        return cargo;
    }
    public void setCargo(String cargo) {
        this.cargo = cargo;
    }
    public String getEmpresa() {
        return empresa;
    }
    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }   
    
    public String getApresentacao() {
        String apresentacao = "Olá! Me chamo " + this.nome + ", atuo como " + this.cargo + " na empresa " + this.empresa + ".";
        return apresentacao;
    }
}
