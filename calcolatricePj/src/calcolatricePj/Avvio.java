package calcolatricePj;

public class Avvio {

	public static void main(String[] args) {
		double num1=0;
		double num2=0;
		int scelta=0;
		//Primo accoppiamento: Avvio-GestoreIo;
		GestoreIo view=new GestoreIo();
		//Avvio-calcolatrice
		Calcolatrice calc=new Calcolatrice();
	do {
		view.menu();
		scelta=view.leggiInt("scegli un'operazione");
		if(scelta>=1 && scelta<=5) {
			 num1=view.leggiDecimale("inserisci il primo numero");
			 num2=view.leggiDecimale("inserisci il secondo numero");
			
		}
		switch(scelta) {
		case 1:
			calc.somma(num1, num2);
			view.leggiStringa("premi un tasto per continuare");
			break;
		case 2:
			calc.sottrazione(num1, num2);
			view.leggiStringa("premi un tasto per continuare");
			break;
		case 3:
			calc.prodotto(num1, num2);
			view.leggiStringa("premi un tasto per continuare");
			break;
		case 4:
			calc.divisione(num1, num2);
			view.leggiStringa("premi un tasto per continuare");
			break;
		case 5:
			calc.resto(num1, num2);
			view.leggiStringa("premi un tasto per continuare");
			break;
		case 6:
			view.leggiStringa("premi un tasto per continuare");
			break;
		default:
			System.err.println("scegli un'operazione valida");
			view.leggiStringa("premi un tasto per continuare");
		}
	}while(scelta!=6);
	
		
	}

}
