package rao.congmou.utils;

public class CurrentHolder {

    public static final ThreadLocal<Integer> CURRENT_LOCAL = new ThreadLocal<>();

    public static void setCurrent(Integer value) {
        CURRENT_LOCAL.set(value);
    }

    public static Integer getCurrent() {
        return CURRENT_LOCAL.get();
    }

    public static void remove() {
        CURRENT_LOCAL.remove();
    }
}
