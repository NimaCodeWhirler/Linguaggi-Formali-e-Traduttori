public class Esercizio1_5 // copiato e incollato da "Esercizio1_4" ma da aggiustare swappando numeri e cognome
{
    
    public static boolean scan(String s) 
    {    
        int state = 0; // Stato a Q0
        int i = 0; // la variabile "i" fa da indice come di norma che punta al prossimo carattere della stringa "s" da analizzare

        while (state >= 0 && i < s.length()){
            final char ch = s.charAt(i++); // niente di nuovo fino ad ora, i che punta alla s

            // Ora devo fare in modo che accetti anche lo spazio contandolo come nullo

            switch(state) { // giochino per filtrare tra stati accettabili o meno
                
                case 0:
                    if((ch >= 'L' && ch <= 'Z'))
                        state = 1;
                    else if (ch == ' ')
                        state = 0;
                    else if((ch >= 'A' && ch <= 'K'))
                        state = 2;
                    else
                        state = -1;
                    break;
                
                case 1:
                    if((ch >= 'a' && ch <= 'z'))
                        state = 3;
                    else if(ch == ' ')
                        state = 5;
                    else
                        state = -1;
                    break;

                case 2:
                    if((ch >= 'a' && ch <= 'z'))
                        state = 4;
                    else if(ch == ' ')
                        state = 6;
                    else
                        state = -1;
                    break;
                
                case 4:
                    if((ch >= 'a' && ch <= 'z'))
                        state = 4;
                    else if (ch == ' ')
                        state = 6;
                    else if (ch=='1' || ch=='3' || ch=='5' || ch=='7' || ch=='9') // se Ndispari vai a..
                        state = 11;
                    else if (ch=='0' || ch=='2' || ch=='4' || ch=='6' || ch=='8') // se Npari vai a..
                        state = 7;
                    break;

                case 5:
                    if((ch >= 'A' && ch <= 'Z'))
                        state = 1;
                    else if(ch == ' ')
                        state = 5;
                    else if (ch=='1' || ch=='3' || ch=='5' || ch=='7' || ch=='9') // se Ndispari vai a..
                        state = 9;
                    else if (ch=='0' || ch=='2' || ch=='4' || ch=='6' || ch=='8') // se Npari vai a..
                        state = 8;
                    else
                        state = -1;
                    break;    
                
                case 6:
                    if((ch >= 'A' && ch <= 'Z'))
                        state = 2;
                    else if(ch == ' ')
                        state = 6;
                    else if (ch=='1' || ch=='3' || ch=='5' || ch=='7' || ch=='9') // se Ndispari vai a..
                        state = 11;
                    else if (ch=='0' || ch=='2' || ch=='4' || ch=='6' || ch=='8') // se Npari vai a..
                        state = 7;
                    else
                        state = -1;
                    break;
                
                case 7:
                    if(ch=='1' || ch=='3' || ch=='5' || ch=='7' || ch=='9') // se Ndispari vai a..
                        state = 11;
                    else if (ch=='0' || ch=='2' || ch=='4' || ch=='6' || ch=='8') // se Npari vai a..
                        state = 7;
                    else if (ch==' ')
                        state = 12;
                    else
                        state = -1;
                    break;
                
                case 11:
                    if(ch=='1' || ch=='3' || ch=='5' || ch=='7' || ch=='9') // se Ndispari vai a..
                        state = 11;
                    else if (ch=='0' || ch=='2' || ch=='4' || ch=='6' || ch=='8') // se Npari vai a..
                        state = 7;
                    else
                        state = -1;
                    break;
                
                case 3:
                    if((ch >= 'a' && ch <= 'z'))
                        state = 3;
                    else if (ch == ' ')
                        state = 5;
                    else if (ch=='1' || ch=='3' || ch=='5' || ch=='7' || ch=='9') // se Ndispari vai a..
                        state = 9;
                    else if (ch=='0' || ch=='2' || ch=='4' || ch=='6' || ch=='8') // se Npari vai a..
                        state = 8;
                    break;

                case 8:
                    if(ch=='1' || ch=='3' || ch=='5' || ch=='7' || ch=='9') // se Ndispari vai a..
                        state = 9;
                    else if (ch=='0' || ch=='2' || ch=='4' || ch=='6' || ch=='8') // se Npari vai a..
                        state = 8;
                    else
                        state = -1;
                    break;

                case 9:
                    if(ch=='1' || ch=='3' || ch=='5' || ch=='7' || ch=='9') // se Ndispari vai a..
                        state = 9;
                    else if (ch=='0' || ch=='2' || ch=='4' || ch=='6' || ch=='8') // se Npari vai a..
                        state = 8;
                    else if (ch==' ')
                        state = 10;
                    else
                        state = -1;
                    break;

                case 10:
                    if(ch== ' ')
                        state =10;
                    else
                        state = -1;
                    break;

            }
        }
        return (state==9 || state==10 || state ==12  || state ==7 ); // se rimango in questi state OK
    }
 
    public static void main(String[] args) {
        System.out.println(scan(" Da Paperino 214 ") ? "OK" : "NOPE"); // FUNZIONA!!
    }
}
