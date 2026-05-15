import io.reactivex.Observable;

/**
 * Operador flatMap: Transforma cada elemento en un Observable y aplana todos
 * los Observables resultantes en una única secuencia.
 * 
 * En este ejemplo, cada número se convierte en un Observable que emite
 * dos valores: el número multiplicado por 10 y por 20.
 * flatMap es útil cuando necesitas hacer operaciones asíncronas por cada elemento.
 * 
 * Entrada:  1, 2, 3
 * Salida:   10, 20, 20, 40, 30, 60
 */
public class FlatMapOperatorExample {
    public static void main(String[] args) {
        Observable.just(1, 2, 3)
                .flatMap(item -> Observable.just(item * 10, item * 20))
                .subscribe(System.out::println);
    }
}
