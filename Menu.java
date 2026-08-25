import java.util.Scanner;

public static void main(String[] args) throws Exception {
    Scanner sc = new Scanner(System.in);
    System.out.println("Ingrese el tamaño de la matriz");
    int n = sc.nextInt();

    ObjetoClases[][] teatro = new ObjetoClases[n][n];
    Metodos m = new Metodos();

    boolean continuar = true;
        while (continuar) {
        System.out.println("=============================");
        System.out.println("Bienvenido a teatro xd");
        System.out.println("========================");
        System.out.println("Seleccione que desea realizar");
        System.out.println("1) Ingresar sillas");
        System.out.println("2) organizar filas");
        System.out.println("3) imprimir matriz");
        System.out.println("4) salir");


            int opt = sc.nextInt();
            switch (opt) {
                case 1:
                    teatro = m.IngresarSilla(teatro);
                    break;
                case 2:
                    teatro = m.OrganizarFilas(teatro);
                    break;
                case 3:
                    m.MostrarMatriz(teatro);
                    break;
                case 4:
                    System.out.println("Chao");
                    continuar = false;
                    break;
                default:
                    System.out.println("Numero equivocado");
                    break;
            }
        }
        sc.close();
}