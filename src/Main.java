public class Main {
    public static void main(String[] args) {
        System.out.println("Arrancando el concesionario...");

        Vehiculo primerAuto = new Vehiculo("1234-BBB", "Seat", 15000.00);

        System.out.println("Matrícula del coche creado:" + primerAuto.getMatricula());
        System.out.println("Marca del coche creado:" + primerAuto.getMarca());
        System.out.println("Precio:" + primerAuto.getPrecio() + "€");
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