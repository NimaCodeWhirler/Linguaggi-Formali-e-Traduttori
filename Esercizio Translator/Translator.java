import java.io.*;

public class Translator {
    private Lexer lex;
    private BufferedReader pbr;
    private Token look;
    
    SymbolTable st = new SymbolTable();
    CodeGenerator code = new CodeGenerator();
    int count=0;

    public Translator(Lexer l, BufferedReader br) {
        lex = l;
        pbr = br;
        move();
    }

    void move() { 
        look = lex.lexical_scan(pbr);
        System.out.println("token = " + look);
    }

    void error(String s) { 
        throw new Error("near line " + lex.line + ": " + s);
    }

    void match(int t) {
        if (look.tag == t) {
            if (look.tag != Tag.EOF) move();
        } else error("syntax error");
    }

    public void prog() {        
        
        statlist();
        match(Tag.EOF);
            try {
                code.toJasmin(); // Restituisce l'istruzione al linguaggio adeguato all'assembler Jasmin
            } catch (java.io.IOException e) {
            System.out.println("IO error\n");
        
        }
    
    }

    private void statlist() {

        stat();
        statlistp();

    }

    private void statlistp() {

        switch (look.tag) {
            case ';':
                match(';');
                stat();
                statlistp();
                break;

            case Tag.EOF:
                break;

            default: // EPSILON
                break;

        }
    }

    public void stat() {

        switch (look.tag) {
        
            case Tag.ASSIGN: // assegnamento del valore di un'espressione ad uno o più identificatori
                match(Tag.ASSIGN);
                expr();
                match(Tag.TO);
                idlist(Tag.ASSIGN);
                code.emit(OpCode.pop);  // secondo ASSIGN
                break;                  // siccone cima duplicata pop in pila
        
            case Tag.PRINT: // stampare sul terminale i valori di un elenco di espressioni
                match(Tag.PRINT);
                match('[');
                exprlist(OpCode.invokestatic); // Quando invoco invokeStatic 1 è per print e 0 per read
                match(']');
                break;

    
            case Tag.READ: // legge uno o più input da tastiera
                match(Tag.READ);
                match('[');
                idlist(Tag.READ);
                match(']');
                break;

            case Tag.WHILE: { // Ciclo: se la condizione BOOLEANA <bexpr> è vera, eseguire un comando e ripetere
                match(Tag.WHILE);
                match('(');
                // crea le label
                int wtrue = code.newLabel();
                int wfalse = code.newLabel();
                int wstart = code.newLabel();
                code.emitLabel(wstart); // label viene emessa nel codice Output.j , guardare il PDF SLIDE per spiegazioni
                bexpr(wtrue, wfalse);
                match(')');
                code.emitLabel(wtrue);
                stat();
                code.emit(OpCode.GOto, wstart);
                code.emitLabel(wfalse); // label uscita dal ciclo
                break;
            
                }
            
            case '{': // composizione sequenziale, raggruppa un elenco di comandi
                match('{');
                statlist();
                match('}');
                break;

            case Tag.COND: // una sorta di if, che in caso negativo svolge l'else
                match(Tag.COND);
                match('[');
                optlist();
                match(']');
                if (look.tag == Tag.END) {
                    match(Tag.END);
                }
                else if (look.tag == Tag.ELSE) {
                    match(Tag.ELSE);
                    stat();
                    match(Tag.END);
                }

                
                
                break;

        
        }

    
    }

    private void idlist(int i) {
        
        if (look.tag == Tag.ID) { // controllo esistenza variabile nella classe SymbolTable
        
            int id_addr = st.lookupAddress(((Word)look).lexeme); // metodo che restituisce l'indirizzo di un elemento  della tabella del lessema
                
                if (id_addr==-1) {
                    id_addr = count;
                    st.insert(((Word)look).lexeme,count++);
                }
                match(Tag.ID);
	
                if (Tag.READ == i) {
                    code.emit(OpCode.invokestatic, 0);
                    code.emit(OpCode.istore, id_addr); //
                }
        
                if (Tag.ASSIGN == i) {    //assegna più volte
                    code.emit(OpCode.dup);// caso dove deve assegnare più valori
                                          // nel caso di assegnazione singola viene fatto il pop dallo stack del duplicato
                    code.emit(OpCode.istore, id_addr);
                }
                
                idlistp(i);
            
    	}

    }

    private void idlistp(int i) {

        switch (look.tag) {
            
            case ',':
                match(',');
                idlist(i);
                break;
            
            default:
                break;
     
       }

    }

    private void optlist(){

        if(look.tag == Tag.OPTION)
        optitem();
        optlistp();

    }

    private void optlistp(){

        if(look.tag == Tag.OPTION){
            optitem();
            optlistp();
        }

        else{
            switch(look.tag){
                default: // EPSILON
                break;
            }
        }
        


    }

