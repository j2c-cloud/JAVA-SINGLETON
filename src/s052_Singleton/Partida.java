package s052_Singleton;

public class Partida {

	private static Partida instancia; //atributo con la propia clase
	
	private String nombre; //atributos
	private int nivel;
	
	public Partida() {
		
		this.nivel=0;
	}; //constructor
	
	public static Partida getInstancia() 
	{
		if(instancia==null)
			instancia=new Partida();
		return instancia;
	}
	
	public String getNombre()
	{
		return nombre;
	}	
	
	public void setNombre(String nom)
	{
		this.nombre=nom;
	}
	
	public int getNivel() 
	{
		return nivel;
	}
	
	public void setNivel(int level)
	{
		this.nivel=level;
	}
	
	public void AumentarNivel(String nombre) {
		
		this.nivel++;
		System.out.println("El usuario "+nombre+" ha aumentado un nivel");
	}
	
	public void MostrarInfo() {
		System.out.println("Información de la partida: \nNombre del jugador: "+nombre+"\nNivel: "+nivel+"\n============================");
	}
	
}
