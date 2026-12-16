 public class Main { 
    public static void main(String[] args) {
        //per creare i 2 conti con saldo di parternza da 1000
        ContoCorrente conto1 = new ContoCorrente(1000);
        ContoCorrente conto2 = new ContoCorrente(1000);

        //crea i 2 monitor per i 2 conti creati
        Monitor monitor1 = new Monitor();
        Monitor monitor2 = new Monitor();

        //per creare i tre correntisti del primo conto
        Correntista c1 = new Correntista("Ale", conto1, monitor1);
        Correntista c2 = new Correntista("Marty", conto1, monitor1);
        Correntista c3 = new Correntista("gian", conto1, monitor1);

        //per creare i tre correntisti del secondo conto
        Correntista c4 = new Correntista("miky", conto2, monitor2);
        Correntista c5 = new Correntista("luca", conto2, monitor2);

        //per avviare i cinque thread
        c1.start();
        c2.start();
        c3.start();
        c4.start();
        c5.start();
    }
}

