import java.io.*;  
// ho cancellato la libreria java.util perchè non serviva

public class Lexer {

    public static int line = 1;
    private char peek = ' '; // Carattere nominato peek (cioè sbircia e ci serve per lo svolgimento del Lexer)
    
    private void readch(BufferedReader br) {
        try {
            peek = (char) br.read();
        } catch (IOException exc) {
            peek = (char) -1; // ERROR
        }
    }

    public Token lexical_scan(BufferedReader br) {
        while (peek == ' ' || peek == '\t' || peek == '\n'  || peek == '\r'  || peek == '/' ) { // se leggo questi caratteri faccio X
            if (peek == '/') { // se leggo '/' (serve per il commento) 
                readch(br);
                if (peek == '*') { // se leggo poi '*' sono dentro il commento (mancano poi */ per chiuderlo)
                    readch(br);
                    boolean close = true;
                    
                    while (close && peek != (char) -1) {
                        if (peek == '*') { // lettura di '*'
                            readch(br);
                            if (peek == '/') { // lettura di '/' conta che ci entro solo se ho soddisfatto la * antecedente
                                close = false;
                            }
                        }
                        if (peek == '\n') { // se leggo \n mando a capo
                            line++;
                        }
                        readch(br);
                    }
                    
                    if (close && peek == (char) -1) {
                        System.out.println("Il commento è stato chiuso NON CORRETTAMENTE");
                        return null;
                    }

                } 
                
                else if (peek == '/')  { // commento singola linea
                    while (peek != '\n' && peek != (char) -1) {
                        readch(br);
                    }
                } 
                else {
                    return Token.div;
                }
            }
           
            if (peek == '\n') { // vado a capo
                line++;
            }

            readch(br);
        }
        
        switch (peek) { // peek = sbircia, praticamente qua sto guardando il carattere e poi li collego ad ogni Token
            case '!':
                peek = ' ';
                return Token.not;
            
            case '(': // devo andare a guardare nel file token la specifica della variabile in questione come nel caso suggerito sopra
                peek = ' ';
                return Token.lpt; 
            
            case ')':
                peek = ' ';
                return Token.rpt;
                
            case '[':
                peek = ' ';
                return Token.lpq;
            
            case ']':
                peek = ' ';
                return Token.rpq; 
            
            case '{':
                peek = ' ';
                return Token.lpg; 

            case '}':
                peek = ' ';
                return Token.rpg;

            case '+':
                peek = ' ';
                return Token.plus;

            case '-':
                peek = ' ';
                return Token.minus; 

            case '*':
                peek = ' ';
                return Token.mult;

            case '/':
                peek = ' ';
                return Token.div;
            
            case ';':
                peek = ' ';
                return Token.semicolon;

            case',':
                peek = ' ';
                return Token.comma;

	// ... gestire i casi di ( ) [ ] { } + - * / ; , ... 
    // FATTO!!!!!
	
            case '&': // per esempio nel caso della AND so che deve essere scritto && quindi devo leggerne due di caratteri
                readch(br);
                if (peek == '&') { // se sbircio e leggo AND..
                    peek = ' ';
                    return Word.and;
                } else {
                    System.err.println("Erroneous character"
                            + " after & : "  + peek );
                    return null;
                }
            
            case '|': //  ho preso dal caso della AND di sopra e modificato
                readch(br);
                if(peek == '|'){
                    peek = ' ';
                    return Word.or;
                } else {
                    System.err.println("Erroneous character"
                            + " after | : "  + peek );
                    return null;
                }
            
            case '<': // qua Semplicemente osservo i possibili casi con il minore
                readch(br);
                switch(peek){
                    case '>':
                        peek = ' ';
                        return Word.ne; // sto guardando word.java ricorda '<>'
                    
                    case '=':
                        peek = ' ';
                        return Word.le; // less equal

                    default:
                        peek = ' ';
                        return Word.lt; // non letto altro 'less'
                }

            case '>': // qua ci sono i casi con il maggiore..
                readch(br);
                switch(peek){
                    case '=':
                        peek = ' ';
                        return Word.ge; // greater equal in caso..

                    default:
                        peek = ' ';
                        return Word.gt; // non letto altro greater
                }

            case '=': // casi con uguale, qua devo stare attento che è diverso fare == e =
                readch(br);
                if(peek == '='){
                    peek = ' ';
                    return Word.eq;  // equals
                } else {
                    System.err.println("Erroneous character"
                            + " after = : "  + peek );
                    return null; // non rispetta il condizionale perchè sarebbe assegnazione..
                }



	// ... gestire i casi di || < > <= >= == <> ... // come da testo dobbiamo fixare quei casi che non accetta
    // come da testo dobbiamo fixare quei casi che non accetta
    // RISOLTO FACENDO ANCHE DEI TAGLI!


            case (char)-1: // caso finisca
                return new Token(Tag.EOF);

            default:
                if (peek == '_' || Character.isLetter(peek)) { // mi sono permesso di aggiungere una OR per semplificare notevolmente il corpo del codice
                    String s = ""; // le stringhe vanno messe con "" e 's' perchè di base per stringhe abbiamo usato s
                    
                    while (peek == '_' || Character.isDigit(peek) || Character.isLetter(peek)){ // Questo while lo uso tale che appena finito queste casistiche possa uscire
                    s = s + peek;
                    readch(br);
                }
            
    // la stringa s se è uguale ai token della classe WORD returna
                
                 if(s.compareTo("assign") == 0){
                        return Word.assign;
                    } 
                    else if (s.compareTo("to") == 0){
                        return Word.to;
                    } 
                    else if(s.compareTo("conditional") == 0){
                        return Word.conditional;
                    }
                    else if(s.compareTo("option") == 0){
                        return Word.option;
                    }
                    else if(s.compareTo("while") == 0){
                        return Word.whiletok;
                    }
                    else if(s.compareTo("begin") == 0){
                        return Word.begin;
                    }
                    else if(s.compareTo("end") == 0){
                        return Word.end;
                    }
                    else if(s.compareTo("print") == 0){
                        return Word.print;
                    }
                    else if(s.compareTo("read") == 0){
                        return Word.read;
                    }
                    else if(s.compareTo("do") == 0){
                        return Word.dotok;
                    }
                    else if(s.compareTo("else") == 0){
                        return Word.elsetok;
                    }
                    else{
                        return new Word(Tag.ID, s); // Se non rispetta nessuno di queste corrispondenze sopra crea semplicemente un nuovo ID cioè letter [257]
                    }
    
    // ... gestire il caso degli identificatori e delle parole chiave //
    // infiniti problemi causati da una dichiarazione sbagliata.. però dovrebbe funzionare poi testiamo!

                } 
                
                else if (Character.isDigit(peek)) {

                    int calcolo = 0; 
                    while(Character.isDigit(peek) && !Character.isLetter(peek) && peek != '_'){ // leggo il carattere finchè non è un numero
                        int n = (int) peek - 48; // qua n serve per sapere il valore INT corrente, 48 perchè in ascii 0 = 48 in ascii
                        calcolo = calcolo*10 + n; // moltiplico calcolo *10 e sommo n
                        readch(br);
                    }

                    return new NumberTok(Tag.NUM, calcolo); // .NUM perchè NUM  in tag è per i numeri

                } 
                
	// ... gestire il caso dei numeri ... //
    // dopo leggera spiegazione ho risolto, da solo sbagliavo ragionamento

                else {
                        System.err.println("Erroneous character: " 
                                + peek );
                        return null;
                }
         }
    }
		
    public static void main(String[] args) {
        Lexer lex = new Lexer();
        String path = "input.lft"; // il percorso del file da leggere
        try {
            BufferedReader br = new BufferedReader(new FileReader(path));
            Token tok;
            do {
                tok = lex.lexical_scan(br);
                System.out.println("Scan: " + tok);
            } while (tok.tag != Tag.EOF);
            br.close();
        } catch (IOException e) {e.printStackTrace();}    
    }

}

// Qua è stato più semplice, l'idea era quella di far rispettare i Vincoli dei commenti
