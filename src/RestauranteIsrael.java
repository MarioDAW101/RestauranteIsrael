public class RestauranteIsrael {
	/*
	 * Representa el horario de apertura del restaurante
	 */
	public String horario;
	private int patatas;
	private int calamares;
	private static RestauranteIsrael miRestaurante;

	/**
	 * Constructor para la clase RestauranteIsrael
	 * @param a Representa el stock de patatas inicial
	 * @param b Representa el stock de calamares inicial
	 */
	public RestauranteIsrael(int a, int b) {
		this.setPatatas(a);
		this.setCalamares(b);
	}
	
	/**
	 * Método por el que se calcula el número de raciones en función del stock existente de patatas
	 * @return Devuelve el número de raciones de patatas
	 */

	int cantP() {
		int a = this.getPatatas() * 3;
		return a;
	}
	
	/**
	 * Método por el que se calcula el número de raciones en función del stock existente de calamares
	 * @return Devuelve el número de raciones de calamares
	 */

	int cantC() {
		int ch = this.getCalamares() * 6;
		return ch;
	}
	/**
	 * Método por el que se añade al stock de calamares una cantidad de calamares
	 * @param c Representa la cantidad de calamares que se añaden al stock
	 */
	public void addCalamares(int c) {
		this.setCalamares(this.getCalamares() + c);
	}
	/**
	 * Método por el que se añade al stock de patatas una cantidad de patatas
	 * @param d Representa la cantidad de patatas que se añaden al stock
	 */
	public void addPatatas(int d) {
		this.setPatatas(this.getPatatas() + d);
	}
	/**
	 *  @hidden
	 */
	public static void main(String[] args) {
		miRestaurante = new RestauranteIsrael(50, 60);
		System.out.println("Cantidad de calamares: " + miRestaurante.getCalamares());
		System.out.println("Cantidad de patatas: " + miRestaurante.getPatatas());
		calculaComensales(miRestaurante);
		miRestaurante.addCalamares(1);
		miRestaurante.addPatatas(80);
		System.out.println("\nPedido Recibido!! Stock actual: ");
		System.out.println(miRestaurante.getPatatas() + " patatas.\n" + miRestaurante.getCalamares() + " calamares");
		calculaComensales(miRestaurante);
	}
	/**
	 * Método que calcula la cantidad de comensales en función de
	 * las raciones disponibles existentes mostrandolo por pantalla
	 * 
	 * @param r1 Representa el restaurante del que se desea conocer el nº de comensales
	 * que puede atender
	 */
	public static void calculaComensales(RestauranteIsrael r1) {
		if (r1.cantP() <= r1.cantC()) {
			System.out.println(
					"\nIsrael puede dar de comer a " + r1.cantP() + " personas con raciones de patatas máximo");
		} else {
			System.out.println(
					"\nIsrael puede dar de comer a " + r1.cantC() + " personas con raciones de calamares máximo");
		}
	}
	/**
	 * Método que devuelve el número de calamares
	 * @return
	 */
	public int getCalamares() {
		return calamares;
	}
	/**
	 * Método que cambia el valor de los calamares
	 * @param calamares Nuevo número de calamares
	 */
	public void setCalamares(int calamares) {
		this.calamares = calamares;
	}
	/**
	 * Método que devuelve el númeo de patatas
	 * @return
	 */
	public int getPatatas() {
		return patatas;
	}
	/**
	 * Método que cambia el valor de las patatas
	 * @param patatas Nuevo número de patatas
	 */
	public void setPatatas(int patatas) {
		this.patatas = patatas;
	}
}
