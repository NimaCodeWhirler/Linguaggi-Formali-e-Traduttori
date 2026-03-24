public class Esercizio1_10 { //Per Questo esercizio ho dovuto chiedere una mano solo per capire cosa facesse perchè non lo capivo dal testo
    
    public static boolean scan(String s) 
    {    
        int state = 0; // Stato a Q0
        int i = 0; // la variabile "i" fa da indice come di norma che punta al prossimo carattere della stringa "s" da analizzare

        while (state >= 0 && i < s.length()){
            final char ch = s.charAt(i++); // niente di nuovo fino ad ora, i che punta alla s
            
            switch(state) { // giochino per filtrare tra stati accettabili o meno
                
                case 0:
                    if(ch == '*' || ch == 'a'){ // NB qua metto * e a perchè se lette sono in una casistica di Stato FINALE
                        state = 1;
                    }
                    else if(ch == '/'){
                        state = 2;
                    }
                    else{
                        state = -1;
                    }
                    break;

                case 1: // Stato FINALE raggiungibile sia con a che con x
                    if(ch == 'a' || ch == '*'){
                        state = 1;
                    }
                    else if(ch == '/'){
                        state = 2;
                    }
                    else{
                        state = -1; // Stato BOOM
                    }
                    break;

                case 2:
                    if(ch == 'a'){
                        state = 1;
                    }
                    else if(ch == '*'){
                        state = 3;
                    }
                    else if(ch == '/'){
                        state = 2;
                    }
                    else{
                        state = -1; // Stato BOOM
                    }
                    break;

                case 3:
                    if(ch == 'a' || ch == '/'){
                        state = 3;
                    }
                    else if(ch == '*'){
                        state = 4;
                    }
                    else{
                        state = -1; // Stato BOOM
                    }
                    break;

                case 4:
                    if(ch == 'a'){
                        state = 3;
                    }
                    else if(ch == '/'){
                        state = 5;
                    }
                    else if(ch == '*'){
                        state = 4;
                    }
                    else{
                        state = -1; // Stato BOOM
                    }
                    break;

                case 5:
                    if(ch == 'a' || ch == '*'){
                        state = 5;
                    }
                    else if(ch == '/'){
                        state = 6;
                    }
                    else{
                        state = -1; // Stato BOOM
                    }
                    break;

                case 6:
                    if(ch == 'a'){
                        state = 5;
                    }
                    else if(ch == '*'){
                        state = 3;
                    }
                    else if(ch == '/'){
                        state = 6;
                    }
                    else{
                        state = -1; // Stato BOOM FINALE STOOOOOOOOOOOOOOOOOP
                    }
                    break;
                

            }
        }
        return (state==5 || state== 6 || state ==1 || state ==2); // Non pochi problemi di confusione..
}
    public static void main(String[] args) {
        System.out.println(scan("aa/*aa") ? "OK" : "NOPE"); // FUNZIONA!! Questo esercizio è stato un disastro mentale
    }
}

/*HO Fatto un brutale brute Forcing per capire come dovessi far funzionare il codice
 * NON era diffilissimo ma appunto solo il capire il suo funzionamento mi ha dato non pochi problemi :-( */