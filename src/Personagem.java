public abstract class Personagem {
    protected String nome;
    protected Sexo sexo;
    protected double altura;

    public Personagem(String nome, double altura){
        if(nome.isEmpty()){
            throw new IllegalArgumentException("Nome vazio");
        }else{
            this.nome = nome;
        }
        if(0.5 < altura && altura < 3){
            this.altura = altura;
        }else{
            throw new IllegalArgumentException("Altura inválida");
        }
    }



    public void setSexo(Sexo sexo){
        this.sexo = sexo;
    }

    public Sexo getSexo(){
        return this.sexo;
    }
    public abstract String apresentar();

    public abstract void agir();
    public abstract String usarHabilidade();

}
