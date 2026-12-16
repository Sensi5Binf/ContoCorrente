import java.io.FileWriter;
import java.io.IOException;

public class Movimenti {
    //salva lo storico dei movimenti
    public void stampa(ContoCorrente c) {
        try {
            //per aprire il file in modalità aggiunta
            FileWriter file = new FileWriter("movimento.txt", true);

            //per scorrere tutti i movimenti del conto
            for (String m : c.getMovimenti()) {
            //per scrivere il movimento del file
                file.write(m + "\n");

            //per visualizzare il movimento su schermo
                System.out.println(m);
          }
          //per chiudere il file
          file.close();
          System.out.println("Movimenti salvati");
        } catch (IOException e) {
            //per gestire i possibili errori di scrittura
            System.out.println("Errore nel salvataggio del file");
        }
    }
}
