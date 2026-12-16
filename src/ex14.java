// program to implement CompletableFuture
import java.util.concurrent.*;

class ex14 {
    void main() throws Exception {

        CompletableFuture<Integer> f1 = CompletableFuture.supplyAsync(() -> 100);
        CompletableFuture<Integer> f2 = CompletableFuture.supplyAsync(() -> 50);

        CompletableFuture<Integer> f3 = f1.thenCombine(f2, (a, b) -> a + b);
        System.out.println(f3.join());

        CompletableFuture<String> f4 = f3.thenApply(a -> "Bill: " + a);
        System.out.println(f4.join());

        f4.thenAccept(a -> System.out.println(a)).join();

        f4.thenRun(() -> System.out.println("Order placed")).join();

        CompletableFuture<String> f5 = f3.thenCompose(a ->
                CompletableFuture.supplyAsync(() -> "Paid: " + a));
        System.out.println(f5.join());

        CompletableFuture<Integer> f6 = CompletableFuture.<Integer>supplyAsync(() -> {
            throw new RuntimeException();
        }).exceptionally(e -> 0);
        System.out.println(f6.join());

        CompletableFuture<Integer> f7 = CompletableFuture.supplyAsync(() -> 200)
                .handle((a, e) -> e == null ? a : 0);
        System.out.println(f7.get());

        CompletableFuture<Void> f8 = CompletableFuture.runAsync(() ->
                System.out.println("Message sent"));

        CompletableFuture.allOf(f1, f2, f3, f8).join();

        CompletableFuture<Object> f9 = CompletableFuture.anyOf(f1, f2);
        System.out.println(f9.join());

        System.out.println(f3.join());
        System.out.println(f1.get());
    }
}