//ho usato la classe GiocaNumeri per generare in modo randomico il numero dell'operazione che verrà eseguita e del saldo del conto
import java.util.Random 

public class GiocaNumeri {
    private Random r = new Random();
    //genera un numero casuale tra 1 e 4

    public int generaOperazione() {
        return r.nextInt(4) + 1;
    }
    //per generare un importo casuale da 10 a 500 euro

    public double generaImporto() {
        return r.nextInt(491) + 10;
    }
}
