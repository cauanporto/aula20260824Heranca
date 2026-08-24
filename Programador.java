package aula20260824Heranca;
public class Programador extends Funcionario{
    String linguagem;

    public Programador(String nome, String cargo, String empresa, String linguagem) {
        super(nome, cargo, empresa);
        this.linguagem = linguagem;
    }

    public String getLinguagem() {
        return linguagem;
    }
    public void setLinguagem(String linguagem) {
        this.linguagem = linguagem;
    }

    public String getApresentacao() {
        String apresentacao = super.getApresentacao() + " Minha linguagem preferida é " + this.linguagem + ".";
        return apresentacao;
    }
}
