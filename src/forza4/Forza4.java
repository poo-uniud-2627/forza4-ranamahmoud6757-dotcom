// Forza 4 — Programmazione Orientata agli Oggetti e Laboratorio, Udine, a.a. 2026-27
package forza4;

/**
 * Una partita di Forza 4.
 *
 * La griglia sta in piedi: 6 righe e 7 colonne. Le righe si contano dal basso (la riga 0 è quella
 * in basso, la 5 quella in alto), le colonne da sinistra (da 0 a 6).
 *
 * Le regole:
 * 1. Comincia ROSSO; poi si gioca a turno.
 * 2. Chi ha il turno sceglie una colonna non piena e ci lascia cadere un suo disco: il disco scende
 *    nella casella libera più in basso di quella colonna.
 * 3. Vince chi mette quattro (o più) dischi del suo colore in fila: in orizzontale, in verticale o
 *    in diagonale (nei due sensi). Lì la partita finisce, e non si gioca più.
 * 4. Se la griglia si riempie e nessuno ha vinto, la partita finisce pari. Se l'ultima mossa riempie
 *    la griglia e fa quattro in fila, vince chi l'ha giocata.
 *
 * Invariante: in ogni colonna i dischi stanno uno sopra l'altro a partire dalla riga 0, senza caselle
 * vuote in mezzo; i dischi rossi sono tanti quanti i gialli, o uno in più.
 *
 * Come tenete le caselle lo decidete voi. Nel repository ci sono anche i pezzi dei giochi del corso
 * (src/griglia e src/tris): potete riusarli.
 *
 * In fondo alla classe ci sono già due metodi privati, quattroInFila e uguali: dicono se il disco
 * appena messo fa quattro in fila. Usano solo get: funzionano quando get è scritto.
 */
public class Forza4 {

    /** Quante righe ha la griglia. */
    public static final int RIGHE = 6;
    /** Quante colonne ha la griglia. */ 
    public static final int COLONNE = 7;

    private Disco[][] griglia; // TODO: come tenete le caselle è a vostra scelta
    private Disco turno; // TODO: chi ha il turno, o null se la partita è finita
    private Disco vincitore; // TODO: chi ha vinto, o null se non ha vinto nessuno
    private int mosse; // TODO: quante mosse sono state giocate

    /**
     * Una partita nuova.
     * ensures: tutte le caselle sono vuote, tocca a ROSSO.
     */
    public Forza4() {
        griglia = new Disco[RIGHE][COLONNE]; // inizializza la griglia a null
        turno = Disco.ROSSO; // il primo turno è del disco rosso
        vincitore = null; // inizialmente non c'è vincitore
        mosse = 0; // inizialmente non ci sono mosse giocate
    }

    /**
     * Chi deve giocare adesso.
     * ensures: ROSSO o GIALLO; a partita finita null, perché non deve giocare nessuno.
     */
    public Disco getTurno() {
        return turno; // TODO
    }

    /**
     * Il disco in una casella (la riga 0 è quella in basso).
     * requires: niente.
     * ensures: il disco nella casella, o null se è vuota. Se riga non è fra 0 e 5, o colonna non è
     *   fra 0 e 6, lancia IllegalArgumentException.
     */
    public Disco get(int riga, int colonna) {
        if (riga < 0 || riga >= RIGHE || colonna < 0 || colonna >= COLONNE) {
            throw new IllegalArgumentException("Riga o colonna fuori dai limiti");
        }
        return griglia[riga][colonna]; // TODO
    }

    /**
     * Si può giocare in quella colonna?
     * requires: niente.
     * ensures: vero se la partita non è finita, la colonna è fra 0 e 6 e non è piena; altrimenti
     *   falso. Non lancia eccezioni: per una colonna che non esiste è falso.
     */
    public boolean isValida(int colonna) {
        if (isFinita() || colonna < 0 || colonna >= COLONNE) {
            return false;
        }
        return griglia[RIGHE - 1][colonna] == null; // TODO
    }

