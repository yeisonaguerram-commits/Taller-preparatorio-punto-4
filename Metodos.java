import java.util.Scanner;

public class Metodos {
    Scanner sc = new Scanner(System.in);

    public ObjetoClases[][] IngresarSilla(ObjetoClases[][] teatro) {
        for (int i = 0; i < teatro.length; i++) {
            for (int j = 0; j < teatro.length; j++) {
                ObjetoClases o = new ObjetoClases(0, 0, 0, 0);
                if (teatro[i][j] == null || teatro[i][j].getEstado() != 1) {
                    System.out.println("Ingrese el numero de la silla");
                    o.setNumerosilla(sc.nextInt());
                    System.out.println("Ingrese la fila");
                    o.setFila(sc.nextInt());
                    System.out.println("Ingrese el precio del asiento");
                    o.setPrecio(sc.nextDouble());
                    o.setEstado(1);
                    teatro[i][j] = o;

                    sc.nextLine();
                    return teatro;

                }
            } //fin fori j
        } // fin fori i
        System.out.println("Matriz llena");
        return teatro;
    } //fin metodo



    public ObjetoClases[][] OrganizarFilas(ObjetoClases[][] teatro) {
        for (int i = 0; i < teatro.length; i++) {


            for (int j = 0; j < teatro.length - 1; j++) {
                for (int k = 0; k < teatro.length - 1 - j; k++) {

                    if (teatro[i][k] != null && teatro[i][k].getEstado() == 1 && teatro[i][k+1] != null ) {
                        if (teatro[i][k].getPrecio() > teatro[i][k+1].getPrecio()) {
                            ObjetoClases aux = teatro[i][k];
                            teatro[i][k] = teatro[i][k+1];
                            teatro[i][k+1] = aux;
                        } // fin if 2
                    } // fin if
                } // fin fori k
            } // fin for j
        } //fin for 1
        return teatro;
    } // fin metodo


    public void MostrarMatriz(ObjetoClases[][] teatro) {
        for (int i = 0; i < teatro.length; i++) {
            for (int j = 0; j < teatro.length; j++) {
                if (teatro[i][j] != null && teatro[i][j].getEstado() == 1) {
                    System.out.print(teatro[i][j].getPrecio());
                } else if (teatro[i][j] == null || teatro[i][j].getEstado() != 1) {
                    System.out.print(" -- ");
                }
            } // fin fori 2
            System.out.println();
        } // fin fori 1
    } // fin metodo
}