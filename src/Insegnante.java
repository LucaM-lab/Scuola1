import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Insegnante {

    private String nome;
    private String cognome;
    private LocalDate dataDiNascita;
    private List<Materia> materie;

    public Insegnante(String nome, String cognome, LocalDate dataDiNascita) {
        this.nome = nome;
        this.cognome = cognome;
        this.dataDiNascita = dataDiNascita;
        this.materie = new ArrayList<>();
    }

    public void aggiungiMateria(Materia materia) {
        materie.add(materia);
    }

    public List<Materia> getMaterie() {
        return materie;
    }
}
