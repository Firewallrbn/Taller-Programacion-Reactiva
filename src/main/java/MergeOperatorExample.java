import io.reactivex.Observable;

/**
 * Operador merge: Combina múltiples Observables emitiendo los elementos
 * en el orden en que se producen (intercalados según el tiempo de emisión).
 * 
 * En este ejemplo, dos Observables se fusionan en uno solo.
 * merge es útil cuando tienes múltiples fuentes de datos y quieres
 * procesarlas como un único flujo.
 * 
 * Observable1: 1, 3, 5
 * Observable2: 2, 4, 6
 * Salida:      1, 3, 5, 2, 4, 6 (en orden síncrono)
 */
public class MergeOperatorExample {
    public static void main(String[] args) {
        Observable<Integer> observable1 = Observable.just(1, 3, 5);
        Observable<Integer> observable2 = Observable.just(2, 4, 6);

        Observable.merge(observable1, observable2)
                .subscribe(System.out::println);
    }
}
