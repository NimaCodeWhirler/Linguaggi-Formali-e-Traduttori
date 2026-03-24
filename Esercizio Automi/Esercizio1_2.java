public class Esercizio1_2 {
    
    public static boolean scan(String s){
        
        int state = 0; // Stato di partenza Q0

        for (int i = 0; i < s.length(); i++){ // "i" è il puntatore che punterà al carattere in"s"
            char ch = s.charAt(i); // istanzio "s"

            switch(state){ // giochino dei case per muovermi tra state e filtrare come Esercizio1_1

                case 0: // Stato Q0
                    if(Character.isLetter(ch)) // se il carattere ch è una lettera..
                        state = 1; // se lettera vado in stato Q1 
                    else if(ch == '_') // se invece ch è uguale a underscore (_) vai a..
                        state = 2; // se underscore vado in stato Q2
                    else  // se non è lettera o underscore..
                        state = -1; // Stato BOOM
                    break;

                case 1: // Stato Q1
                    if(Character.isDigit(ch) || Character.isLetter(ch) || ch == '_') // se ch è un numero o è una lettera o è underscore vai a..
                        state = 1; // rimango in Q1 (sarà il nostro stato finale)
                    else // se non è numero o lettera (quindi underscore) vai a..
                        state = -1; // Stato BOOM
                    break;

                case 2: // Stato Q2 raggiungibile solo con start di UNDERSCORE (_)
                    if(ch == '_') // se il carattere è (_) sto facendo EPSILON quindi...
                        state = 2; // Quindi rimango nello stesso stato Q2 per controllare la next letter
                    else if(Character.isDigit(ch) || Character.isLetter(ch)) // se ch è un numero o è una lettera vai a..
                        state = 1; // Stato Q1
                    else  // Se non c'è nulla vai a..
                        state = -1; // Stato BOOM
                    break;      
            }
        }
        return state == 1; // se 1 vero 
    }

    public static void main (String [] args){
        System.out.println(scan("___") ? "OK" : "NOPE"); // Funziona!!
    }
}