    /**
     * Lascia cadere un disco di chi ha il turno nella colonna.
     * requires: niente (una mossa non valida è gestita qui sotto, con un'eccezione).
     * ensures: se isValida(colonna) è vero, il disco si ferma nella casella libera più in basso della
     *   colonna, e il metodo restituisce la riga di quella casella (0 se la colonna era vuota). Poi:
     *   se la mossa fa quattro in fila, la partita finisce e la vince chi ha giocato; se riempie la
     *   griglia senza quattro in fila, la partita finisce pari; altrimenti il turno passa all'altro.
     *   Se isValida(colonna) è falso, lancia IllegalArgumentException e la partita non cambia.
     */
    public int gioca(int colonna) {
        if (!isValida(colonna)) {
            throw new IllegalArgumentException("Mossa non valida");
        }

        // Trova la riga più bassa libera nella colonna
        int riga = 0;
        while (riga < RIGHE && griglia[riga][colonna] != null) {
            riga++;
        }

        // Metti il disco nella casella
        griglia[riga][colonna] = turno;
        mosse++;

        // Controlla se qualcuno ha vinto
        if (quattroInFila(riga, colonna)) {
            vincitore = turno;
            turno = null; // La partita è finita
        } else if (mosse == RIGHE * COLONNE) {
            turno = null; // La partita è finita pari
        } else {
            // Passa il turno all'altro giocatore
            turno = (turno == Disco.ROSSO) ? Disco.GIALLO : Disco.ROSSO;
        }

        return riga;
    }

    /**
     * Chi ha vinto.
     * ensures: il colore di chi ha vinto, o null se non ha vinto nessuno (ancora, o perché è finita pari).
     */
    public Disco getVincitore() {
        return vincitore; // TODO
    }

    /**
     * La partita è finita?
     * ensures: vero se qualcuno ha vinto, o se la griglia è piena.
     */
    public boolean isFinita() {
        return vincitore != null || mosse == RIGHE * COLONNE; // TODO
    }

    // ---------------------------------------------------------------------------------------------
    // Già scritti: non serve cambiarli. Usano solo get, quindi non dipendono da come tenete le caselle.

    /**
     * Il disco nella casella (riga, colonna) fa quattro in fila?
     * requires: la casella (riga, colonna) esiste e non è vuota.
     * ensures: vero se il disco in (riga, colonna) è in una fila di almeno quattro dischi del suo
     *   colore, in orizzontale, in verticale o in una delle due diagonali; altrimenti falso.
     *   Non cambia la partita.
     */
    private boolean quattroInFila(int riga, int colonna) {
        int[][] direzioni = {{0, 1}, {1, 0}, {1, 1}, {1, -1}};   // orizzontale, verticale, due diagonali
        for (int[] d : direzioni) {
            int inFila = 1 + uguali(riga, colonna, d[0], d[1]) + uguali(riga, colonna, -d[0], -d[1]);
            if (inFila >= 4) {
                return true;
            }
        }
        return false;
    }

    /**
     * Quanti dischi uguali a quello in (riga, colonna) ci sono di seguito, nella direzione (dr, dc).
     * requires: la casella (riga, colonna) esiste e non è vuota; dr e dc valgono -1, 0 o 1.
     * ensures: il numero di dischi dello stesso colore che si incontrano partendo dalla casella
     *   accanto, nella direzione (dr, dc), fino al primo disco diverso, alla prima casella vuota o al
     *   bordo della griglia. La casella (riga, colonna) non si conta. Non cambia la partita.
     */
    private int uguali(int riga, int colonna, int dr, int dc) {
        Disco d = get(riga, colonna);
        int n = 0;
        int r = riga + dr, c = colonna + dc;
        while (r >= 0 && r < RIGHE && c >= 0 && c < COLONNE && get(r, c) == d) {
            n++;
            r += dr;
            c += dc;
        }
        return n;
    }
}
