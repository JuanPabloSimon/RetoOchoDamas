package org.example;

public class OchoReinas {
    static int[][] tablero = new int[8][8];
    static boolean solucion = false;

    public static void main(String args[]) {
        // Colocar reinas en el ablero
//        tablero[4][4] = 1;
//        tablero[5][1] = 1;
//        tablero[6][5] = 1;

        resolver(0);



        if(!solucion)
            System.out.println("No hay una solucion posible");
    }

    public static void resolver(int fila) {

        // if (solucion) return; // Al ser recursiva si ya encontro una solucion la devuelve, solo la primera

        if (fila == 8) {
            mostrarSolucion();
            solucion = true;
            return;
        }

        // controlamos si hay una reina enn la fila, que pase a la siguiente
        if(hayReinaenFila(fila)) {
            if(esSeguro(fila, obtenerColumna(fila))) {
                resolver(fila + 1);
                return;
            }
            return;
        }


        for (int col = 0; col < 8; col++){
            if (esSeguro(fila, col)) {
                tablero[fila][col] = 1;
                resolver(fila +1);
                tablero[fila][col] = 0;
            }
        }
    }

    static boolean esSeguro(int fila, int columna) {

        //Columnas
        for (int i = 0; i < fila; i++) {
            if (tablero[i][columna] == 1) return false;
        }

        // Verificar diagonal principal
        int i = fila - 1;
        int j = columna -1;
        while (i >= 0 && j >= 0) {
            if (tablero[i][j] == 1) return false;
            i--;
            j--;
        }

        // Verificar Diagonal secundaria
        i = fila - 1;
        j = columna +1;
        while (i >= 0 && j < 8) {
            if (tablero[i][j] == 1) return false;
            i--;
            j++;
        };

        return true;
    }

    public static boolean hayReinaenFila(int fila) {
        for(int i = 0; i < 8; i++) {
            if(tablero[fila][i] == 1) return true;
        }
        return false;
    }

    public static int obtenerColumna(int fila) {
        for (int i  =0; i < 8; i++) {
            if(tablero[fila][i] == 1) return i;
        }
        return -1; // esto no deberia pasar y romperia todo
    }

    public static void mostrarSolucion() {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                System.out.print(tablero[i][j] == 1 ? "Q  " : ".  ");
            }
            System.out.println();
        }
            System.out.println();
    }



}
