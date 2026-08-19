import java.util.ArrayList;
import java.util.List;

public class SuperHeroi extends Personagem {
    private boolean identidadeSecreta;
    private List<String> habilidades;
    private String nomeDeGuerra;

    public SuperHeroi(String nome, double altura, boolean identidadeSecreta, String nomeDeGuerra){
        super(nome, altura);
        this.identidadeSecreta = identidadeSecreta;
        this.nomeDeGuerra = nomeDeGuerra;
    }

    public String getNomeDeGuerra() {
        return nomeDeGuerra;
    }

    public void setHabilidades(List<String> habilidades) {
        this.habilidades = habilidades;
    }

    public List<String> getHabilidades(){
        return new ArrayList<>(this.habilidades);
    }

    public String getIdentidade() {
        if (identidadeSecreta) {
            return "??? (identidade protegida)";
        }
        return revelarIdentidade();
    }

    private String revelarIdentidade(){
        return ("nome " + nome);
    }

    public String usarHabilidade(String habilidade){
        if (habilidades.contains(habilidade)) {
            return (getIdentidade() + " usou a habilidade " + habilidade);
        }
        return (getIdentidade() + " não possui a habilidade " + habilidade);
    }

    public String usarHabilidade(int indice) {
        if (indice >= 0 && indice < habilidades.size()) {
            return ("eu uso a habilidade " + this.habilidades.get(indice));
        }
        return "índice de habilidade inválido";
    }

    @Override
    public void agir(){
        if (habilidades != null && !habilidades.isEmpty()) {
            System.out.println(usarHabilidade(0));
        }
    }

    @Override
    public String apresentar() {
        return ("Eu sou o heroi " + nomeDeGuerra + " (" + getIdentidade() + "). Do sexo "
                + getSexo() + ". Com a altura de " + altura
                + ". Minhas habilidades são " + getHabilidades());
    }

    @Override
    public boolean isHeroi() {
        return true;
    }

    @Override
    public String getIdentificador() {
        return nomeDeGuerra;
    }
}