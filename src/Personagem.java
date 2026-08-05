public abstract class Personagem {
    private String nome;
    private Sexo sexo;
    private double altura;

    public Personagem(String nome, Sexo sexo, double altura){
        this.nome = nome;
        this.sexo = sexo;
        this.altura = altura;
    }
    public abstract String apresentar();
}
