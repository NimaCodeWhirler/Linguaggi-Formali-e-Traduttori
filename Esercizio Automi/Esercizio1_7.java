public class Esercizio1_7 // NB ho avuto qualche problema perchè sono stupido e sbagliavo un numero in qualche state MA dopo aver risolto mi sono sentito un genio

//nome: Nima 

{
    
    public static boolean scan(String s) 
    {    
        int state = 0; // Stato a Q0
        int i = 0; // la variabile "i" fa da indice come di norma che punta al prossimo carattere della stringa "s" da analizzare

        while (state >= 0 && i < s.length()){
            final char ch = s.charAt(i++); // niente di nuovo fino ad ora, i che punta alla s
            
            switch(state) { // giochino per filtrare tra stati accettabili o meno
                
                case 0: // Stato Q0 dove leggo N
                    if(ch=='N' ){ // NB che ho messo AND perchè deve soddisfare 2 condizioni, qua sono ancora al primo stato ma facendo poi copia incolla tra Case 0,1,2,3 ho tenuto il <2 (nel primo caso sarà sempre <2), questa cosa cambiava se si inseriva il carattere spazio (' ')
                        state=1;
                    }
                    else {
                        state=5;
                        ;
                    }
                    break;
                
                case 1: // Stato Q1 dove leggo i
                    if(ch=='i'){ 
                        state=2;
                    }
                    else {
                        state = 6;
                    }
                    break;
                    
                case 2: // Stato Q2 dove leggo m
                    if(ch=='m'){
                        state=3;
                    }
                    else {
                        state = 7;
                    }
                    break;
                    
                case 3: // Stato Q3 dove leggo a
                    if(ch=='a'){
                        state=4; // stato FINALE
                    }
                    else {
                        state = 8;
                    }
                    break;
                
                case 4: // STATO FINALE
                    if((ch >= 'a' && ch <= 'z')){
                        state =-1;
                    }
                    else {
                        state= -1; // STATO BOOM
                    }
                    break;
                
                case 5: // Stato Alterato di 1 (1 errore)
                    if(ch=='i'){ 
                        state=6;
                    }
                    else {
                        state = -1;
                    }
                    break;
                
                case 6: // Stato Alterato di 2 (1 errore)
                    if(ch=='m'){ 
                        state=7;
                    }
                    else {
                        state = -1;
                    }
                    break;
                
                case 7: // Stato Alterato di 3 (1 errore)
                if(ch=='a'){ 
                    state=8;
                }
                else {
                    state = -1;
                }
                break;

                case 8: // Stato Alterato di 4 (1 errore) STATO FINALE
                    if((ch >= 'a' && ch <= 'z')){
                        state =-1;
                    }
                    else {
                        state= -1;
                    }
                    break;





            }
        }
        return (state==4 || state==8); // se rimango in questo stato PERFETTO! 
    }
 
    public static void main(String[] args) {
        System.out.println(scan("Nima") ? "OK" : "NOPE"); // FUNZIONA!! NB che però qua NON ho messo il conteggio degli spazi nè all'inizio e nè alla fine perchè non richiesto manco negli esempi
    }
}