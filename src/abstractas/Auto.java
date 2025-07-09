package abstractas;

public class Auto extends Vehiculo {//estoy usando herencia 

	@Override
	public void encender() {
		System.out.println("El vehículo está encendido");
	}

	public static void main(String[] args) {
		Auto miAuto=new Auto();
		Camion camion=new Camion();
		miAuto.encender();
		camion.encender();
		
	}
}
