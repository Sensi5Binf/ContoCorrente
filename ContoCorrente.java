import java.util.ArrayList; 

public class ContoCorrente {
    private double saldo;
    private ArrayList<String> movimenti = new ArrayList<String>();

    public ContoCorrente(double saldo) {
        this.saldo = saldo;
    }

    public void prelievo(String nome, double importo) {
        if (saldo >= importo) {
            saldo = saldo - importo;
            movimenti.add(nome + " ha prelevato " + importo);
            System.out.println("prelievo effettuato da " + nome);
        } else {
            System.out.println("Saldo insufficiente");
        }
    }
    
    public void deposito(String nome, double importo) {
        saldo = saldo + importo;
        movimenti.add(nome + " ha depositato " + importo);
        System.out.println("Deposito effettuato da " + nome);
    }

    public void visualizzaSaldo(String nome) {
        System.out.println(nome + " - Saldo: " + saldo + "euro");
    }

    public void stampaMovimenti() {
        Movimenti m = new Movimenti();
        m.stampa(this);
    }

    public ArrayList<String> getMovimenti() {
        return movimenti;
    }
}
