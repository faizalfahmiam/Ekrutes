package p0.e0;

import java.util.Objects;

public final class c {
    public static final c b = new c();
    public final /* synthetic */ b a = b.b;

    public String toString() {
        Objects.requireNonNull(b.b);
        return "TimeSource(System.nanoTime())";
    }
}
