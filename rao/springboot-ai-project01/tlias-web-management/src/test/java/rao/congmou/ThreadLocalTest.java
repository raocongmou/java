package rao.congmou;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class ThreadLocalTest {
    private static final ThreadLocal<String> CURRENT_LOCAL = new ThreadLocal<>();

    @Test
    public void threadLocalTest() {
        CURRENT_LOCAL.set("username");

        new Thread(new Runnable() {
            private static final ThreadLocal<String> CURRENT_LOCAL = new ThreadLocal<>();
            @Override
            public void run() {
                CURRENT_LOCAL.set("username2");
                System.out.println(CURRENT_LOCAL.get());
            }
        }).run();
        System.out.println(CURRENT_LOCAL.get());
    }
}
