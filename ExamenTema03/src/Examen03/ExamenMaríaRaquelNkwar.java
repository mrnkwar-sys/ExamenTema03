package Examen03;

import java.util.Scanner;

public class ExamenMaríaRaquelNkwar {

	public static void main(String[] args) {
		//Creamos el Scanner
		Scanner sc =  new Scanner(System.in);
		
		//La opción elegida por el usuario
		int option;
		
		//La fila en la que va a sentarse
		int fila;
		
		//La columna en la que se encuentra su asiento
		int columna;
		
		//El número de personas de su grupo, si es que son un grupo
		int numeroGrupo;
		
		//La sala en la que se verán los asientos a reservar
		char sala[][] = new char[6][10];
		
		//La sala comenzará estando inicialmente libre
		for (int i = 0; i < sala.length; i++) {
			for (int j = 0; j < sala[i].length; j++) {
				sala[i][j] = 'L';
			}
		}
		
		do {
			System.out.println();
			System.out.println("TEATRO");
			System.out.println("1. Mostrar sala");
			System.out.println("2. Reservar asiento suelto");
			System.out.println("3. Reservar grupo en una fila");
			System.out.println("4. Confirmar reservas (R -> O)");
			System.out.println("5. Cancelar Reservas (R -> L)");
			System.out.println("6. Estadísticas");
			System.out.println("7. Salir");
			
			System.out.println("Introduzca la fila en la que le gustaría sentarse: ");
			fila = sc.nextInt();
			
			System.out.println("Introduzca la columna en la que le gustaría sentarse: ");
			columna = sc.nextInt();
			
			System.out.println("Introduzca el número de personas que son en su grupo, o 1 si solo es usted: ");
			numeroGrupo = sc.nextInt();
			
			System.out.println("Elija una opción del menú: ");
			option = sc.nextInt();
			
			switch(option){
			case 1 -> pintarSala(sala);
			case 2 -> reservarAsiento(sala, fila, columna);
			case 3 -> reservarGrupoEnFila(sala, fila, numeroGrupo);
			case 4 -> confirmarReservas(sala);
			case 5 -> cancelarReservas(sala);
			case 6 -> mostrarEstadisticas(sala);
			case 7 -> System.out.println("Gracias por reservar con nosotros");
			}
			
			if (reservarAsiento(sala, fila, columna) == true) {
				System.out.println("Se ha podido reservar el asiento con éxito");
			} else {
				System.out.println("No se ha podido reservar el asiento");
			}
		} while (option != 7);
		
		//Close Scanner
		sc.close();

	}
	
	//Esta función muestra la situación de los asientos actual
	public static void pintarSala(char sala[][]){
		for (int i = 0; i < sala.length; i++) {
			for (int j = 0; j < sala[i].length; j++) {
				System.out.print(sala[i][j]);
			}
			System.out.println();
		} 
	}
	
	//Esta función muestra sin el asiento elegido por el usuario es válido
	public static boolean esPosicionValida(char sala[][], int fila, int columna) {
		//El booleano que iondicará si la fila y la columna introducidas son válidas
		boolean indicesValidos;
		
		//Si la fila o la columna no son válidas para la tabla sala, el valor del booleano será falso
		if ((fila > sala.length || fila < 0) || (columna > sala[0].length || columna < 0)) {
			indicesValidos = false;
		} else {
			indicesValidos = true;
		}
		
		return indicesValidos;
	}
	
	//Esta función muestra el número de estados que se buscan (L, O o R)
	public static int contarEstado(char sala[][], char estado) {
	//Los asientos libres
	int cantidadAsiento = 0;

		for (int i = 0; i < sala.length; i++) {
			for (int j = 0; j < sala[i].length; j++) {
				if (sala[i][j] == estado) {
					cantidadAsiento++;
				} 
			}
		}
		
		return cantidadAsiento;
	}
	
