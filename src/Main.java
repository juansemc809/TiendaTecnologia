import java.util.ArrayList;
import java.util.Scanner;

void main() {
    
        Scanner sc = new Scanner(System.in);
        ArrayList<Cliente> lista = new ArrayList<>();

        int opcion;

        do {
            System.out.println(" TIENDA TECNOLOGICA ");
            System.out.println("1. Registrar Cliente Regular");
            System.out.println("2. Registrar Cliente Frecuente");
            System.out.println("3. Registrar Cliente Mayorista");
            System.out.println("4. Buscar cliente");
            System.out.println("5. Mostrar todos");
            System.out.println("6. Mostrar por tipo");
            System.out.println("7. Calcular total");
            System.out.println("8. Mostrar compras altas");
            System.out.println("9. Cliente que más pagó");
            System.out.println("0. Salir");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1 -> {
                    System.out.print("Nombre: ");
                    String n = sc.nextLine();
                    System.out.print("ID: ");
                    String id = sc.nextLine();
                    System.out.print("Valor compra: ");
                    double v = sc.nextDouble();

                    lista.add(new ClienteRegular(n, id, v));
                }

                case 2 -> {
                    System.out.print("Nombre: ");
                    String n = sc.nextLine();
                    System.out.print("ID: ");
                    String id = sc.nextLine();
                    System.out.print("Valor compra: ");
                    double v = sc.nextDouble();
                    System.out.print("Número de compras: ");
                    int num = sc.nextInt();

                    lista.add(new ClienteFrecuente(n, id, v, num));
                }

                case 3 -> {
                    System.out.print("Nombre: ");
                    String n = sc.nextLine();
                    System.out.print("ID: ");
                    String id = sc.nextLine();
                    System.out.print("Valor compra: ");
                    double v = sc.nextDouble();
                    System.out.print("Cantidad productos: ");
                    int cant = sc.nextInt();

                    lista.add(new ClienteMayorista(n, id, v, cant));
                }

                case 4 -> {
                    System.out.print("Ingrese ID: ");
                    String buscar = sc.nextLine();

                    for (Cliente c : lista) {
                        if (c.getIdentificacion().equals(buscar)) {
                            double total = c.calcularTotalPagar();
                            c.imprimirResumen(total);
                        }
                    }
                }

                case 5 -> {
                    for (Cliente c : lista) {
                        double total = c.calcularTotalPagar();
                        c.imprimirResumen(total);
                        System.out.println("-----");
                    }
                }

                case 6 -> {
                    System.out.println("1. Regular  2. Frecuente  3. Mayorista");
                    int tipo = sc.nextInt();

                    for (Cliente c : lista) {
                        if ((tipo == 1 && c instanceof ClienteRegular) ||
                                (tipo == 2 && c instanceof ClienteFrecuente) ||
                                (tipo == 3 && c instanceof ClienteMayorista)) {

                            double total = c.calcularTotalPagar();
                            c.imprimirResumen(total);
                            System.out.println("-----");
                        }
                    }
                }

                case 7 -> {
                    for (Cliente c : lista) {
                        double total = c.calcularTotalPagar();
                        c.imprimirResumen(total);
                    }
                }

                case 8 -> {
                    for (Cliente c : lista) {
                        if (c.compraAlta()) {
                            double total = c.calcularTotalPagar();
                            c.imprimirResumen(total);
                        }
                    }
                }

                case 9 -> {
                    Cliente mayor = null;
                    double max = 0;

                    for (Cliente c : lista) {
                        double total = c.calcularTotalPagar();
                        if (total > max) {
                            max = total;
                            mayor = c;
                        }
                    }

                    if (mayor != null) {
                        mayor.imprimirResumen(max);
                    }
                }

                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción inválida");
            }

        } while (opcion != 0);

        sc.close();
    }