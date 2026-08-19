public class Main {
    public static void main(String[] args) {
        Batalha batalha = new Batalha();

        SuperHeroi aristoteles = new SuperHeroi("aristóteles", 1.75, true, "O Lógico");
        List<String> hAristoteles = new ArrayList<>();
        hAristoteles.add("ler mentes");
        hAristoteles.add("flutuar");
        hAristoteles.add("controle mental");
        aristoteles.setHabilidades(hAristoteles);
        aristoteles.setSexo(Sexo.MASCULINO);

        SuperHeroi socrates = new SuperHeroi("sócrates", 1.70, false, "O Questionador");
        List<String> hSocrates = new ArrayList<>();
        hSocrates.add("ironia devastadora");
        hSocrates.add("persuasão");
        socrates.setHabilidades(hSocrates);
        socrates.setSexo(Sexo.MASCULINO);

        SuperHeroi platao = new SuperHeroi("platão", 1.80, true, "Guardião das Formas");
        List<String> hPlatao = new ArrayList<>();
        hPlatao.add("criar mundos ideais");
        hPlatao.add("teleporte dimensional");
        platao.setHabilidades(hPlatao);
        platao.setSexo(Sexo.MASCULINO);

        Vilao seneca = new Vilao("sêneca", 1.72, 6);
        seneca.setSexo(Sexo.MASCULINO);

        Vilao diogenes = new Vilao("diógenes", 1.65, 8);
        diogenes.setSexo(Sexo.MASCULINO);

        Vilao pitagoras = new Vilao("pitágoras", 1.78, 9);
        pitagoras.setSexo(Sexo.MASCULINO);

        batalha.adicionar(aristoteles);
        batalha.adicionar(socrates);
        batalha.adicionar(platao);
        batalha.adicionar(seneca);
        batalha.adicionar(diogenes);
        batalha.adicionar(pitagoras);

        batalha.adicionar(null);
        batalha.adicionar(aristoteles);

        batalha.iniciar();

        System.out.println("Heróis na batalha: " + batalha.listarHerois().size());
        System.out.println("Mais alto: " + batalha.maisAlto().getNome());

        batalha.removerDerrotado("O Questionador");
        System.out.println("Participantes restantes: " + batalha.getParticipantes().size());
    }
}