
public class Doctores {
	private long dni;
	private String nombre;
	private String area;
	private int edad;
	private String especialidad;
	
	public Doctores() {
		
	}
	
	public Doctores(long dni, String nombre, String area, int edad, String especialidad) {
		this.dni = dni;
		this.nombre = nombre;
		this.area = area;
		this.edad = edad;
		this.especialidad = especialidad;
	}

	public long getDni() {
		return dni;
	}

	public void setDni(long dni) {
		this.dni = dni;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getArea() {
		return area;
	}

	public void setArea(String area) {
		this.area = area;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public String getEspecialidad() {
		return especialidad;
	}

	public void setEspecialidad(String especialidad) {
		this.especialidad = especialidad;
	}

	@Override
	public String toString() {
		return "Doctores [dni=" + dni + ", nombre=" + nombre + ", area=" + area + ", edad=" + edad + ", especialidad="
				+ especialidad + "]";
	}
	
	
	
	

}
