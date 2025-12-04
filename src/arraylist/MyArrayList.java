package arraylist;

public class MyArrayList {
    /**
     * Crea una array de dimensión n
     * @param n dimensión del array
     * @return array de dimensión n
     */
    public static int[] crearArray(int n){
        return new int[n];
    }

    /**
     * Copia un array en otro
     * @param array Array origen a copiar
     * @return Array copiado
     */
    public static int[] copiarArray(int[] array){
        int[] nuevo = new int[array.length];
        for(int i = 0; i < array.length; i++){
            nuevo[i] = array[i];
        }
        return nuevo;
    }    

    /**
     * rellena  un array con valores aleatorios entre dos valores dados
     * @param array Array a rellenar
     * @param min Valor mínimo
     * @param max Valor máximo
     * @param copia Indica si se debe copiar el array antes de rellenarlo
     * @return Array relleno con los valores aleatorios
     */
    public static int[] rellenarArrayAleatoriamente(int[] array, int min, int max, boolean copia){                
        if(copia){
            int [] nuevo = copiarArray(array);            
            array = nuevo;
        }
        for(int i = 0; i < array.length; i++){
            array[i] = (int)(Math.random() * (max - min + 1)) + min;
        }
        return array;
    }

    /**
     * Vuelca un array en otro a partir de una posición dada
     * Si el array origen es más grande que el espacio disponible en el array destino 
     * solo se vuelca hasta llenar el array destino
     * @param arrayOrigen Array a volcar
     * @param arrayDestino  Array destino que recibe el array a volcar
     * @param posicion Posición en el array destino donde se empieza a volcar
     * @return  Array destino con el array origen volcado a partir de la posición dada
     */
    public static int[] volcarArray(int[] arrayOrigen, int[] arrayDestino, int posicion){
        int elementosACopiar = Math.min(arrayOrigen.length, (arrayDestino.length - posicion));
        for(int i=0; i< elementosACopiar;i++){
            arrayDestino[posicion + i] = arrayOrigen[i];
        }        
        return arrayDestino; 
    }

    /**
     * Une dos arrays en uno nuevo
     * @param array1 array 1 a unir
     * @param array2 array 2 a unir
     * @return array resultante de unir array1 y array2
     */
    public static int[] unirArrays(int[] array1, int[] array2){
        int[] nuevo = crearArray(array1.length + array2.length);                
        volcarArray(array2, volcarArray(array1, nuevo, 0), array1.length);
        return nuevo;
    }

    
    /**
     * Crea un subarray de un array dado entre dos índices
     * @param array array origen
     * @param inicio índice de inicio
     *               Si inicio < 0 se toma 0
     *               Si inicio >= array.length se toma array.length -1               
     * @param fin indice de fin
     *            Si fin < 0 se toma array.length
     *            Si fin > array.length se toma array.length
     *            Si inicio > fin se toma inicio = fin
     * @return subarray
     */
    public static int[] subArray(int[] array, int inicio, int fin){
        if(inicio < 0){
            inicio = 0;
        }
        if (fin < 0){
            fin = array.length;
        }
        if(inicio >= array.length){
            inicio = array.length-1;
        }
        if(fin > array.length){
            fin = array.length;
        }   
        if(inicio > fin){
            inicio = fin;
        }

        int[] nuevo = crearArray(fin - inicio);
        for(int i = inicio; i < fin; i++){
            nuevo[i - inicio] = array[i];
        }
        return nuevo;
    }


    /**
     * Desplaza los elementos de un array una posición a la derecha
     * @param array array a desplazar
     * @param rotar indica si el último elemento se rota al principio
     * @param relleno valor con el que se rellena la posición vacía si no se rota
     */
    public static int[] desplazarIzquierda(int[] array, boolean rotar, int relleno){
        int ultimo = array[array.length -1];
        for(int i=array.length -1; i>0; i--){         
            array[i] = array[i-1];
        }   
        if(rotar)
            array[0] = ultimo;
        else
            array[0] = relleno;
        return array;
    }


    /**
     * Desplaza los elementos de un array una posición a la derecha
     * @param array array a desplazar
     * @param rotar indica si el último elemento se rota al principio
     * @param relleno valor con el que se rellena la posición vacía si no se rota
     */
    public static int[] desplazarDerecha(int[] array, boolean rotar, int relleno){
        int primero = array[0];
        for(int i=0;i<array.length-1; i++){         
            array[i] = array[i+1];
        }   
        if(rotar)
            array[array.length-1] = primero;
        else
            array[array.length-1] = relleno;

        return array;
    }
}
