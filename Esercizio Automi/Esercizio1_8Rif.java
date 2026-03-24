public class Esercizio1_8Rif // stranamente svolto velocemente da solo
{
    
    public static boolean scan(String s) 
    {    
        int state = 1; // Stato a Q1 (ho cambiato da 0 perchè su foglio ho iniziato con 1..)
        int i = 0; // la variabile "i" fa da indice come di norma che punta al prossimo carattere della stringa "s" da analizzare       

        while (state >= 0 && i < s.length()){
            final char ch = s.charAt(i++); // niente di nuovo fino ad ora, i che punta alla s
            
            switch(state) { // giochino per filtrare tra stati accettabili o meno
                
                case 1: //start, onesto vorrei spiegare ma ho scritto su foglio a4 tutto il procedimento..
                    if(ch >= '0' && ch <= '9') {
                        state = 8;
                    }
                    else if (ch == '+' || ch == '-') {
                        state = 7;
                    }
                    else if (ch=='.'){
                        state = 2;
                    }
                    else{
                        state = -1;
                    }
                    break;

                case 2: // N dopo punto
                    if(ch >= '0' && ch <= '9') {
                        state = 3;
                    }
                    else{
                        state = -1;
                    }
                    break;
                
                case 3: // STATO FINALE N
                    if (ch=='e') {  // e dopo N
                        state = 4;
                    }
                    else if(ch >= '0' && ch <= '9') {
                        state = 3;
                    }
                    else {
                        state = -1;
                    }
                    break;
                
                case 4:
                    if(ch >= '0' && ch <= '9') {
                        state = 6;                   
                    }
                    else if (ch == '+' || ch == '-') {
                        state = 5;
                    }
                    else {
                        state = -1;
                    }
                    break;
            
                case 5:
                    if(ch >= '0' && ch <= '9') {
                        state = 6;                   
                    }
                    else {
                        state = -1;
                    }
                    break;

                case 6: // STATO FINALE
                    if(ch >= '0' && ch <= '9') {
                        state = 6;                   
                    }
                    else {
                        state = -1;
                    }
                    break;
                
                case 7:
                    if(ch >= '0' && ch <= '9') {
                        state = 8;                   
                    }
                    else if (ch=='.'){
                        state = 9;
                    }
                    else {
                        state = -1;
                    }
                    break;

                case 8: // Stato Finale
                    if(ch >= '0' && ch <= '9') {
                        state = 8;                   
                    }
                    else if (ch=='.'){
                        state = 9;
                    }
                    else if (ch=='e') {  // e dopo N
                        state = 10;
                    }
                    else {
                        state = -1;
                    }
                    break;
                    
                case 9:
                    if (ch >= '0' && ch <= '9') {
                        state = 14;                   
                    }
                    else {
                        state = -1;
                    }
                    break;
                
                case 10:
                    if(ch >= '0' && ch <= '9') {
                        state = 12;                   
                    }
                    else if (ch == '+' || ch == '-') {
                        state = 14;
                    }
                    else {
                        state = -1;
                    }
                    break;

                case 11: // Stato FINALE
                    if(ch >= '0' && ch <= '9') {
                        state = 11;                   
                    }
                    else {
                        state = -1;
                    }
                    break;
                
                case 12: // Stato Finale
                    if(ch >= '0' && ch <= '9') {
                        state = 12;                   
                    }
                    else if (ch=='.'){
                        state = 13;
                    }
                    else {
                        state = -1;
                    }
                    break;

                case 13:
                    if(ch >= '0' && ch <= '9') {
                        state = 11;                   
                    }
                    else {
                        state = -1;
                    }
                    break;

                case 14: // Stato FINALE
                    if(ch >= '0' && ch <= '9') {
                        state = 14;                   
                    }
                    else if (ch=='e') {  // e dopo N
                        state = 15;
                    }
                    else {
                        state = -1;
                    }
                    break;

                case 15:
                    if(ch >= '0' && ch <= '9') {
                        state = 17;                   
                    }
                    else if (ch == '+' || ch == '-') {
                        state = 16;
                    }
                    else {
                        state = -1;
                    }
                    break;
                
                case 16:
                    if(ch >= '0' && ch <= '9') {
                        state = 17;                   
                    }
                    else {
                        state = -1;
                    }
                    break;
                
                case 17: // Stato FINALE
                    if(ch >= '0' && ch <= '9') {
                        state = 17;                   
                    }
                    else {
                        state = -1;
                    }
                    break;

                }        
              }
        return (state==8 || state==3 || state==6 || state==12 || state==11 || state== 14 || state==17); // se rimango in questi stati PERFETTO! (NB sono tutti quelli numerici)
    }
 
    public static void main(String[] args) {
         System.out.println(scan("++3") ? "OK" : "NOPE"); // FUNZIONA!! (sono fiero di me stesso giuro)
    }
}