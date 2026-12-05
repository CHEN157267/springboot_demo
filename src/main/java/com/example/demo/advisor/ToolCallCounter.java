package com.example.demo.advisor;

public class ToolCallCounter {
    // private static final ThreadLocal<Integer> N
    private static final ThreadLocal<Integer> COUNTER = ThreadLocal.withInitial(() -> 0);
    private static final ThreadLocal<Integer> SUCCESS = ThreadLocal.withInitial(() -> 0);
    //    static int inc()      → +1 并返回
    public static int inc() {
        int n = COUNTER.get() + 1;
        COUNTER.set(n);
        return n;
    }
    //    static int get()
    public static int get() {
        return COUNTER.get();
    }
    //    static void reset()   → set(0)
    public static void reset() {
        SUCCESS.set(0);
        COUNTER.set(0);
    }
    //    static void clear()   → remove()   ← 请求结束必须调
    public static void clear() {
        COUNTER.remove();
        SUCCESS.remove();
    }

    public static int incSuccess() {
        int n = SUCCESS.get() + 1;
        SUCCESS.set(n);
        return n;
    }
    public static int getSuccess() {
        return SUCCESS.get();
    }

}