    private void optitem(){ // Ho aggiustato il metodo inserendo le label come richiesto da bexpr (boolean expression)

        match(Tag.OPTION);
        match('(');
        int wtrue = code.newLabel();
        int wfalse = code.newLabel();
        bexpr(wtrue, wfalse);
        match(')');
        match(Tag.DO);
        code.emitLabel(wtrue);
        stat();
        code.emitLabel(wfalse);
    }

    private void expr() { // ho inserito le letture dall'OpCode tipo iadd isub ed ecc
        switch (look.tag) {
            
            case '+':
                match('+');
                match('(');
                exprlist(OpCode.iadd);
                match(')');
                break;

            case '-':
                match('-');
                expr();
                expr();
                code.emit(OpCode.isub);
                break;
                
            case '/':
                match('/');
                expr();
                expr();
                code.emit(OpCode.idiv);
                break;

            case '*':
                match('*');
                match('(');
                exprlist(OpCode.imul);
                match(')');
                break;

            case Tag.NUM:
                code.emit(OpCode.ldc, ((NumberTok) look).n);
                match(Tag.NUM);
                break;

            case Tag.ID:
                if(st.lookupAddress(((Word) look).lexeme)==-1)
                {
                    error("Identificatore senza valore");
                }
                
                code.emit(OpCode.iload, st.lookupAddress(((Word) look).lexeme));
                match(Tag.ID);
                break;

        }

    }

    private void exprlist(OpCode opcode) {  // l'idea è che stampi i risultati dell'espressione tipo print[+(3,2),4] = 5, 4
        switch (look.tag) {
            case '+':
                expr();
                if (opcode == OpCode.invokestatic) {    //se opcode == print-read
                    code.emit(OpCode.invokestatic, 1);
                }
                exprlistp(opcode);
                break;

            case '-':
                expr();
                if (opcode == OpCode.invokestatic) {
                    code.emit(OpCode.invokestatic, 1);
                }
                exprlistp(opcode);
                break;

            case '*':
                expr();
                if (opcode == OpCode.invokestatic) {
                    code.emit(OpCode.invokestatic, 1);
                }
                exprlistp(opcode);
                break;

            case '/':
                expr();
                if (opcode == OpCode.invokestatic) {
                    code.emit(OpCode.invokestatic, 1);
                }
                exprlistp(opcode);
                break;

            case Tag.NUM:
                expr();
                if (opcode == OpCode.invokestatic) {
                    code.emit(OpCode.invokestatic, 1);
                }
                exprlistp(opcode);
                break;

            case Tag.ID:
                expr();
                if (opcode == OpCode.invokestatic) {
                    code.emit(OpCode.invokestatic, 1);
                }
                exprlistp(opcode);
                break;
                
            default:
                error("exprlist error");
                break;
        }
    }

    public void exprlistp(OpCode opcode) {
        switch (look.tag) {
            case ',':
                match(',');
                expr();
                if (opcode == OpCode.invokestatic) {
                    code.emit(OpCode.invokestatic, 1);
                } else {
                    code.emit(opcode);
                }
                exprlistp(opcode);
                break;

            default:
                break;

        }

    }

    private void bexpr(int bexprtrue, int bexprnext) {  // boolean expression
        
        switch (look.tag) {
        
            case Tag.RELOP: {
                
                String rel = ((Word) look).lexeme; 
                match(Tag.RELOP);
                expr();
                expr();
                switch (rel) {  // switch sugli operatori relazionali
        
                    case ">":
                        code.emit(OpCode.if_icmpgt, bexprtrue); // per ogni rel viene emesso opcode
                        break;
        
                    case "<":
                        code.emit(OpCode.if_icmplt, bexprtrue); // sempre usato il comando code
                        break;
        
                    case "==":
                        code.emit(OpCode.if_icmpeq, bexprtrue);
                        break;
        
                    case ">=":
                        code.emit(OpCode.if_icmpge, bexprtrue);
                        break;
        
                    case "<=":
                        code.emit(OpCode.if_icmple, bexprtrue);
                        break;
        
                    case "<>":
                        code.emit(OpCode.if_icmpne, bexprtrue);
                        break;

                }

            }
                
                code.emit(OpCode.GOto, bexprnext); // GOto permette il salto in label in label

                break;    

        }

    }



public static void main(String[] args) {
    Lexer lex = new Lexer();
    String path = "euclid.lft"; // mettere PATH FILE
    try {

        BufferedReader br = new BufferedReader(new FileReader(path));
        Translator translator = new Translator(lex, br);
        translator.prog();
        System.out.println("Input OK");
        br.close();

    }   catch (IOException e) {
        e.printStackTrace();
        }

    }

}

// MANCANO I DUE CONDITIONAL CHE DEVO TESTARE
// MANCANO DA TESTARE 'optlist()' 'optilistp()' e 'optitem()'
// GLI ALTRI DOVREBBERO ESSERE CORRETTI