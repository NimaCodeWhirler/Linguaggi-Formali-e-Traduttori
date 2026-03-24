import java.io.*; 
/* L'idea del Valutatore è quella di dare un senso all'input che noi diamo, per esempio qua darà una valutazione
 ad un espresione aritmetica
* */
public class Valutatore {
    private Lexer lex;
    private BufferedReader pbr;
    private Token look;

    public Valutatore(Lexer l, BufferedReader br) { 
	lex = l; 
	pbr = br;
	move(); 
    }
   
    void move() { 
        look = lex.lexical_scan(pbr);
        System.out.println("token = " + look);
    }

    void error(String s) { // trova gli errori
        throw new Error("near line " + lex.line + ": " + s);
    }

    void match(int t) { // metodo match che abbiamo abusato nell'esercizio 3.2
        if (look.tag == t) {
            if (look.tag != Tag.EOF) move();
        } else error("syntax error");
    }

    public void start() { 
	    int expr_val;
        expr_val = expr();
        match(Tag.EOF);

        System.out.println(expr_val); // stampa a schermo il valore

    }

    private int expr() { 
	    int term_val, exprp_val;
        term_val = term();
        exprp_val = exprp(term_val);
        
        return exprp_val;

    }

    private int exprp(int exprp_i) {
	    int term_val, exprp_val;
	    
        switch (look.tag) {
	    
            case '+':
                match('+');
                term_val = term();
                exprp_val = exprp(exprp_i + term_val);
                break;

            case '-':
                match('-');
                term_val = term();
                exprp_val = exprp(exprp_i - term_val);
                break;

            default:
                exprp_val= exprp_i;
    
	    }

        return exprp_val;

    }

    private int term() { 
        int fact_val, termp_val;
        
        fact_val = fact();
        termp_val = termp(fact_val);
        return termp_val;
    
    }
    
    private int termp(int termp_i) { 

	    int fact_val, termp_val;
            switch(look.tag){
                case '*':
                    match('*');
                    fact_val = fact();
                    termp_val = termp(termp_i * fact_val);
                    break;

                case '/':
                    match('/');
                    fact_val = fact();
                    termp_val = termp(termp_i / fact_val);
                    break;
                
                default:
                    termp_val = termp_i;

        }
        
        return termp_val;
    
    }
    
    private int fact() { 
        int fact_val = 0; 
        
        switch(look.tag) {
            case '(':
                match('(');
                fact_val = expr();
                match(')');
                break;

            case Tag.NUM: // ATTENZIONE, qua il terminale NUM ha l'attributo '.value' quindi in caso che il numberTok sia implementato male boom
                fact_val = ((NumberTok) look).n;
                match(Tag.NUM);
                break;

            default:
                error("ERROR FACT()");

        }

        return fact_val;

    }

    public static void main(String[] args) {
        Lexer lex = new Lexer();
        String path = "...path..."; // il percorso del file da leggere
        try {
            BufferedReader br = new BufferedReader(new FileReader(path));
            Valutatore valutatore = new Valutatore(lex, br);
            valutatore.start();
            br.close();
        } catch (IOException e) {e.printStackTrace();}
    }
}
