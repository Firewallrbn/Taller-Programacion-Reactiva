package reactor;

import reactor.core.publisher.Flux;

/**
 * Operador zip en Reactor: Combina los elementos de múltiples Flux emitiéndolos
 * en pares, esperando a que cada Flux emita su siguiente elemento.
 * 
 * En este ejemplo, un Flux de números se combina con uno de letras.
 * 
 * Flux1: 1, 2, 3
 * Flux2: "A", "B", "C"
 * Salida: "1A", "2B", "3C"
 */
public class ZipOperatorExample {
    public static void main(String[] args) {
        Flux<Integer> flux1 = Flux.just(1, 2, 3);
        Flux<String> flux2 = Flux.just("A", "B", "C");

        Flux.zip(flux1, flux2, (num, letter) -> num + letter)
                .subscribe(System.out::println);
    }
}
