public class Estudiante {
 
    private int codigo;
	private String nombre;
	private int edad;
	private String carrera;
	private double promedio;
	private char categoria;
	private boolean activo;
	
	
	public Estudiante( 
	   int codigo,
	   String nombre,
	   int edad, 
	   String carrera,
	   double promedio,
	   char categoria,
	   boolean activo
	)
	
	{
	   this.codigo = codigo;
	   this.nombre = nombre;
	   this.edad = edad;
	   this.carrera = carrera;
	   this.promedio = promedio;
	   this.categoria = categoria;
	   this.activo = activo;
	}
	
	@Override
	public String toString() {
    	return String.format(
        	"========================================%n" +
    		"          FICHA DEL ESTUDIANTE%n" +
        	"========================================%n" +
        	"Código         : %08d%n" +
        	"Nombre         : %s%n" +
        	"Edad           : %d años%n" +
        	"Carrera        : %s%n" +
        	"Promedio       : %.2f%%%n" +
        	"Categoría      : %c%n" +
        	"Activo         : %b%n" +
        	"========================================",

        	codigo, nombre, edad, carrera,
       	 	promedio, categoria, activo
    	);
	}
}

class Main {
   
   public static void main(String[] args){
	Estudiante e = new Estudiante(125,
		   "Carlos Martinez",21,"Ingenieria en Sistemas"
		   ,92.7589,'A', true
		);
		System.out.println(e);
   }   
}
