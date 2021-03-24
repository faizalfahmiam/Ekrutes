package o0.h.a.b.e.e;

import java.util.Iterator;
import java.util.NoSuchElementException;

public final class f3 implements Iterator {
    public int f = 0;
    public final int g;
    public final /* synthetic */ g3 h;

    public f3(g3 g3Var) {
        this.h = g3Var;
        this.g = g3Var.g();
    }

    public final byte b() {
        int i = this.f;
        if (i < this.g) {
            this.f = i + 1;
            return this.h.n(i);
        }
        throw new NoSuchElementException();
    }

    public final boolean hasNext() {
        return this.f < this.g;
    }

    @Override // java.util.Iterator
    public /* synthetic */ Object next() {
        return Byte.valueOf(b());
    }

    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
