public class Vilao extends Personagem{
    private int nivelDeAmeaca;

    public Vilao(String nome, double altura, int nivelDeAmeaca){
        super(nome, altura);
        if(nivelDeAmeaca < 0 || nivelDeAmeaca > 10){
            this.nivelDeAmeaca = nivelDeAmeaca;
        }else{
            throw new IllegalArgumentException("Nível inválido");
        }

    }

    public int getNivelDeAmeaca() {
        return nivelDeAmeaca;
    }

    @Override
    public void agir(){
        System.out.println("Vilao atcar " + getNivelDeAmeaca());
    }


    @Override
    public String apresentar() {
        return ("Eu sou o vilão " + nome + "Do sexo "+ getSexo() + "Com a altura de" + altura +
                "meu nivel de ameaça é " + getNivelDeAmeaca());
    }

}
