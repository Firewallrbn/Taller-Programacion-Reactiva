package reactor;

import reactor.core.publisher.Flux;

/**
 * Operador flatMap en Reactor: Transforma cada elemento en un Publisher y aplana
 * todos los Publishers resultantes en una única secuencia.
 * 
 * En este ejemplo, cada número se convierte en un Flux que emite
 * dos valores: el número multiplicado por 10 y por 20.
 * 
 * Entrada:  1, 2, 3
 * Salida:   10, 20, 20, 40, 30, 60
 */
public class FlatMapOperatorExample {
    public static void main(String[] args) {
        Flux.just(1, 2, 3)
                .flatMap(item -> Flux.just(item * 10, item * 20))
                .subscribe(System.out::println);
    }
}
