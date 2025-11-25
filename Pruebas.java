import java.util.ArrayList;
import java.util.List;

public class Pruebas {
    public static void main(String[] args) {
        // --- PRUEBA 1: ArrayList ---
        System.out.println("--- PRUEBA CON ARRAYLIST ---");
        List<ArticuloDeLibreria> lista = new ArrayList<>();
        lista.add(new ArticuloDeLibreria("Lapicera Azul", 101));
        lista.add(new ArticuloDeLibreria("Lápiz HB", 102));
        lista.add(new ArticuloDeLibreria("Goma de borrar", 103));

        // Creamos un objeto NUEVO, pero con un SKU que ya existe (102)
        ArticuloDeLibreria aBuscar = new ArticuloDeLibreria("Lápiz HB Nuevo", 102);

        // contains() usa equals() internamente
        boolean existe = lista.contains(aBuscar); 
        System.out.println("¿La lista contiene el artículo con SKU 102? " + existe);


        // --- PRUEBA 2: HashSet ---
      /*  System.out.println("\n--- PRUEBA CON HASHSET ---");
        Set<ArticuloDeLibreria> conjunto = new HashSet<>();
        conjunto.add(new ArticuloDeLibreria("Lapicera Azul", 101));
        conjunto.add(new ArticuloDeLibreria("Lápiz HB", 102));
        conjunto.add(new ArticuloDeLibreria("Goma de borrar", 103));

        // Intentamos agregar un "duplicado" (Mismo SKU 102, diferente nombre)
        ArticuloDeLibreria duplicado = new ArticuloDeLibreria("Lápiz HB Genérico", 102);
        conjunto.add(duplicado);

        System.out.println("Tamaño del Set: " + conjunto.size()); 
        // Si todo sale bien, debe decir 3, no 4.*/
    }
}