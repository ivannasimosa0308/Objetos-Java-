import com.sun.security.jgss.GSSUtil;

void main (){
Mago harryPotter = new Mago("Harry Potter");
Mago siriusBlack= new Mago("Sirius Black");
Mago voldemort = new Mago("Voldemort");

//Probando ataques

harryPotter.LanzarHechizo(siriusBlack);
System.out.println("La vida de " + siriusBlack.getNombre() + "ahora es " + siriusBlack.getVida()); //pìerde vida atacado y atacante


voldemort.LanzarHechizo(harryPotter);
    System.out.println("La vida de " + harryPotter.getNombre() + "ahora es " + harryPotter.getVida()); //con este ataque ya harry pierde 10 en vida mas

//meditar

harryPotter.Meditar();

//ver estado actual del Mago

harryPotter.EstadoMago();

}

class Mago {

    private String nombre;
    private static int vida = 100;
    private static int energia = 50;

    Mago(String nom) {
        this.nombre = nom;

    }

    public String getNombre() { //hacer publico y que puedan ver el nombre del mago o cuando quiero mostrar a quien han atacado
        return nombre;

    }

    public int getVida() { //para luego mostrar la vida al usuario
        return vida;

    }

    public void setVida(int vida){
        this.vida = vida;
    }

    public int getEnergia(){
        return energia;
    }

    public void setEnergia(int energia){
        this.energia = energia;
    }


    void LanzarHechizo(Mago magoAtacado) { //en parametros coloco el mago a quien quiero atacar
        if (Mago.energia <= 10) {
            System.out.println(getNombre() + "está agotado y no puede realizar el ataque\n" +
                    "Te recomiendo recargar energia para futuros ataques");


        } else {

            System.out.println(getNombre() + "lanza hechizo a " + magoAtacado.getNombre() + "\n" +
                    "y le quita 10 puntos de vida");

            magoAtacado.vida -= 10;
            Mago.energia -= 10;

        }
    }

    void Meditar() {
        if (energia == 50) { //si tiene energia 50 de energia, no dejamos que medite
            System.out.println("No puedes recargar, tienes la energia llena"); //no puede recargar porque ya tiene 50

        } else if (energia < 50) { //menor de 50 si puede meditar,  pero abajo se ajusta a que sea siempre 50.

            System.out.println("Es importante el meditar, has recargado 20 de energia");

            energia += 20;

        }
        if (energia > 50) { //corregimos si se pasa de 50 y lo dejamos asi en caso de que el Mago tenga 30 0 40 de energia
            energia = 50;

        }

    }

    void EstaVivo() {
        if (vida > 0) {
            System.out.println(getNombre() + "esta vivo!!"); // si la vida es mayor de cero, esta vivo
        }

    }

    void EstadoMago(){ //obtenemos con los get y mostramos al usuario los datos del mago
        System.out.println("Estado actual de : "+ getNombre() + "\n" +
                "Vida actual : " + getVida() + "\n" +
                "Energia actual: " + getEnergia());
    }
}
