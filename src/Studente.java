import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Studente {

    private String nome;
    private String cognome;
    private LocalDate dataDiNascita;
    private List<Voto> voti;

    public Studente(String nome, String cognome, LocalDate dataDiNascita) {
        this.nome = nome;
        this.cognome = cognome;
        this.dataDiNascita = dataDiNascita;
        this.voti = new ArrayList<>();
    }

    public void aggiungiVoto(Voto voto) {
        voti.add(voto);
    }

    public List<Voto> getVoti() {
        return voti;
    }
    
}
