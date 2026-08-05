import java.util.ArrayList;
import java.util.List;

public class SuperHeroi {
    private String nome;
    private int sexo;                // 1=Mulher, 2=Homem, 3=Outro, 4=Prefiro não dizer
    private double altura;
    private boolean identidadeSecreta;
    private List<String> habilidades;

    public String getIdentidade(){
        return "??? (identidade protegida)";
    }

    public void revelarIdentidade(){
        System.out.println("nome " + nome);
    }

    public List<String> getHabilidades(){
        return new ArrayList<>(this.habilidades);
    }
    
    public void mostrar() {
        System.out.println(nome + " - " + sexo + " - " + altura);
        for (int i = 0; i < habilidades.length; i++) {
            System.out.println(habilidades[i]);
        }
    }
}