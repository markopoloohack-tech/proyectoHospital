
public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Doctores doctor1 = new Doctores();
		doctor1.setDni(000001);
		doctor1.setNombre("Juan Antonio Olvera");
		doctor1.setEdad(44);
		doctor1.setEspecialidad("Cardiología");
		doctor1.setArea("Cirugía");
				
		System.out.println(doctor1.toString());

		
		Doctores doctor2 = new Doctores(0002, "Pedro Herrera", "Pediatría", 33, "Cirugía Cardiovascular");
		System.out.println(doctor2.toString());
				
	}

}
