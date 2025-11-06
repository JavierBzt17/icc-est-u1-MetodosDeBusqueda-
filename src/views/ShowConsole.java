package views;

public class ShowConsole {

    public ShowConsole() {
    }

    public void printArray(int[] arreglo) {
        for (int i = 0; i < arreglo.length; i++) {
            System.out.print(arreglo[i] + ",");
        }
        System.out.println();
    }

    public void printResult(int result, int value) {
        if (result != -1) {
            System.out.println("El numero {" + value + "} encontro en la posiscion [" + result + "]");
        } else {
            System.out.println("Error -> No se encontro el {" + value + "}");
        }
    }

    public void printResult(Integer result) {
        if (result != null) {
            System.out.println("El {" + result + "} se encontro");
        } else {
            System.out.println("Error -> El numero buscado NO se encontro");
        }
    }
}