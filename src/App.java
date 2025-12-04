import arraylist.MyArrayList;
import pila.Pila;

public class App {
    private static final int MAX_DISCOS = 3;
    private static int[] torre1 = Pila.crear();
    private static int[] torre2 = Pila.crear();
    private static int[] torre3 = Pila.crear();

    private static void visualizaTorre(int[] torre){
        int[] aux = MyArrayList.copiarArray(torre);
        
        int discos = Pila.elementos(aux);        
        for(int i=0;i<MAX_DISCOS;i++){
            
            if(MAX_DISCOS - i > discos){
                int espacios = (MAX_DISCOS - 1);    
                System.out.printf("%"+espacios+"s", " ");
                System.out.println("|");
            }
            else{
                int[] elemento = new int[1];
                aux = Pila.desapilar(aux, elemento);
                int espacios = ((MAX_DISCOS*2 - 1) - (2*elemento[0]-1))/2;
                if(espacios >0)
                    System.out.printf("%"+espacios+"s", " ");
                for(int j=1; j<=(2*elemento[0]-1);j++){
                    System.out.print("*");
                }
                System.out.println();            

            }
            
        }
    }


    public static void menu() {
        System.out.println("1. Mover disco");
        System.out.println("2. Salir");

    }

    public static void main(String[] args) throws Exception {
        for(int i = MAX_DISCOS; i>0; i--){
            torre1 = Pila.apilar(torre1, i);        
        }

        
        
        int opcion = -1;
        do {
            visualizaTorre(torre1);
            System.out.println("-------------------------------");
            visualizaTorre(torre2);
            System.out.println("-------------------------------");
            visualizaTorre(torre3);
            System.out.println("-------------------------------");
            menu();
            opcion = Integer.parseInt(System.console().readLine());
            if (opcion == 1) {
                System.out.println("Desde torre (1, 2, 3): ");
                int desde = Integer.parseInt(System.console().readLine());
                System.out.println("Hacia torre (1, 2, 3): ");
                int hasta = Integer.parseInt(System.console().readLine());
                int[] pilaOrigen = switch(desde){
                    case 1->torre1;
                    case 2->torre2;
                    case 3->torre3;
                    default->null;
                };
                int[] pilaDestino = switch(hasta){
                    case 1->torre1;
                    case 2->torre2;
                    case 3->torre3;
                    default->null;
                };
                if(pilaOrigen!= pilaDestino){
                    int discoOrigen = Pila.observa(pilaOrigen);
                    int discoDestino = Pila.observa(pilaDestino);
                    if(discoOrigen != -1 && (discoDestino == -1 || discoOrigen < discoDestino)){
                        int elemento[] = new int[1];
                        pilaOrigen = Pila.desapilar(pilaOrigen, elemento);
                        pilaDestino = Pila.apilar(pilaDestino, discoOrigen);
                    }
                    else{
                        System.out.println("Movimiento no permitido");
                    }

                    switch(desde){
                        case 1->torre1 = pilaOrigen;
                        case 2->torre2 = pilaOrigen;
                        case 3->torre3 = pilaOrigen;
                    }

                    switch(hasta){
                        case 1->torre1 = pilaDestino;
                        case 2->torre2 = pilaDestino;
                        case 3->torre3 = pilaDestino;
                    }

                }
                else{
                    System.out.println("No se puede mover a la misma torre");
                }
                
            } else if (opcion != 2) {
                System.out.println("Opción inválida");
            }
        } while (opcion != 3);
    }
}
