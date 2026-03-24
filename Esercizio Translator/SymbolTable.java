import java.util.*;

public class SymbolTable { // Semplice tabella dei simboli, serve per tenere traccia degli identificatori
// indirizzi: usati come argomenti dei vari comandi tipo iload e istore
     Map <String, Integer> OffsetMap = new HashMap <String,Integer>();

	public void insert( String s, int address ) { // il metodo insert inserisce un nuovo elemento (coppia lessema/indirizzo) nella tabella
            if( !OffsetMap.containsValue(address) ) 
                OffsetMap.put(s,address);
            else 
                throw new IllegalArgumentException("Reference to a memory location already occupied by another variable");
	}

	public int lookupAddress ( String s ) { // visto il lessema il metodo lookupAddress restituisce l'indirizzo dell'elemento preso in tabella che corrisponde al lessema
            if( OffsetMap.containsKey(s) ) 
                return OffsetMap.get(s);
            else
                return -1;
	}
}
