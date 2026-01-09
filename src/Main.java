import Interfaces.Riproducibile;
import Player.Audio;
import Player.ElementoMultimediale;
import Player.Immagini;
import Player.Video;

import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ElementoMultimediale[] archivio = new ElementoMultimediale[5];

        for (int i = 0; i < 5; i++) {
            int scelta;
            do {//Faccio un controllo su ciò che inserisce l'utente per evitare valori indesiderati
                System.out.println("Cosa vuoi inserire? (1=Audio, 2=Video, 3=Immagine)");
                scelta = Integer.parseInt(scanner.nextLine());

                if (scelta < 1 || scelta > 3) {
                    System.out.println("Errore! Scegli un numero tra 1 e 3.");
                }
            } while (scelta < 1 || scelta > 3); //Se l'utente mette es.5, la condizione è vera,
            // quindi si ripete il blocco, altrimenti l'utente ha messo un numero tra 1 e 3, quindi giusto


            System.out.println("Inserisci il titolo:");
            String titolo = scanner.nextLine();

            switch (scelta) {
                case 1: {
                    System.out.println("-----I seguenti dati richiedono solo numeri interi-----");
                    System.out.println("Inserisci la durata:");
                    int durata = Integer.parseInt(scanner.nextLine());
                    System.out.println("Inserisci il volume:");
                    int volume = Integer.parseInt(scanner.nextLine());
                    archivio[i] = new Audio(titolo, volume, durata);
                    break;
                }
                case 2: {
                    System.out.println("-----I seguenti dati richiedono solo numeri interi-----");
                    System.out.println("Inserisci la durata:");
                    int durata = Integer.parseInt(scanner.nextLine());
                    System.out.println("Inserisci il volume:");
                    int volume = Integer.parseInt(scanner.nextLine());
                    System.out.println("Inserisci la luminosità:");
                    int luminosita = Integer.parseInt(scanner.nextLine());
                    archivio[i] = new Video(titolo, volume, durata, luminosita);
                    break;
                }
                case 3: {
                    System.out.println("-----Il seguente dato richiede solo numeri interi-----");
                    System.out.println("Inserisci la luminosità:");
                    int luminosita = Integer.parseInt(scanner.nextLine());
                    archivio[i] = new Immagini(titolo, luminosita);
                    break;
                }
            }
        }

        int sceltaEsecuzione = -1; //Inizializzata a -1 cosi faccio il controllo tramite condizione while,
        // in più lo uso come indice dato che l'array parte da 0

        while (sceltaEsecuzione != 0) {
            System.out.println("Quale oggetto vuoi eseguire? (1-5, 0 per uscire)");
            sceltaEsecuzione = Integer.parseInt(scanner.nextLine());

            if (sceltaEsecuzione > 0 && sceltaEsecuzione <= 5) {
                //prendo l'elemento dall'array (indice -1 perchè l'array parte da 0)
                ElementoMultimediale scelto = archivio[sceltaEsecuzione - 1];

                System.out.println("Vuoi modificare i parametri di " + scelto.getTitolo() + "? (si/no)");
                String risp = scanner.nextLine();

                if (risp.equalsIgnoreCase("si")) {
                    // Se è un Video, testo sia volume che luminosità
                    if (scelto instanceof Video) {
                        Video v = (Video) scelto; // Cast a Video
                        System.out.println("Clicca  1 per aumentare o  2 per diminuire i parametri?");
                        String scelta = scanner.nextLine();
                        if (scelta.equalsIgnoreCase("1")) {
                            System.out.println("Inserisci nuovo volume per il video:");
                            v.aumentaVolume(Integer.parseInt(scanner.nextLine()));
                            System.out.println("Inserisci nuova luminosità per il video:");
                            v.aumentaLuminosita(Integer.parseInt(scanner.nextLine()));
                        } else {
                            System.out.println("Di quanto vuoi abbassare il volume?");
                            int menoVol = Integer.parseInt(scanner.nextLine());
                            v.diminuisciVolume(menoVol);

                            System.out.println("Di quanto vuoi abbassare la luminosità?");
                            int menoLum = Integer.parseInt(scanner.nextLine());
                            v.diminuisciLuminosita(menoLum);
                        }
                    }
                    // Se è un Audio, testo solo il volume
                    else if (scelto instanceof Audio) {
                        Audio a = (Audio) scelto; // Cast a Audio
                        System.out.println("Clicca  1 per aumentare o  2 per diminuire i parametri?");
                        String scelta = scanner.nextLine();
                        if (scelta.equalsIgnoreCase("1")) {
                            System.out.println("Inserisci nuovo volume per l'audio:");
                            a.aumentaVolume(Integer.parseInt(scanner.nextLine()));
                        } else {
                            System.out.println("Di quanto vuoi abbassare il volume?");
                            int menoVol = Integer.parseInt(scanner.nextLine());
                            a.diminuisciVolume(menoVol);
                        }


                    } else if (scelto instanceof Immagini) {
                        Immagini i = (Immagini) scelto;
                        System.out.println("Clicca  1 per aumentare o  2 per diminuire i parametri?");
                        String scelta = scanner.nextLine();
                        if (scelta.equalsIgnoreCase("1")) {
                            System.out.println("Inserisci nuova luminosità per l'immagine:");
                            i.aumentaLuminosita(Integer.parseInt(scanner.nextLine()));
                        } else {
                            System.out.println("Di quanto vuoi abbassare la luminosità?");
                            int menoLum = Integer.parseInt(scanner.nextLine());
                            i.diminuisciLuminosita(menoLum);
                        }


                    }
                }

                // Devo controllare se è un video o un audio (entrambi hanno play)
                // Siccome sia video che audio implementano l'interfaccia Riproducibile,
                // uso proprio l'interfaccia per raggrupparli
                if (scelto instanceof Riproducibile) {
                    // CASTING ESPLICITO: converto l'elemento in Riproducibile
                    Riproducibile r = (Riproducibile) scelto;
                    r.play();
                }
                // Altrimenti controllo che sia un'immagine
                else if (scelto instanceof Immagini) {
                    // CASTING ESPLICITO: converto l'elemento in Immagini
                    Immagini i = (Immagini) scelto;
                    i.show();
                }
            } else if (sceltaEsecuzione != 0) {
                System.out.println("Scelta non valida!");
            }
        }
        System.out.println("Programma terminato.");


    }

}
