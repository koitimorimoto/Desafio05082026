import java.util.ArrayList;

public class Batalha {
    private ArrayList<Personagem> participantes;

    public Batalha() {
        this.participantes = new ArrayList<>();
    }

    public boolean adicionar(Personagem p) {
        if (p == null) {
            System.out.println("Não é possível adicionar um participante nulo.");
            return false;
        }
        for (Personagem existente : participantes) {
            if (existente == p || existente.getNome().equalsIgnoreCase(p.getNome())) {
                System.out.println("Participante duplicado: " + p.getNome());
                return false;
            }
        }
        participantes.add(p);
        return true;
    }

    public void iniciar() {
        System.out.println("A BATALHA COMEÇA");
        for (Personagem p : participantes) {
            System.out.println(p.apresentar());
            p.agir();
            System.out.println("---");
        }
    }

    public ArrayList<Personagem> listarHerois() {
        ArrayList<Personagem> herois = new ArrayList<>();
        for (Personagem p : participantes) {
            if (p.isHeroi()) {
                herois.add(p);
            }
        }
        return herois;
    }

    public Personagem maisAlto() {
        if (participantes.isEmpty()) {
            return null;
        }
        Personagem maisAlto = participantes.get(0);
        for (Personagem p : participantes) {
            if (p.getAltura() > maisAlto.getAltura()) {
                maisAlto = p;
            }
        }
        return maisAlto;
    }

    public boolean removerDerrotado(String nomeDeGuerra) {
        Personagem alvo = null;

        for (Personagem p : participantes) {
            if (p.getIdentificador().equalsIgnoreCase(nomeDeGuerra)) {
                alvo = p;
                break;
            }
        }

        if (alvo != null) {
            participantes.remove(alvo);
            System.out.println(nomeDeGuerra + " foi removido da batalha.");
            return true;
        }

        System.out.println("Nenhum participante encontrado com o nome: " + nomeDeGuerra);
        return false;
    }

    public ArrayList<Personagem> getParticipantes() {
        return new ArrayList<>(participantes);
    }
}