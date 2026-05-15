package reactor;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * CASO REAL: Procesamiento de pedidos de una tienda online.
 * 
 * Escenario: Una tienda recibe pedidos en tiempo real y necesita:
 * 1. Validar que los pedidos tengan datos correctos
 * 2. Aplicar descuentos a categorías específicas
 * 3. Calcular el total de cada pedido
 * 4. Agrupar ventas por categoría
 * 5. Mostrar las categorías con más ventas
 * 
 * Operadores usados: filter, map, flatMap, merge, zip, reduce, distinct, take
 */

class Order {
    private final String orderId;
    private final String product;
    private final String category;
    private final int quantity;
    private final double price;

    public Order(String orderId, String product, String category, int quantity, double price) {
        this.orderId = orderId;
        this.product = product;
        this.category = category;
        this.quantity = quantity;
        this.price = price;
    }

    public String getOrderId() { return orderId; }
    public String getProduct() { return product; }
    public String getCategory() { return category; }
    public int getQuantity() { return quantity; }
    public double getPrice() { return price; }

    @Override
    public String toString() {
        return String.format("Order[%s, %s, %s, qty=%d, $%.2f]", orderId, product, category, quantity, price);
    }
}

class ProcessedOrder {
    private final String orderId;
    private final String product;
    private final String category;
    private final double total;
    private final double discountApplied;

    public ProcessedOrder(String orderId, String product, String category, double total, double discountApplied) {
        this.orderId = orderId;
        this.product = product;
        this.category = category;
        this.total = total;
        this.discountApplied = discountApplied;
    }

    public String getOrderId() { return orderId; }
    public String getProduct() { return product; }
    public String getCategory() { return category; }
    public double getTotal() { return total; }
    public double getDiscountApplied() { return discountApplied; }

    @Override
    public String toString() {
        return String.format("Processed[%s, %s, %s, total=$%.2f, discount=%.0f%%]",
                orderId, product, category, total, discountApplied);
    }
}

