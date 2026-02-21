public class Calculadora {

	
	public static double sumar(double num1,double num2) {
		
		return num1+num2;
	}
	
	public static double resta(double num1,double num2) {
		return num1 -num2;
	}
	
	public static double multi(double num1,double num2) {
		return num1 *num2;
	}
	
	public static double division(double num1,double num2) {
		if(num2 >0) {
			return num1/num2;
		}else {
			return 0;
		}
	}
	
	public static double potencia(double num1) {
		 
		return Math.pow(num1,2);
	}
	
	public static double inversa(double num1) {
		
		
		return 1/num1;
	}
	
	public static double cambioSigno(double numero) {
		return numero *-1;
	}
	
	public static double raiz(double numero) {
		return Math.sqrt(numero);
	}
	
	public static double porcentaje(double numero1,double numero2) {
		return (numero1*numero2)/100;
	}

}


	


