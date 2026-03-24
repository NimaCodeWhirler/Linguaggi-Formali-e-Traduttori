public class NumberTok extends Token {

	int n = 0; // Mi serve inizializzare un intero con l'idea di usarlo dopo nel programma qua sotto

	/* Ora devo costruire NumberTok, esso riceve un intero TAG e un intero n
	 * dovrebbe essere NumberTok(int tag, int n)
	 */

	 public NumberTok(int tag, int n){
		
		super (tag);
		this.n = n;
	 	}

	public String toString(){
		
		return "<" + tag + " , " + n + ">"; // ho avuto problemi perchè dimenticavo di mettere in r15 il metodo toString...
	}

}