public class CustomExample {
    public static void main(String[] args) {

        // Simulamos dos fuentes de pedidos (ej: tienda física y tienda online)
        Flux<Order> storeOrders = Flux.just(
                new Order("S001", "Laptop", "Electronics", 2, 1000.0),
                new Order("S002", "Camiseta", "Clothing", 5, 25.0),
                new Order("S003", "Audifonos", "Electronics", 3, 150.0),
                new Order("S004", "Zapatos", "Clothing", 1, 80.0),
                new Order("S005", "Teclado", "Electronics", 0, 50.0)  // Pedido inválido (cantidad 0)
        );

        Flux<Order> onlineOrders = Flux.just(
                new Order("O001", "Monitor", "Electronics", 1, 400.0),
                new Order("O002", "Pantalon", "Clothing", 3, 45.0),
                new Order("O003", "Mouse", "Electronics", 4, 30.0),
                new Order("O004", "Chaqueta", "Clothing", -1, 120.0),  // Pedido inválido (cantidad negativa)
                new Order("O005", "Tablet", "Electronics", 2, 600.0)
        );

        System.out.println("=== TIENDA ONLINE - PROCESAMIENTO DE PEDIDOS ===\n");

        // PASO 1: merge - Combinamos pedidos de ambas fuentes
        Flux<Order> allOrders = Flux.merge(storeOrders, onlineOrders);

        // PASO 2: filter - Eliminamos pedidos inválidos (cantidad <= 0 o precio <= 0)
        Flux<Order> validOrders = allOrders
                .filter(order -> order.getQuantity() > 0 && order.getPrice() > 0);

        // PASO 3: map + flatMap - Aplicamos descuentos y calculamos totales
        // Electronics tiene 10% de descuento, Clothing 5%
        Flux<ProcessedOrder> processedOrders = validOrders
                .flatMap(order -> {
                    double discount = order.getCategory().equals("Electronics") ? 0.10 : 0.05;
                    double total = order.getQuantity() * order.getPrice() * (1 - discount);
                    return Flux.just(new ProcessedOrder(
                            order.getOrderId(),
                            order.getProduct(),
                            order.getCategory(),
                            total,
                            discount * 100
                    ));
                });

        // Mostramos pedidos procesados
        System.out.println("--- Pedidos Válidos Procesados ---");
        processedOrders
                .doOnNext(p -> System.out.println("  " + p))
                // PASO 4: map - Extraemos solo los totales
                .map(ProcessedOrder::getTotal)
                // PASO 5: reduce - Calculamos el total general de ventas
                .reduce(Double::sum)
                .block();  // Esperamos el resultado (solo para ejemplo síncrono)

        // Recreamos el flujo para las siguientes operaciones
        Flux<ProcessedOrder> processedOrders2 = Flux.merge(storeOrders, onlineOrders)
                .filter(order -> order.getQuantity() > 0 && order.getPrice() > 0)
                .flatMap(order -> {
                    double discount = order.getCategory().equals("Electronics") ? 0.10 : 0.05;
                    double total = order.getQuantity() * order.getPrice() * (1 - discount);
                    return Flux.just(new ProcessedOrder(
                            order.getOrderId(), order.getProduct(), order.getCategory(), total, discount * 100));
                });

        // PASO 6: distinct - Mostramos categorías únicas
        System.out.println("\n--- Categorías Únicas ---");
        processedOrders2
                .map(ProcessedOrder::getCategory)
                .distinct()
                .subscribe(cat -> System.out.println("  " + cat));

        // Recreamos el flujo una última vez
        Flux<ProcessedOrder> processedOrders3 = Flux.merge(storeOrders, onlineOrders)
                .filter(order -> order.getQuantity() > 0 && order.getPrice() > 0)
                .flatMap(order -> {
                    double discount = order.getCategory().equals("Electronics") ? 0.10 : 0.05;
                    double total = order.getQuantity() * order.getPrice() * (1 - discount);
                    return Flux.just(new ProcessedOrder(
                            order.getOrderId(), order.getProduct(), order.getCategory(), total, discount * 100));
                });

        // PASO 7: zip - Combinamos total de ventas con cantidad de pedidos
        Mono<Double> totalSales = processedOrders3
                .map(ProcessedOrder::getTotal)
                .reduce(Double::sum);

        Mono<Long> orderCount = Flux.merge(storeOrders, onlineOrders)
                .filter(order -> order.getQuantity() > 0 && order.getPrice() > 0)
                .count();

        System.out.println("\n--- Resumen Final (zip) ---");
        Mono.zip(totalSales, orderCount, (sales, count) ->
                String.format("  Total ventas: $%.2f | Pedidos válidos: %d", sales, count))
                .subscribe(System.out::println);

        // Simulación de pedidos en tiempo real con delay
        System.out.println("\n--- Simulación de Pedidos en Tiempo Real ---");
        Flux<Order> liveOrders = Flux.just(
                        new Order("L001", "Smartwatch", "Electronics", 1, 250.0),
                        new Order("L002", "Gorra", "Clothing", 2, 20.0),
                        new Order("L003", "Cargador", "Electronics", 3, 15.0)
                )
                .delayElements(Duration.ofMillis(500));  // Simula llegada cada 500ms

        liveOrders
                .filter(order -> order.getQuantity() > 0)
                .map(order -> {
                    double discount = order.getCategory().equals("Electronics") ? 0.10 : 0.05;
                    double total = order.getQuantity() * order.getPrice() * (1 - discount);
                    return String.format("  [%s] %s - $%.2f (descuento %.0f%%)",
                            order.getOrderId(), order.getProduct(), total, discount * 100);
                })
                .doOnNext(System.out::println)
                .blockLast();  // Espera a que terminen todos

        System.out.println("\n=== FIN DEL PROCESAMIENTO ===");
    }
}
