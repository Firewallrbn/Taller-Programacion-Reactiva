import io.reactivex.Observable;

/**
 * Operador map: Transforma cada elemento emitido aplicando una función.
 * 
 * En este ejemplo, cada número se multiplica por 2.
 * El operador map recibe un valor y devuelve un valor transformado.
 * 
 * Entrada:  1, 2, 3, 4, 5
 * Salida:   2, 4, 6, 8, 10
 */
public class MapOperatorExample {
    public static void main(String[] args) {
        Observable.just(1, 2, 3, 4, 5)
                .map(item -> item * 2)
                .subscribe(System.out::println);
    }
}
