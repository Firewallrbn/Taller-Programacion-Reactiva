package reactor;

import reactor.core.publisher.Flux;

/**
 * Operador filter en Reactor: Filtra los elementos emitidos según una condición.
 * 
 * En este ejemplo, solo se permiten los números pares.
 * 
 * Entrada:  1, 2, 3, 4, 5
 * Salida:   2, 4
 */
public class FilterOperatorExample {
    public static void main(String[] args) {
        Flux.just(1, 2, 3, 4, 5)
                .filter(item -> item % 2 == 0)
                .subscribe(System.out::println);
    }
}
