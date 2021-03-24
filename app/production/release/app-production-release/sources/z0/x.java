package z0;

import java.io.Closeable;
import java.io.Flushable;

public interface x extends Closeable, Flushable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    a0 d();

    @Override // java.io.Flushable
    void flush();

    void k(f fVar, long j);
}
