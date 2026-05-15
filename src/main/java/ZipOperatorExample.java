import io.reactivex.Observable;

/**
 * Operador zip: Combina los elementos de múltiples Observables emitiéndolos
 * en pares, esperando a que cada Observable emita su siguiente elemento.
 * 
 * En este ejemplo, un Observable de números se combina con uno de letras.
 * zip sincroniza las emisiones: toma el primer elemento de cada Observable,
 * los combina, luego el segundo, y así sucesivamente.
 * 
 * Observable1: 1, 2, 3
 * Observable2: "A", "B", "C"
 * Salida:      "1A", "2B", "3C"
 */
public class ZipOperatorExample {
    public static void main(String[] args) {
        Observable<Integer> observable1 = Observable.just(1, 2, 3);
        Observable<String> observable2 = Observable.just("A", "B", "C");

        Observable.zip(observable1, observable2, (num, letter) -> num + letter)
                .subscribe(System.out::println);
    }
}
