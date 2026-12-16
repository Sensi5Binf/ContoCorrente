# progetto gestione ContoCorrente
l'applicazione è stata sviluppata in Java per gestire più conti correnti bancari di diversi correntisti (thread).
Il progetto dimostra la gestione della mutua esclusione e della sincronizzazione tramite l'utilizzo del pattern Monitor (synchronized) e la persistenza dei dati su file di testo.

Ho utilizzo i metodi synchronized nella classe Monitor in modo da garantire l'integrità del saldo durante prelievi, depositi e letture contemporanee.

le operazioni vengono eseguite randomicamente, con importi randomici compresi tra 10 € e 500 € e un intervallo di 500 ms tra un'operazione e l'altra.

il salvataggio (lo storico dei pagamenti) avviene sul file: "movimento.txt" in modalità append

