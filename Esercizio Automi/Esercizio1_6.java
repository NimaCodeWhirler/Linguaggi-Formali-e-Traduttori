public class Esercizio1_6 // stranamente svolto velocemente da solo!!!!!
{
    
    public static boolean scan(String s) 
    {    
        int state = 0; // Stato a Q0
        int i = 0; // la variabile "i" fa da indice come di norma che punta al prossimo carattere della stringa "s" da analizzare

        while (state >= 0 && i < s.length()){
            final char ch = s.charAt(i++); // niente di nuovo fino ad ora, i che punta alla s
            
            switch(state) { // giochino per filtrare tra stati accettabili o meno
                
                case 0: // Stato Q0 senza stringhe o con 3 lettere finali diverse da a
                    if(ch=='b')
                        state=0;
                    else if (ch=='a')
                        state=3;
                    else
                        state=-1;
                    break;

                case 1: // Stato Q1 con 2 lettere finali diverse da a (puù essere finale!)
                    if(ch=='b')
                        state=0;
                    else if (ch=='a')
                        state=3;
                    else
                        state=-1;
                    break;

                case 2: // Stato Q1 con 1 lettera finali diverse da a (puù essere finale!)
                    if(ch=='b')
                        state=1;
                    else if (ch=='a')
                        state=3;
                    else
                        state=-1;
                    break;
                    
                case 3: // Stato Q3 con 0 lettere finali diverse da a (puù essere finale!)
                    if(ch=='b')
                        state=2;
                    else if (ch=='a')
                        state=3;
                    else
                        state=-1;
                    break;
 
            }
        }
        return (state==3 || state==2 || state==1 ); // se rimango in questi stati PERFETTO!
    }
 
    public static void main(String[] args) {
        System.out.println(scan("aabbb") ? "OK" : "NOPE"); // FUNZIONA!!
    }
}