	//Esta función muestra si el asiento ha podido ser reservado o no
	public static boolean reservarAsiento(char sala[][], int fila, int columna) {
		//El booleano que indicará si se ha podido reservar el asiento o no
		boolean reservarAsiento = false;
		
		//Si la posición no es válida, el booleano será false
		if (esPosicionValida(sala, fila, columna) == false) {
			reservarAsiento = false;
		} else {
			if (sala[fila][columna] == 'L') {
				sala[fila][columna] = 'R';
				reservarAsiento  = true;
			}
		}
		
		return reservarAsiento;
	}
	
	//Esta función muestra si se ha podido reservar un número de asientos para un grupo de clientes
	public static int[] reservarGrupoEnFila(char sala[][], int fila, int numeroPersonas) {
		//La tabla que contendrá las columnas en las que estarán los asientos reservados
		int columnasReservadas[] = new int[2];
		
		//La primera columna reservada
		int primeraColumna;
		
		//La última columna reservada
		int ultimaColumna;
		
		//La cantidad de asientos libres seguidos
		int asientosLibres = 0;
		
		//Recorremos la fila especificada para encontrar numeroPersonas asientos libres seguidos
		for (int i = 0; i < sala[fila].length; i++) {
			if (sala[fila][i] == 'L') {
				sala[fila][i] = 'R';
				asientosLibres++;
				primeraColumna = i;
				
				if (i > primeraColumna && i < sala[fila].length) {
					ultimaColumna = i;
				}
			}
			
			if (i > 0 && sala[fila][i] != sala[fila][i - 1]) {
				asientosLibres = 0;
				primeraColumna = (Integer) null;
			}
		}
		
		//Si el número de asientos libres es menor que el numeroPersonas, no habrá asientos libres ni columnas reservadas
		if (numeroPersonas > asientosLibres) {
			asientosLibres = 0;
		}
		
		return columnasReservadas;
		
	}
	
	//Esta función cambias los reservados por ocupados
	public static void confirmarReservas(char sala[][]) {
		for (int i = 0; i < sala.length; i++) {
			for (int j = 0; j < sala[i].length; j++) {
				if (sala[i][j] == 'R') {
					sala[i][j] = 'O';
				}
			} 
		}
	}
	
	//Esta función cambia los reservados por libres
	public static void cancelarReservas(char sala[][]) {
		for (int i = 0; i < sala.length; i++) {
			for (int j = 0; j < sala[i].length; j++) {
				if (sala[i][j] == 'R') {
					sala[i][j] = 'L';
				}
			} 
		}
	}
	
	//Esta función muestra la estadísticas del programa
	public static void mostrarEstadisticas(char sala[][]) {
		//El número total de butacas libres en el teatro
		int asientosTotales = contarEstado(sala, 'R') + contarEstado(sala, '0') + contarEstado(sala, 'L');
		
		//El porcentaje de ocupación real
		double porcentajeOcupacionReal;
		
		//La fila que contiene el mayor número de ocupación
		int filaMasOcupada = 0;
		
		//El número de asientos ocupados en una fila
		int asientosOcupados = 0;
		
		//El mayor número de asientos ocupados
		int mayorNumeroOcupado = 0;
		
		//La mayor cantidad de asientos opcupados en todas las filas
		
		for (int i = 0; i < sala.length; i++){
			for (int j = 0; j < sala[i].length; j++) {
				if (sala[i][j] == 'O') {
					asientosOcupados++;
				}
				
				if (i == sala[i].length - 1 && mayorNumeroOcupado < asientosOcupados) {
					filaMasOcupada = i;
				}
			}
		}
		
		//Calculamos el porcentaje de ocupación real
		porcentajeOcupacionReal = (contarEstado(sala, '0')/asientosTotales)*100;
		
		System.out.println("Hay " + contarEstado(sala, 'R') + " asientos reservados, " + contarEstado(sala, 'O') + " asientos ocupados y " + contarEstado(sala, 'L') + " asientos libres");
		System.out.println("El porcentaje real de ocupación es del " + porcentajeOcupacionReal + "%");
		System.out.println("La fila más ocupada es la fila " + filaMasOcupada);
	}
}
