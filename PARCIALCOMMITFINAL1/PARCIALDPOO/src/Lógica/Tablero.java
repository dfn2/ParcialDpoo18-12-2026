package Lógica;

public class Tablero {

    private int TAMANIO = 8;

    public boolean esPosicionValida(int fila, int columna) {

        if (fila >= 1 && fila <= TAMANIO &&
            columna >= 1 && columna <= TAMANIO) {
            return true;
        } else {
            return false;
        }
    }
}

