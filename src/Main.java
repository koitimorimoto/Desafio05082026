public class Main {


    public static void main(String[] args) {
        Personagem teste = new Personagem("Sim", Sexo.Homem, 1.72) {
            @Override
            public String apresentar() {
                return "";
            }

        };

    }
}