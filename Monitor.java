public class Monitor { 
    //per gestire il prelievo impenendo accessi contemporanei
    public synchronized void prelievo(ContoCorrente c, String nome, double importo) {
        c.prelievo(nome, importo);
    }

    //gestire il deposito
    public synchronized void deposito(ContoCorrente c, String nome, double importo) {
        c.deposito(nome, importo);
    }

    //per visualizzare il saldo
        public synchronized void visualizza(ContoCorrente c, String nome) {
            c.visualizzaSaldo(nome);
        }

    //per stampare i movimenti
    public synchronized void stampa(ContoCorrente c) {
        c.stampaMovimenti();
    }
}
