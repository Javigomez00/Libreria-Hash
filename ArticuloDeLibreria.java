import java.util.Objects;

public class ArticuloDeLibreria {
    private String nombre;
    private int codigoSKU;

    public ArticuloDeLibreria(String nombre, int codigoSKU) {
        this.nombre = nombre;
        this.codigoSKU = codigoSKU;
    }

    public int getCodigoSKU() {
        return codigoSKU;
    }

    @Override
    public String toString() {
        return "Articulo (SKU: " + codigoSKU + ", Nombre: " + nombre + ")";
    }

    // 1. Implementación de equals()
    @Override
    public boolean equals(Object obj) {
        // A. Si es el mismo objeto en memoria, son iguales
        if (this == obj) return true;
        
        // B. Si el otro es null o es de otra clase, no pueden ser iguales
        if (obj == null || getClass() != obj.getClass()) return false;
        
        // C. Hacemos el casting para poder acceder a los atributos
        ArticuloDeLibreria otroArticulo = (ArticuloDeLibreria) obj;
        
        // D. La comparación REAL: ¿Tienen el mismo SKU?
        return this.codigoSKU == otroArticulo.codigoSKU;
    }

    // 2. Implementación de hashCode()
    @Override
    public int hashCode() {
        // El contrato dice: Si dos objetos son equals(), deben tener el mismo hashCode.
        // Como equals() solo mira el codigoSKU, hashCode() TAMBIÉN debe mirar solo el codigoSKU.
        return Objects.hash(codigoSKU);
    }
}