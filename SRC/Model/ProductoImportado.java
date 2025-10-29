package SRC.Model;

import java.time.LocalDate;

public class ProductoImportado extends ProductoBase {

    public ProductoImportado(String nombre, int cantidad , double precio) {
        super(nombre, cantidad, precio=cantidad*(precio+(precio*0.05)));
    }

    
    
}
