public class Correntista extends Thread { 
    private String nome;
    private ContoCorrente conto;
    private Monitor monitor;
    private GiocaNumeri gioco;

    public Correntista(String nome, ContoCorrente conto, Monitor monitor) {
        this.nome = nome;
        this.conto = conto;
        this.monitor = monitor;
        
        gioco = new GiocaNumeri();
        monitor = new Monitor();
    }
    public void run(){
        for (int i = 0, i<5, i++) {
            int operazione = gioco.generaOperazione();
            //generare l'importo casuale 
            double importo = gioco.generaImporto();

            switch (operazione) {
                case 1:
                    monitor.prelievo(conto, nome, importo);
                    break;

                case 2:
                    monitor.deposito(conto, nome, importo);
                    break;

                case 3:
                    monitor.stampa(conto);
                    break;

                case 4:
                    monitor.visualizza(conto, nome);
                    break;
            }
            //prima di eseguire una operazione (successiva a quella precedente), il programma attenderà mezzo secondo
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                return;
            }

        }
    }
}
