public class Vilao extends Personagem {
    private int nivelDeAmeaca;

    public Vilao(String nome, double altura, int nivelDeAmeaca){
        super(nome, altura);
        if(nivelDeAmeaca < 0 || nivelDeAmeaca > 10){
            throw new IllegalArgumentException("Nível inválido");
        }else{
            this.nivelDeAmeaca = nivelDeAmeaca;
        }
    }

    public int getNivelDeAmeaca() {
        return nivelDeAmeaca;
    }

    @Override
    public void agir(){
        System.out.println("Vilao atacar, nível de ameaça " + getNivelDeAmeaca());
    }

    @Override
    public String apresentar() {
        return ("Eu sou o vilão " + nome + ". Do sexo " + getSexo()
                + ". Com a altura de " + altura
                + ". Meu nível de ameaça é " + getNivelDeAmeaca());
    }

    @Override
    public boolean isHeroi() {
        return false;
    }

    @Override
    public String getIdentificador() {
        return nome;
    }
}