import java.io.*;

// Mi mancano gli STATI BOOM..
// ESERCIZIO DI STRUTTURA: testa e Composizioni

public class Parser {
    private Lexer lex;
    private BufferedReader pbr;
    private Token look;
    public static String s;

    public Parser(Lexer l, BufferedReader br) {
        lex = l;
        pbr = br;
        move();
    }

    void move() { // next token letto
        look = lex.lexical_scan(pbr);
        System.out.println("token = " + look);
    }

    void error(String s) { // trova gli errori
	throw new Error("near line " + lex.line + ": " + s);
    }

    void match(int t) { // controlla se il tag è matchato con il simbolo
	if (look.tag == t) {
	    if (look.tag != Tag.EOF) move();
	} else error("syntax error");
    }

    /*Sto per scrivere i vari corpi del PDF all'interno delle loro TESTE
 * perciò anche per capire come fare consiglio di leggere le diapositive di riferimento per avere
 * una idea chiara di cosa io STIA FACENDO perchè letteralmente apre la mente
 */
    public void prog() { // inizio a creare la struttura dei miei corpi come da PDF stanto attento a vari switch
        
        statlist(); // metodo statlist()
        match(Tag.EOF); // metodo match(int x) usato per costruire il corpo e richiamare EOF

    }

    private void statlist() { // stessa cosa di prima, guardo e leggo statlist() in cosa si "scompone"

        stat();
        statlistp();

    }

    private void statlistp() { // statlistp() ha più corpi quindi devo vedere con cosa inizia

        switch (look.tag) { // grazie a look.tag posso vedere con cosa inizia e adeguare il parser
            case ';':
                match(';');
                stat();
                statlistp();
                break;

            default: // EPSILON
                break;

        }
    }

    private void stat(){ // metodo stat()

        switch (look.tag) { // anche qui devo fare look.tag perchè ha molto corpi
            case Tag.ASSIGN:
                match(Tag.ASSIGN);
                expr();
                match(Tag.TO);
                idlist();
                break;
            
            case Tag.PRINT:
                match(Tag.PRINT);
                match('[');
                exprlist();
                match(']');
                break;

            case Tag.READ:
                match(Tag.READ);
                match('[');
                idlist();
                match(']');
                break;

            case Tag.WHILE:
                match(Tag.WHILE);
                match('(');
                bexpr();
                match(')');
                stat();
                break;
            
            case Tag.COND:
                match(Tag.COND);
                match('[');
                optlist();
                match(']');
                if(look.tag == Tag.END) {
					match(Tag.END);
                }
                else if (look.tag == Tag.ELSE) {
                    match(Tag.ELSE);
                    stat();
                    match(Tag.END);
                }
                break;

            case '{':
                match('{');
                statlist();
                match('}');
                break;
            
            }
    }


    private void idlist(){ // idlist()
                
        match(Tag.ID);
        idlistp();
            
    }

    private void idlistp(){ // idlistp() + look.tag per vedere le casistiche
        switch(look.tag) {
            
            case ',':
                match(',');
                match(Tag.ID);
                idlistp();
                break;
            
            default: // EPSILON
                break;
        }
    }

    private void optlist(){
        
        optitem();
        optlistp();
    
    }

    private void optlistp(){

        if(look.tag == Tag.OPTION){
			optitem();
			optlistp();
		}

    }

    private void optitem(){

        match(Tag.OPTION);
        match('(');
        bexpr();
        match(')');
        match(Tag.DO);
        stat();

    }

    private void bexpr(){

        match(Tag.RELOP);
        expr();
        expr();

    }

    private void expr(){

        switch (look.tag) { 
            case '+':
                match('+');
                match('(');
                exprlist();
                match(')');
                break;

             case '-':
                match('-');
                expr();
                expr();
                break;

             case '/':
                match('/');
                expr();
                expr();
                break;

             case '*':
                match('*');
                match('(');
                exprlist();
                match(')');
                break;
            
             case Tag.NUM:     // visto numero
                match(Tag.NUM);
                break;
            
             case Tag.ID:      // visto Identificatore
                match(Tag.ID);
                break;
        
        }
    
    }

    private void exprlist(){

        expr();
        exprlistp();

    }

    public void exprlistp(){
    
        switch (look.tag) {
    
            case ',':
                match(',');
                expr();
                exprlist();
                break;
        
            default: 
                break;
        
        }
    
    }


    
		
    public static void main(String[] args) {
        Lexer lex = new Lexer();
        String path = "max_tre_num.lft"; // FUNZIONANO TUTTI VOGLIO PIANGERE, ho avuto un problema causa optilistp e un move() di troppo che mi ha bloccato letteralmente per ore
        try {
            BufferedReader br = new BufferedReader(new FileReader(path));
            Parser parser = new Parser(lex, br);
            parser.prog(); // modificato perchè rispetto al parser dell'esercizio 3_1 si parte da prog() rispetto a start()
            System.out.println("Input OK");
            br.close();
        } catch (IOException e) {e.printStackTrace();}
    }
}