public class Esercizio1_4 // copiato e incollato da "Esercizio1_3" ma da aggiustare
{
    
    public static boolean scan(String s) 
    {    
        int state = 0; // Stato a Q0
        int i = 0; // la variabile "i" fa da indice come di norma che punta al prossimo carattere della stringa "s" da analizzare

        while (state >= 0 && i < s.length()){
            final char ch = s.charAt(i++); // niente di nuovo fino ad ora, i che punta alla s

            // Ora devo fare in modo che accetti anche lo spazio contandolo come nullo

            switch(state) { // giochino per filtrare tra stati accettabili o meno
                
                case 0: // Stato Q0 di partenza
                    if (ch=='1' || ch=='3' || ch=='5' || ch=='7' || ch=='9') // se vale Ndispari vai a..
                        state = 1; // stato Q1
                    else if (ch=='0' || ch=='2' || ch=='4' || ch=='6' || ch=='8') // se vale Npari vai a..
                        state = 2; // stato Q2
                    else if (ch==' ') // lo spazio si indica con (' ') e se lo leggo devo andare a..
                        state = 0; // Non conta progresso il che è fattuale e rimango a Q0
                    else // se non è un numero vai a..
                        state=-1; // Stato BOOM
                    break;
 
                case 1: // Stato Q1 Dispari (scrivo per ricordarmelo)
                    if((ch >= 'L' && ch <= 'Z')) // se Cognome ha lettera L fino a Z
                        state=3; // Stato Q3 (sarà anche Stato finale sotto test)            
                    else if (ch=='1' || ch=='3' || ch=='5' || ch=='7' || ch=='9') // se Ndispari vai a..
                        state = 1; // rimango qua a stato Q1 e controllo la nextLetter
                    else if (ch=='0' || ch=='2' || ch=='4' || ch=='6' || ch=='8') // se Npari vai a..
                        state = 2; // vado in Q2 che è lo stato dei pari
                    else if((ch >= 'l' && ch <= 'z')) // un cognome non inizia con lettera minuscola vai a..
                        state=-1; // Stato BOOM
                    else if (ch==' ') // lo spazio si indica con (' ') e se lo leggo devo andare a..
                        state = 5; // Stato Q5 (sotto più spiegazioni)
                    else // se non è nessun di questi casi vai a..
                        state=-1; // Stato BOOM
                    break;
 
                case 2: // Stato Q2 Pari (scrivo per ricordarmelo)
                    if((ch >= 'A' && ch <= 'K')) // se Cognome ha lettera A fino a K
                        state=4; // Stato Q4 (sarà anche Stato finale sotto test)
                    else if (ch=='1' || ch=='3' || ch=='5' || ch=='7' || ch=='9') // se Ndispari vai a..
                        state = 1; // Stato Q1
                    else if (ch=='0' || ch=='2' || ch=='4' || ch=='6' || ch=='8') // se Npari vai a..
                        state = 2; // Stato Q2
                    else if((ch >= 'a' && ch <= 'k'))  
                        state=-1; // Stato Boom
                    else // se non è nessun di questi casi vai a..
                        state=-1; // Stato BOOM
                    break;
 
                case 3:
                    if((ch >= 'a' && ch <= 'z')) // Check lettera
                        state=3; // rimani qui Stato Q3 e prossima lettera  
                    else if (ch==' ')
                        state=6;
                    else // non è tra a e z quindi non è una stringa riconosciuta vai a..
                        state=-1; // Stato BOOM
                    break;
 
                case 4:
                    if((ch >= 'a' && ch <= 'z')) // Check lettera
                        state=4; // rimani qui Stato Q3 e prossima lettera              
                        else if (ch==' ')
                        state=7;
                        else // non è tra a e z quindi non è una stringa riconosciuta vai a..
                        state=-1; // Stato BOOM
                    break;

                case 5: // spazio in mezzo, lo chiamo Stato Limbo
                    if (ch==' ') // se leggo spazio dovrei rimanere in questo stato Limbo
                        state= 5; // rimango in stato Limbo
                    else if((ch >= 'L' && ch <= 'Z')) // se leggo queste lettere esco da questo stato Limbo
                        state= 3; // Ritornando a Q3
                    else if((ch >= 'A' && ch <= 'K')) // se leggo queste lettere esco da questo stato Limbo
                        state= 4; // ritornando a Q4
                    else // se non è una maiuscola
                        state =-1; // dopo il numero se finisco con nada STATO BOOM
                    break;
                     
                case 6: // Stato dove metto spazio dopo la minuscola
                    if(ch==' ')
                        state = 6;
                    else if ((ch >= 'A' && ch <= 'Z'))
                        state = 3;
                    else
                        state = -1;
                    break;

                case 7: // Stato dove metto spazio dopo la minuscola
                    if(ch==' ')
                        state = 7;
                    else if ((ch >= 'A' && ch <= 'Z'))
                        state = 3;
                    else
                        state = -1;
                    break;
                

            }
        }
        return (state==3 || state==4 || state == 6 || state == 7); // se rimango in questi state OK
    }
 
    public static void main(String[] args) {
        System.out.println(scan("213 Pa Paperino ") ? "OK" : "NOPE"); // FUNZIONA!!
    }
}