import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("Arrancando el concesionario...");

        Concesionario miConcesionario = new Concesionario();

        Coche miCoche = new Coche("1234-BBB", "Seat", 15000.0, 5);
        Moto miMoto = new Moto("5678-CC", "Yamaha", 8000.0, false);

        miConcesionario.añadirVehiculo(miCoche);
        miConcesionario.añadirVehiculo(miMoto);

        miConcesionario.listarVehiculos();

        System.out.println("\n🔎 Buscando vehículo con matrícula 1234-bbb...");
        Vehiculo encontrado = miConcesionario.buscarPorMatricula("1234-bbb");

        if (encontrado!=null) {
            System.out.println("🎯 ¡Encontrado! Es un " + encontrado.getMarca() + " que cuesta " + encontrado.getPrecio() + "€");
        } else {
            System.out.println("❌ Vehículo no encontrado.");
        }
    }
}

class Vehiculo {
    private String matricula;
    private String marca;
    private double precio;

    public Vehiculo(String matricula, String marca, double precio) {
        this.matricula = matricula;
        this.marca = marca;
        this.precio = precio;
    }

    public String getMatricula() {return matricula;}
    public String getMarca() {return marca;}
    public double getPrecio() {return precio;}
}

class Coche extends Vehiculo {
    private int numPuertas;

    public Coche(String matricula, String marca, double precio, int numPuertas) {
        super(matricula, marca, precio);
        this.numPuertas = numPuertas;
    }

    public int getNumPuertas() {return numPuertas;}
}

class Moto extends Vehiculo {
    private boolean tieneSidecar;

    public Moto(String matricula, String marca, double precio, boolean tieneSidecar) {
        super(matricula, marca, precio);
        this.tieneSidecar = tieneSidecar;
    }

    public boolean isTieneSidecar() {return tieneSidecar;}
}

class Concesionario {
    private ArrayList<Vehiculo> listaVehiculos;

    public Concesionario() {
        this.listaVehiculos = new ArrayList<>();
    }

    public void añadirVehiculo(Vehiculo v) {
        listaVehiculos.add(v);
        System.out.println("✔ Vehiculo (" + v.getMarca() + ") guardado en el sistema.");
    }

    public void listarVehiculos() {
        System.out.println("\n--- COCHES Y MOTOS EN STOCK---");
        for (Vehiculo v : listaVehiculos) {
            System.out.println("-Matrícula: " + v.getMatricula() + "| Marca: " + v.getMarca() + "| Precio: " + v.getPrecio() + "€");
        }
    }

    public Vehiculo buscarPorMatricula(String matriculaBuscar) {
        for (Vehiculo v : listaVehiculos) {
            if (v.getMatricula().equalsIgnoreCase(matriculaBuscar)) {
                return v;
            }
        }
        return null;
    }
}