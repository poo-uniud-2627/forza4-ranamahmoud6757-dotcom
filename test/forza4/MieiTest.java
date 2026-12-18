// Forza 4 — Programmazione Orientata agli Oggetti e Laboratorio, Udine, a.a. 2026-27
package forza4;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * I vostri test: almeno cinque, scritti da voi PRIMA del codice di Forza4, partendo dal contratto
 * nei commenti di Forza4 (prepara, chiama, controlla).
 *
 * Sopra ogni test, una riga di commento, da sola, che comincia con «// Perché:» e dice quale errore
 * troverebbe nel codice di Forza4. La forma:
 *
 *     // Perché: un codice che … farebbe … invece di …
 *     @Test
 *     void unNomeCheDiceIlCaso() {
 *         Forza4 p = new Forza4();          // prepara
 *         …                                 // chiama
 *         assertEquals(…, …);               // controlla
 *     }
 *
 * Non copiate i test di Forza4Test: scrivete i vostri.
 *
 * Questo file è vostro: i test ufficiali non lo toccano. ConsegnaTest controlla che qui dentro ci
 * siano almeno cinque test, ognuno con il suo «Perché:».
 */
class MieiTest {

    /**
     * Un aiuto, se vi serve: gioca le colonne date, una dopo l'altra (comincia ROSSO), in una
     * partita nuova. Per esempio: Forza4 p = giocaTutte(new int[] {0, 0, 1});
     */
    private static Forza4 giocaTutte(int[] colonne) {
        Forza4 p = new Forza4();
        for (int c : colonne) {
            p.gioca(c);
        }
        return p;
    }
    // perchè: il primo turno deve essere di Rosso.
    @Test
    void cominciaRosso() {
        Forza4 p = new Forza4();
        assertEquals(Disco.ROSSO, p.getTurno());
    }
    // perchè: il primo disco deve cadere nella riga 0.
    @Test
    void primoDiscoInBasso(){
        Forza4 p = new Forza4();
        assertEquals(0,p.gioca(2));
        assertEquals(Disco.ROSSO, p.get(0, 2));
    }
    // perchè: dopo una mossa il turno deve cambiare.
    @Test
    void cambiaTurno(){
        Forza4 p = new Forza4();
        p.gioca(3);
        assertEquals(Disco.GIALLO, p.getTurno());
    }
    // Perché: una colonna inesistente non è valida.
    @Test
    void colonnaNonEsistente(){
        Forza4 p = new Forza4();
        assertFalse(p.isValida(7));
        assertThrows(IllegalArgumentException.class, () -> p.gioca(7));
        assertEquals(Disco.ROSSO, p.getTurno());

    }
    // perchè: quattro dischi verticali devono far vincere.
    @Test
    void vittoriaVerticale(){
        Forza4 p = new Forza4();
        p.gioca(0); // R
        p.gioca(1); // G
        p.gioca(0); // R
        p.gioca(1); // G
        p.gioca(0); // R
        p.gioca(1); // G
        p.gioca(0); // R
        assertEquals(Disco.ROSSO, p.getVincitore());
        assertTrue(p.isFinita());
    }


}
