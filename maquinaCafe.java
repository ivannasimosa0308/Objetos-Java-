void main() {

    System.out.println("Bienvenido a tu maquina de confianza");

    maquinaCafe vertuoPop = new maquinaCafe("nescafe");
    vertuoPop.hacerCafe();
    vertuoPop.echarAgua();
    vertuoPop.getCantidadAguaActual();

}

 class maquinaCafe{
    private String modelo;
    static private int capacidadDeposito = 1000;
    private int capsula; //
    static private int cantidadAguaActual = 0;


  maquinaCafe(String m){ //para generar maquina solo con la marca, intentar constructor con deposito vacio
      this.modelo = m;

  }

  maquinaCafe(){

  }

   public int getCapacidadDeposito(){
      return capacidadDeposito;
   }

   public int getCantidadAguaActual(){
      return cantidadAguaActual;
   }

    void echarAgua() {

        if (cantidadAguaActual == 1000) {
            System.out.println("Deposito lleno a su totalidad, no hace falta recargar");
        } else
            System.out.println("Has rellenado 50ml de agua a tu deposito");
        cantidadAguaActual += 50;
    }

    void ponerCapsula(){
      if (capsula == 1) {
          System.out.println("Ya hay capsula dentro");
      }else {
          System.out.println("Has puesto una capsula");
          capsula += 1;
      }
    }

    void hacerCafe(){
      if (cantidadAguaActual>0 || cantidadAguaActual<1000 && capsula>=1){
          System.out.println("Cafe listo, a disfrutar!!!");
      }else{
          System.out.println("No es posible hacer tu café. Revisa tus depositos de capsula y agua");
      }

     }

    }






