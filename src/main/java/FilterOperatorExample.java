import io.reactivex.Observable;

/**
 * Operador filter: Filtra los elementos emitidos según una condición.
 * 
 * En este ejemplo, solo se permiten los números pares.
 * El operador filter recibe una condición booleana y solo deja pasar
 * los elementos que la cumplen.
 * 
 * Entrada:  1, 2, 3, 4, 5
 * Salida:   2, 4
 */
public class FilterOperatorExample {
    public static void main(String[] args) {
        Observable.just(1, 2, 3, 4, 5)
                .filter(item -> item % 2 == 0)
                .subscribe(System.out::println);
    }
}
