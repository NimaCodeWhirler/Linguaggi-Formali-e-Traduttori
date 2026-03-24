/* La prima parte consiste nell'implementare un DFA (automa a stati finiti deterministico) in java */

/* Qua in figura [1] abbiamo un automa che riconosce solo l'alfabeto di {0,1} e riconosce le stringhe dove compaiono tre {0} consecutivi 
 * nel codice che vedremo in "listing 1" che rappresenta l'automa.
 */

public class Esercizio1_1
{
    /* L'automa stesso è all'interno del metodo scan che accetta la Stringa "s" e restituisce Booleano, 
     * esso mi dirà se la stringa appartiene o meno al linguaggio riconosciuto dall'automa. 
     */
    public static boolean scan(String s) 
    {
        int state = 0; // Lo stato dell'automa è rappresentato dalla variabile "state"
        int i = 0; // la variabile "i" fa da indice come di norma che punta al prossimo carattere della stringa "s" da analizzare
        
        /* Ora arriviamo al dunque, qui c'è il corpo del metodo (un ciclo) dove analizza il contenuto di "s" lettera alla volta
         * cambiando lo stato dell'automa (quindi il valore) 
         * se troveremo "state" a valore -1 vuol dire che è stato inserito un valore diverso da 0 e 1 e l'errore diventa terminale
         */
        while (state >= 0 && i < s.length()) { //quando ("state" è >= 0 E i < s.length) continua il programma N.B "s.length" indica il carattere oltre il finale
            final char ch = s.charAt(i++); // istanzio "ch", esso è un carattere ed ha il valore di "s" alla posizione "i"
            
            switch (state) {
                case 0: // Stato Q0
                if (ch == '0') // se ch == 0 vai a..
                    state = 1; // stato 1 come richiesto se vedo 0
                else if (ch == '1') // se leggo ch == 1 vai a..
                    state = 0; // stato iniziale 0
                else // se non leggo nè 1 nè 0 vai a...
                    state = -1; // termina boom
                break;
                case 1: // Stato Q1
                if (ch == '0')
                    state = 2;
                else if (ch == '1')
                    state = 0;
                else
                    state = -1;
                break;
                case 2: // Stato Q2
                if (ch == '0')
                    state = -1; /* MODIFICATO QUA, mi ha chiesto che al TERZO ZERO consecutivo non venga riconosciuto, il problema è che non trovo il senso in quanto non arrivo mai a Q3 (stato finale), credo di aver interpretato male il testo e basta :( 
                                 * sennò metto state = 3 e ritorna l'automa di base principale che può raggiungere uno stato finale e darmi l'output "OK"
                                */
                else if (ch == '1')
                    state = 0;
                else
                state = -1;
                break;
                case 3: // Stato Q3 (Stato Finale)
                if (ch == '0' || ch == '1')
                    state = 3;
                else
                    state = -1;
                break;
            }
        }
        return state == 3;
    }
    public static void main(String[] args)
    {
        System.out.println(scan("0") ? "OK" : "NOPE");
    }
}
