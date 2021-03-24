package n0.e0;

import java.util.concurrent.TimeUnit;

public final class b extends a {
    public static final b b = new b();

    public b() {
        super(TimeUnit.NANOSECONDS);
    }

    public String toString() {
        return "TimeSource(System.nanoTime())";
    }
}
