public class mascota {
    private String nombre;
    private String especie;
    private int edad;
    private double peso;
    private boolean saludable;

    public mascota() {
    }

    public mascota(String nombre, String especie, int edad, double peso, boolean saludable) {
        this.nombre = nombre;
        this.especie = especie;
        this.edad = edad;
        this.peso = peso;
        this.saludable = saludable;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        if (edad >= 0) {
            this.edad = edad;
        }else {
            System.out.println("LA EDAD NO PUEDE SER MENOR A 0");
        }
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        if (peso >= 0) {
            this.peso = peso;
        }else {
            System.out.println("EL PESO NO PUEDE SER MENOR AL PESO MINIMO");
        }
    }

    public boolean isSaludable() {
        return saludable;
    }

    public void setSaludable(boolean saludable) {
        this.saludable = saludable;
    }

    public void cumplirAnios() {
        this.edad++;
    }

    public void engordar() {
        this.peso += 0.5;
    }

    public void adelgazar() {
        if (this.peso > 0.5) {
            this.peso = 0.5;
        }else {
            System.out.println("LA MASCOTA YA ESTA EN SU PESO MINIMO");
        }
    }

    public void enfermar() {
        this.saludable = false;
    }

    public void recuperarSalud () {
        this.saludable = true;
    }


    public void mostrarFicha () {
        System.out.println("FICHA DE LA MASCOTA: ");
        System.out.println("NOMBRE " + getNombre());
        System.out.println("ESPECIE " + getEspecie());
        System.out.println("EDAD " + getEdad() + "ANIOS");
        System.out.println("PESO " + getPeso() + "kg");

        if (isSaludable()) {
            System.out.println("SALUDABLE: SI ");
        } else {
            System.out.println("SALUDABLE: NO ");
        }


    }
}
