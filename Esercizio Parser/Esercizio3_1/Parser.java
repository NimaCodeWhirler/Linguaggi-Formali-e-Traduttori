import java.io.*;

// Mi mancano gli STATI BOOM..
// ESERCIZIO DI STRUTTURA: testa e Composizioni

public class Parser {
    private Lexer lex;
    private BufferedReader pbr;
    private Token look;

    public Parser(Lexer l, BufferedReader br) {
        lex = l;
        pbr = br;
        move();
    }

    void move() { // Muove token per token
        look = lex.lexical_scan(pbr);
        System.out.println("token = " + look);
    }

    void error(String s) { // trova gli errori
	throw new Error("near line " + lex.line + ": " + s);
    }

    void match(int t) { // controlla se il tag è matchato con il simbolo, abuseremo di questo metodo è importante!!!!
	    if (look.tag == t) {
	    if (look.tag != Tag.EOF) move();
	} else error("syntax error");
    }
/*Sto per scrivere i vari corpi del PDF all'interno delle loro TESTE
 * perciò anche per capire come fare consiglio di leggere le diapositive di riferimento per avere
 * una idea chiara di cosa io STIA FACENDO perchè letteralmente apre la mente
 */
    public void start() { // Testa della produzione

	expr();
	match(Tag.EOF);
	
    }

    private void expr() {
	    term();
        exprp();
    }

    private void exprp() { // N.B. in caso io abbia più produzioni si può usare lo switch per manipolare le sue sue produzioni

        switch (look.tag) {
	        
            case '+': // caso con il '+'   
                match('+'); // metdodo che controlla se è matchato 
                term();
                exprp(); // metodo che checka per vedere i + -
                break;

            case '-':  // caso con il '-'
                match('-'); // metodo che controlla se è matchato 
                term();
                exprp(); // metodo che checka per vedere i + -
                break;

            default: // caso con EPSILON
                break;


        }

    }

    private void term() {
        
        fact();
        termp();
    
    }

    private void termp() {
        
        switch (look.tag) {

            case '*': // primo corpo
                match('*');
                fact();
                termp();
                break;
            
            case '/': // Secondo corpo
                match('*');
                fact();
                termp();
                break;
            
            default: // EPSILON
                break;
    
       }
    
    }

    private void fact() {
        
        switch(look.tag) {

            case Tag.NUM: // Legge un numero, lo sbagliavo perchè non mettevo la T CAPS LOCK..
                match(Tag.NUM);
                break;

            case Tag.ID: // Legge identificatore
                match(Tag.ID);
                break;

            case '(':
                match('(');
                expr();
                match(')');
                break;
            
        }

    }
		
    public static void main(String[] args) {
        Lexer lex = new Lexer();
        String path = "...path..."; // il percorso del file da leggere
        try {
            BufferedReader br = new BufferedReader(new FileReader(path));
            Parser parser = new Parser(lex, br);
            parser.start();
            System.out.println("Input OK");
            br.close();
        } catch (IOException e) {e.printStackTrace();}
    }
}