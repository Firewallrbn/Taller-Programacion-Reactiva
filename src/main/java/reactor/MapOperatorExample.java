package reactor;

import reactor.core.publisher.Flux;

/**
 * Operador map en Reactor: Transforma cada elemento emitido aplicando una función.
 * 
 * En este ejemplo, cada número se multiplica por 2.
 * Flux es la clase principal de Reactor para secuencias de 0 a N elementos.
 * 
 * Entrada:  1, 2, 3, 4, 5
 * Salida:   2, 4, 6, 8, 10
 */
public class MapOperatorExample {
    public static void main(String[] args) {
        Flux.just(1, 2, 3, 4, 5)
                .map(item -> item * 2)
                .subscribe(System.out::println);
    }
}
