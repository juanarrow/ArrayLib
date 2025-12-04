package pila;
import arraylist.MyArrayList;

public class Pila {
    public static int[] crear(){
        return new int[0];
    }

    public static int elementos(int[] pila){
        return pila.length;
    }

    public static int[] apilar(int[] pila, int elemento){
        int[] nuevo = MyArrayList.crearArray(1);
        nuevo[0] = elemento;
        nuevo = MyArrayList.unirArrays(nuevo, pila);
        return nuevo;
    }

    public static int[] desapilar(int[] pila, int[] elemento){        
        elemento[0] = pila[0];
        pila = MyArrayList.subArray(pila, 1, pila.length);
        return pila;
    }

    public static int observa(int[] pila){
        return pila.length > 0 ? pila[0] : -1;
    }


}
