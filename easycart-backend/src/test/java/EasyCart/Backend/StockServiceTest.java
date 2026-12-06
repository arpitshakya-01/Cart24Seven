package EasyCart.Backend;

import EasyCart.Backend.repository.JdbcRepositorySupport;
import EasyCart.Backend.service.StockService;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

class StockServiceTest {
    @Test
    void reservesOnlyWhenConditionalDatabaseUpdateChangesAStockRow() {
        JdbcRepositorySupport jdbc = mock(JdbcRepositorySupport.class);
        StockService stock = new StockService(jdbc);
        when(jdbc.update(anyString(), any(Object[].class))).thenReturn(1, 0);

        assertTrue(stock.reserve(4L, 2));
        assertFalse(stock.reserve(4L, 3));
        assertFalse(stock.reserve(4L, 0));
        assertFalse(stock.reserve(null, 1));
        verify(jdbc, times(2)).update(anyString(), any(Object[].class));
    }

    @Test
    void releaseAddsQuantityBackToTheDatabaseStock() {
        JdbcRepositorySupport jdbc = mock(JdbcRepositorySupport.class);
        StockService stock = new StockService(jdbc);

        stock.release(8L, 3);
        stock.release(null, 3);
        stock.release(8L, 0);

        verify(jdbc, times(1)).update(anyString(), any(Object[].class));
    }

    @Test
    void concurrentReservationsCannotExceedAvailableStock() throws Exception {
        JdbcRepositorySupport jdbc = mock(JdbcRepositorySupport.class);
        AtomicInteger remaining = new AtomicInteger(8);
        when(jdbc.update(anyString(), any(Object[].class))).thenAnswer(invocation -> {
            for (;;) {
                int current = remaining.get();
                if (current == 0) return 0;
                if (remaining.compareAndSet(current, current - 1)) return 1;
            }
        });
        StockService stock = new StockService(jdbc);
        int attempts = 32;
        CountDownLatch ready = new CountDownLatch(attempts);
        CountDownLatch start = new CountDownLatch(1);
        var pool = Executors.newFixedThreadPool(attempts);
        try {
            List<java.util.concurrent.Future<Boolean>> results = new ArrayList<>();
            for (int i = 0; i < attempts; i++) results.add(pool.submit(() -> {
                ready.countDown();
                start.await();
                return stock.reserve(1L, 1);
            }));
            ready.await();
            start.countDown();
            int reserved = 0;
            for (var result : results) if (result.get()) reserved++;
            assertEquals(8, reserved);
            assertEquals(0, remaining.get());
        } finally {
            pool.shutdownNow();
        }
    }
}
