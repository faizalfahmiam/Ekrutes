package o0.h.a.a.j;

import java.io.Closeable;

public abstract class o implements Closeable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ((c) this).k.get().close();
    }
}
