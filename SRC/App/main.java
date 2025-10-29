package SRC.App;

import javax.swing.JOptionPane;

import SRC.Model.Administrador;
import SRC.Model.Empresa;
import SRC.Model.ProductoBase;
import SRC.Model.ProductoImportado;
import SRC.Model.ProductoNacional;

public class main {
    public static void main(String[] args) {
        Administrador admin= new Administrador();
        byte user=12;
            String nombreEmpresa=JOptionPane.showInputDialog("Escriba el nombre de su empresa");
            int filasA=Integer.parseInt(JOptionPane.showInputDialog("Escribe la cantidad de filas del Deposito A"));
            int columnasA=Integer.parseInt(JOptionPane.showInputDialog("Escribe las columnas de el deposito A"));
            int filasB=Integer.parseInt(JOptionPane.showInputDialog("Escribe la cantidad de filas del Deposito B"));
            int columnasB=Integer.parseInt(JOptionPane.showInputDialog("Escribe las columnas de el deposito B"));
            int filasC=Integer.parseInt(JOptionPane.showInputDialog("Escribe la cantidad de filas del Deposito C"));
            int columnasC=Integer.parseInt(JOptionPane.showInputDialog("Escribe las columnas de el deposito C"));
            Empresa empresa= new Empresa(nombreEmpresa, filasA, columnasA, filasB, columnasB, filasC, columnasC);
            do {
                user=Byte.parseByte(JOptionPane.showInputDialog("Presione 1 para ingresar productos a uno de los depositos,2 para calcular el precio total de productos de un deposito,3 para ver el stock de cada deposito, 4 para eliminar un producto de un deposito, 0 salir"));
                switch (user) {
                    case 1:
                        user=Byte.parseByte(JOptionPane.showInputDialog("Escriba 1 si quiere agregar al deposito A, 2 para el deposito B, 3 para el deposito C"));
                        switch (user) {
                            case 1:
                                int eleccionDeposito=user;
                                int posicionFilaA=Integer.parseInt(JOptionPane.showInputDialog("Escriba en que fila quiere posicionarse"));
                                int posicionColumnasA=Integer.parseInt(JOptionPane.showInputDialog("Escriba la columnas en la que se quiere posicionar"));
                                user=Byte.parseByte(JOptionPane.showInputDialog("Escriba 1 para producto Nacional, 2 para producto Importado"));
                                switch (user) {
                                    case 1:
                                        String nombreProducto=JOptionPane.showInputDialog("Escriba el nombre del producto");
                                        int cantidadProducto=Integer.parseInt(JOptionPane.showInputDialog("Escriba la cantidad del producto"));
                                        double precioProducto=Double.parseDouble(JOptionPane.showInputDialog("Escriba el precio del producto"));
                                        empresa.AñadirProductos(eleccionDeposito, new ProductoNacional(nombreProducto, cantidadProducto, precioProducto), posicionFilaA, posicionColumnasA);
                                        break;
                                    case 2:
                                        String nombreProducto2=JOptionPane.showInputDialog("Escriba el nombre del producto");
                                        int cantidadProducto2=Integer.parseInt(JOptionPane.showInputDialog("Escriba la cantidad del producto"));
                                        double precioProducto2=Double.parseDouble(JOptionPane.showInputDialog("Escriba el precio del producto"));
                                        empresa.AñadirProductos(eleccionDeposito, new ProductoImportado(nombreProducto2, cantidadProducto2, precioProducto2), posicionFilaA, posicionColumnasA);
                                        break;
                                    default:
                                        break;
                                }
                                break;
                            case 2:
                                int eleccionDeposito2=user;
                                int posicionFilaB=Integer.parseInt(JOptionPane.showInputDialog("Escriba en que fila quiere posicionarse"));
                                int posicionColumnasB=Integer.parseInt(JOptionPane.showInputDialog("Escriba la columnas en la que se quiere posicionar"));
                                user=Byte.parseByte("Escriba 1 para producto Nacional, 2 para producto Importado");
                                switch (user) {
                                    case 1:
                                        String nombreProducto=JOptionPane.showInputDialog("Escriba el nombre del producto");
                                        int cantidadProducto=Integer.parseInt(JOptionPane.showInputDialog("Escriba la cantidad del producto"));
                                        double precioProducto=Double.parseDouble(JOptionPane.showInputDialog("Escriba el precio del producto"));
                                        empresa.AñadirProductos(eleccionDeposito2, new ProductoNacional(nombreProducto, cantidadProducto, precioProducto), posicionFilaB, posicionColumnasB);
                                        break;
                                    case 2:
                                        String nombreProducto2=JOptionPane.showInputDialog("Escriba el nombre del producto");
                                        int cantidadProducto2=Integer.parseInt(JOptionPane.showInputDialog("Escriba la cantidad del producto"));
                                        double precioProducto2=Double.parseDouble(JOptionPane.showInputDialog("Escriba el precio del producto"));
                                        empresa.AñadirProductos(eleccionDeposito2, new ProductoImportado(nombreProducto2, cantidadProducto2, precioProducto2), posicionFilaB, posicionColumnasB);
                                        break;
                                    default:
                                        break;
                                }
                                break;
                            case 3:
                                int eleccionDeposito3=user;
                                int posicionFilaC=Integer.parseInt("Escriba en que fila quiere posicionarse");
                                int posicionColumnasC=Integer.parseInt("Escriba la columnas en la que se quiere posicionar");
                                user=Byte.parseByte(JOptionPane.showInputDialog("Escriba 1 para producto Nacional, 2 para producto Importado"));
                                switch (user) {
                                    case 1:
                                        String nombreProducto=JOptionPane.showInputDialog("Escriba el nombre del producto");
                                        int cantidadProducto=Integer.parseInt(JOptionPane.showInputDialog("Escriba la cantidad del producto"));
                                        double precioProducto=Double.parseDouble(JOptionPane.showInputDialog("Escriba el precio del producto"));
                                        empresa.AñadirProductos(eleccionDeposito3, new ProductoNacional(nombreProducto, cantidadProducto, precioProducto), posicionFilaC, posicionColumnasC);
                                        break;
                                    case 2:
                                        String nombreProducto2=JOptionPane.showInputDialog("Escriba el nombre del producto");
                                        int cantidadProducto2=Integer.parseInt(JOptionPane.showInputDialog("Escriba la cantidad del producto"));
                                        double precioProducto2=Double.parseDouble(JOptionPane.showInputDialog("Escriba el precio del producto"));
                                        empresa.AñadirProductos(eleccionDeposito3, new ProductoImportado(nombreProducto2, cantidadProducto2, precioProducto2), posicionFilaC, posicionColumnasC);
                                        break;
                                    default:
                                        break;
                                }
                            break;
                        }
                    break;
                case 2:
                    user=Byte.parseByte(JOptionPane.showInputDialog("Escriba 1 si quiere ver precio total del los productos del deposito A, 2 ver precio total del los productos del deposito B, 3 ver precio total del los productos del deposito C"));
                    empresa.ShowTotalPrice(user);
                    break;
                case 3:
                    user=Byte.parseByte(JOptionPane.showInputDialog("Escriba 1 si quiere ver el stock total del deposito A, 2 ver el stock total del deposito B, 3 ver el stock total del deposito C"));
                    empresa.ShowStockTotal(user);
                    break;
                case 4:
                        int eleccionDeposito2=Byte.parseByte(JOptionPane.showInputDialog("Escriba 1 si quiere eliminar el producto  del deposito A, 2 para el deposito B, 3 para el deposito C"));
                        int posicionFilaB=Integer.parseInt(JOptionPane.showInputDialog("Escriba en que fila quiere posicionarse"));
                        int posicionColumnasB=Integer.parseInt(JOptionPane.showInputDialog("Escriba la columnas en la que se quiere posicionar"));
                        empresa.BorrarProducto(eleccionDeposito2, posicionFilaB, posicionColumnasB);
                    break;
                default:
                        break;
                }
            } while (user!=0);
    }
}
