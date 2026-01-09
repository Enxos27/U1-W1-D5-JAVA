package Player;

import Interfaces.Riproducibile;

public class Audio extends ElementoMultimediale implements Riproducibile {
    private int volume, durata;

    public Audio(String titolo, int volume, int durata) {
        super(titolo);
        this.volume = volume;
        this.durata = durata;
    }

    @Override
    public void play() {
        String esclamativi = "";
        for (int i = 0; i < volume; i++) {
            esclamativi += "!";
        }
        System.out.println("----AUDIO----");

        for (int i = 0; i < durata; i++) {

            System.out.println("Titolo: " + getTitolo() + "\n Volume: " + esclamativi);
        }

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
