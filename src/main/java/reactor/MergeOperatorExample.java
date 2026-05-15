package reactor;

import reactor.core.publisher.Flux;

/**
 * Operador merge en Reactor: Combina múltiples Flux emitiendo los elementos
 * en el orden en que se producen.
 * 
 * En este ejemplo, dos Flux se fusionan en uno solo.
 * 
 * Flux1: 1, 3, 5
 * Flux2: 2, 4, 6
 * Salida: 1, 3, 5, 2, 4, 6 (en orden síncrono)
 */
public class MergeOperatorExample {
    public static void main(String[] args) {
        Flux<Integer> flux1 = Flux.just(1, 3, 5);
        Flux<Integer> flux2 = Flux.just(2, 4, 6);

        Flux.merge(flux1, flux2)
                .subscribe(System.out::println);
    }
}
