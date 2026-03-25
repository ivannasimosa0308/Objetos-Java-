void main(){


    ArrayList<Libro> biblioteca = new ArrayList<>(); //creo un arraylist llamado biblioteca donde ingreso los libros

    //Libros creados:

    Libro libro1 = new Libro ("Hamlet", "W.Shakespare",200);
    Libro libro2 = new Libro ("La grieta del silencio", "Javier Castillo",350);
    Libro libro3 = new Libro ("Normal people", "Sally Rooney",180);

    //agregamos los libros a la biblioteca
    biblioteca.add(libro2);
    biblioteca.add(libro1);
    biblioteca.add(libro3);

    //ver ficha de  libro con numero de ISBN
    libro1.FichaLibro();
    libro2.FichaLibro();
    libro3.FichaLibro();


    //mostrar biblioteca con un bucle
    System.out.println("Lista de libros disponibles : ");

    for (Libro libro: biblioteca){
        System.out.println( libro.getTitulo());
    }

    }


    // falta seguir completando
    //hacer for each para recorrer array

//creamos la clase

public class Libro {
    private String genero;
    private String autor;
    private String titulo;
    static int numeradorISBN = 0;
    private int ISBN;
    private static boolean disponible;
    private String resumen;
    private int paginas;


 //se crea el constructor
Libro(String titulo, String autor, int paginas){
    this.titulo = titulo;
    this.autor = autor;
    this.paginas = paginas;
    numeradorISBN++;
    ISBN = numeradorISBN;
}

public String getTitulo(){
    return titulo;
} //utilizamos los get para poder hacer publicos los atributos que necesite mostrad

public  String getGenero(){
    return genero;
}
public void setGenero(String genero){
    this.genero = genero;
}

public String getAutor(){
    return autor;
}

public String getResumen(){
    return resumen;
}
public void setResumen( String resumen){
    this.resumen = resumen;
}

public int getPaginas(){
    return paginas;
}

public  int getISBN(){
    return ISBN;

}

void Prestamo(){ //si esta disponible, se realiza el prestamo, sino da mensaje de no disponible
    if (disponible = true){
        System.out.println("Has tomado " + getTitulo() + "tienes 30 días de uso");

        disponible = false; //lo cambio a falso porque esta prestado
    }else{
        System.out.println(getTitulo() + " no esta disponible en estos momentos");
    }
}

void Devolver(Libro libroPrestado){ //Mensaje de recibo devolución
    System.out.println(getTitulo() + " devuelto  con exito, gracias por confiar en nosotros!");
    libroPrestado.disponible = true;
}

void FichaLibro(){ //con los get enseño todos los datos (los relevantes para el usuario)
    System.out.println("Titulo: " + getTitulo() + "\n" +
            "Genero: "  +   getGenero() + "\n" +
            "Autor: "   +   getAutor() + "\n" +
            "Paginas: " + getPaginas() + "\n" +
            "Resumen: " + getResumen() + "\n" +
            "ISBN: " +    getISBN());
}



}
