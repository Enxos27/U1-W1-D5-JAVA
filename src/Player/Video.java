package Player;

import Interfaces.Luminoso;
import Interfaces.Riproducibile;

public class Video extends ElementoMultimediale implements Riproducibile, Luminoso {

    private int volume, durata, luminosita;

    public Video(String titolo, int volume, int durata, int luminosita) {
        super(titolo);
        this.volume = volume;
        this.durata = durata;
        this.luminosita = luminosita;
    }

    @Override
    public void play() {
        String esclamativi = "";
        for (int i = 0; i < volume; i++) {
            esclamativi += "!";
        }

        String asterischi = "";
        for (int i = 0; i < luminosita; i++) {
            asterischi += "*";
        }

        System.out.println("----VIDEO----");

        for (int i = 0; i < durata; i++) {
            System.out.println("Titolo: " + getTitolo() + "\n Volume:  " + esclamativi + "   Luminosità: " + asterischi);
        }

    }

    @Override
    public void aumentaLuminosita(int luminosita) {
        this.luminosita = luminosita;

    }

    @Override
    public void diminuisciLuminosita(int luminosita) {
        if (this.luminosita < luminosita) {
            System.out.println("Errore: il luminosita attuale (" + this.luminosita + ") è troppo basso per togliere " + luminosita);
        } else {
            this.luminosita -= luminosita;
            System.out.println("Volume ricalcolato: " + this.luminosita);
        }

    }

    public int getVolume() {
        return volume;
    }

    public void aumentaVolume(int volume) {
        this.volume = volume;
    }

    public void diminuisciVolume(int volume) {
        if (this.volume < volume) {
            System.out.println("Errore: il volume attuale (" + this.volume + ") è troppo basso per togliere " + volume);
        } else {
            this.volume -= volume;
            System.out.println("Volume ricalcolato: " + this.volume);
        }
    }
}
