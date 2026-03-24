public class Esercizio1_9 {
    
    public static boolean scan(String s) 
    {    
        int state = 0; // Stato a Q0
        int i = 0; // la variabile "i" fa da indice come di norma che punta al prossimo carattere della stringa "s" da analizzare

        while (state >= 0 && i < s.length()){
            final char ch = s.charAt(i++); // niente di nuovo fino ad ora, i che punta alla s
            
            switch(state) { // giochino per filtrare tra stati accettabili o meno
                
                case 0: // Stato Q0 dove leggo /
                    if(ch=='/' ){ // Start di '/'
                        state=1;
                    }
                    else {
                        state=-1; // Stato BOOM
                        ;
                    }
                    break;
                
                case 1: // Stato Q1 dove dovrebbe leggere *
                    if(ch=='*'){
                        state = 2;
                    }
                    else {
                        state = -1; // Stato BOOM
                    }
                    break;
                

                case 2:
                    if(ch=='a' || ch=='/'){
                        state = 3;
                    }    
                    else if (ch == '*'){
                        state = 4;
                    }
                    else {
                        state = -1; // Stato BOOM
                    }
                    break;
                
                case 3: // Sort of Stato Limbo???
                    if(ch=='a' || ch=='/'){
                        state = 3;
                    }
                    else if (ch == '*'){
                        state = 4;
                    }
                    else {
                        state = -1; // Stato BOOM
                    }
                    break;
                
                case 4: // STATO Q4 ANTECEDENTE AL FINALE
                    if(ch=='a'){
                        state = 3;
                    }
                    else if (ch == '*') {
                        state = 4;
                    }
                    else if (ch=='/') {
                        state = 5; // STATO FINALE
                    }
                    else {
                        state =-1; // Stato BOOM
                    }
                    break;
                
                case 5:
                    state=-1; // Stato BOOM, qua perchè ho letto un altro carattere
                    break;
                

            }
        }
        return (state==5); // se rimango in questo stato PERFETTO!
    }
 
    public static void main(String[] args) {
        System.out.println(scan("/**/***/") ? "OK" : "NOPE"); // FUNZIONA!! Mi ha dato qualche problema inizialmente perchè sono un criminale e ho messo X al posto di *
    }
}
