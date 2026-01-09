package Player;

import Interfaces.Luminoso;

public class Immagini extends ElementoMultimediale implements Luminoso {
    private int luminosita;

    public Immagini(String titolo, int luminosita) {
        super(titolo);
        this.luminosita = luminosita;
    }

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


    public void show() {
        String asterischi = "";
        for (int i = 0; i < luminosita; i++) {
            asterischi += "*";
        }
        System.out.println("----IMMAGINE----");
        System.out.println("Titolo: " + getTitolo() + "\n Luminosità: " + asterischi);

    }
}
