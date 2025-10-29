package SRC.Model;

import javax.swing.JOptionPane;

public class Empresa {
    String nombre;
    ProductoBase[][]depositoA;
    ProductoBase[][]depositoB;
    ProductoBase[][]depositoC;
    public Empresa(String nombre, int filasA,int columnasA, int filasB, int columnasB, int filasC, int columnasC) {
        this.nombre = nombre;
        this.depositoA = new ProductoBase[filasA][columnasA];
        this.depositoB = new ProductoBase[filasB][columnasB];
        this.depositoC = new ProductoBase[filasC][columnasC];
    }
    public void BorrarProducto(int eleccionDeposito,int posicionFila, int posicionColumna){
        switch (eleccionDeposito) {
            case 1:
                depositoA[posicionFila][posicionColumna]=null;
                System.out.println("Producto borrado");
                break;
            case 2:
                depositoB[posicionFila][posicionColumna]=null;
                System.out.println("Producto borrado");
                break;
            case 3:
                depositoC[posicionFila][posicionColumna]=null;
                System.out.println("Producto borrado");
                break;
            default:
            JOptionPane.showMessageDialog(null, "No se encontro el deposito seleccionado");
                break;
        }
    }
    public void  AñadirProductos(int eleccionDeposito,ProductoBase producto,int posicionFila, int posicionColumna){
        switch (eleccionDeposito) {
            case 1:
                depositoA[posicionFila][posicionColumna]=producto;
                break;
            case 2:
                depositoB[posicionFila][posicionColumna]=producto;
                break;
            case 3:
                depositoC[posicionFila][posicionColumna]=producto;
                break;
            default:
            JOptionPane.showMessageDialog(null, "No se encontro el deposito seleccionado");
                break;
        }
    }
    public void ShowTotalPrice(byte eleccionDeposito){
        switch (eleccionDeposito) {
            case 1:
                double totalPrice=0;
                for (int i = 0; i < depositoA.length; i++) {
                    for (int j = 0; j < depositoA[i].length; j++) {
                        if (depositoA[i][j]==null) {
                        }else{
                            totalPrice+=depositoA[i][j].getPrecio();
                        }
                    }
                }
                System.out.println("El costo total del deposito A es de "+totalPrice);
                break;
            case 2:
                double totalPriceB=0;
                for (int i = 0; i < depositoB.length; i++) {
                    for (int j = 0; j < depositoB[i].length; j++) {
                        if (depositoB[i][j]==null) {
                        }else{
                            totalPriceB+=depositoB[i][j].getPrecio();
                        }
                    }
                }
                System.out.println("El costo total del deposito B es de "+totalPriceB);
            break;
            case 3:
                double totalPriceC=0;
                for (int i = 0; i < depositoC.length; i++) {
                    for (int j = 0; j < depositoC[i].length; j++) {
                        if (depositoC[i][j]==null) {
                        }else{
                            totalPriceC+=depositoC[i][j].getPrecio();
                        }
                    }
                }
                System.out.println("El costo total del deposito C es de "+totalPriceC);
            default:
            System.out.println("Opcion invalida");
                break;
        }
    }
    public void ShowStockTotal(byte eleccionDeposito){
        switch (eleccionDeposito) {
            case 1:
            int cantidad=0;
            for (int i = 0; i < depositoA.length; i++) {
                for (int j = 0; j < depositoA.length; j++) {
                    if (depositoA[i][j]==null) {
                        
                    }else{
                        cantidad+=depositoA[i][j].getCantidad();
                    }
                }
            }
            System.out.println("El stock total del deposito A es "+cantidad);
                break;
            case 2:
                int cantidadB=0;
                for (int i = 0; i < depositoB.length; i++) {
                    for (int j = 0; j < depositoB.length; j++) {
                        if (depositoB[i][j]==null) {
                        
                        }else{
                    cantidadB+=depositoB[i][j].getCantidad();
                    }
                }
            }
            System.out.println("El stock total del deposito B es "+cantidadB);

            break;

            case 3:
                int cantidadC=0;
                for (int i = 0; i < depositoC.length; i++) {
                    for (int j = 0; j < depositoC.length; j++) {
                        if (depositoC[i][j]==null) {
                        
                        }else{
                            cantidadC+=depositoC[i][j].getCantidad();
                    }
                }
            }
            System.out.println("El stock total del deposito C es "+cantidadC);
            break;
        
            default:
                break;
        }

    }
}
