package o0.h.c.a0.z;

import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import o0.h.c.c0.c;
import o0.h.c.k;
import o0.h.c.n;
import o0.h.c.p;
import o0.h.c.q;
import o0.h.c.s;

public final class f extends c {
    public static final Writer s = new a();
    public static final s t = new s("closed");
    public final List<n> p = new ArrayList();
    public String q;
    public n r = p.a;

    public class a extends Writer {
        @Override // java.io.Closeable, java.io.Writer, java.lang.AutoCloseable
        public void close() {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
            throw new AssertionError();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) {
            throw new AssertionError();
        }
    }

    public f() {
        super(s);
    }

    @Override // o0.h.c.c0.c
    public c N() {
        f0(p.a);
        return this;
    }

    @Override // o0.h.c.c0.c
    public c Y(long j) {
        f0(new s(Long.valueOf(j)));
        return this;
    }

    @Override // o0.h.c.c0.c
    public c Z(Boolean bool) {
        if (bool == null) {
            f0(p.a);
            return this;
        }
        f0(new s(bool));
        return this;
    }

    @Override // o0.h.c.c0.c
    public c a0(Number number) {
        if (number == null) {
            f0(p.a);
            return this;
        }
        if (!this.k) {
            double doubleValue = number.doubleValue();
            if (Double.isNaN(doubleValue) || Double.isInfinite(doubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        f0(new s(number));
        return this;
    }

    @Override // o0.h.c.c0.c
    public c b0(String str) {
        if (str == null) {
            f0(p.a);
            return this;
        }
        f0(new s(str));
        return this;
    }

    @Override // o0.h.c.c0.c
    public c c0(boolean z) {
        f0(new s(Boolean.valueOf(z)));
        return this;
    }

    @Override // java.io.Closeable, o0.h.c.c0.c, java.lang.AutoCloseable
    public void close() {
        if (this.p.isEmpty()) {
            this.p.add(t);
            return;
        }
        throw new IOException("Incomplete document");
    }

    public final n e0() {
        List<n> list = this.p;
        return list.get(list.size() - 1);
    }

    @Override // o0.h.c.c0.c
    public c f() {
        k kVar = new k();
        f0(kVar);
        this.p.add(kVar);
        return this;
    }

    public final void f0(n nVar) {
        if (this.q != null) {
            if (!(nVar instanceof p) || this.m) {
                ((q) e0()).a.put(this.q, nVar);
            }
            this.q = null;
        } else if (this.p.isEmpty()) {
            this.r = nVar;
        } else {
            n e0 = e0();
            if (e0 instanceof k) {
                ((k) e0).f.add(nVar);
                return;
            }
            throw new IllegalStateException();
        }
    }

    @Override // o0.h.c.c0.c, java.io.Flushable
    public void flush() {
    }

    @Override // o0.h.c.c0.c
    public c g() {
        q qVar = new q();
        f0(qVar);
        this.p.add(qVar);
        return this;
    }

    @Override // o0.h.c.c0.c
    public c i() {
        if (this.p.isEmpty() || this.q != null) {
            throw new IllegalStateException();
        } else if (e0() instanceof k) {
            List<n> list = this.p;
            list.remove(list.size() - 1);
            return this;
        } else {
            throw new IllegalStateException();
        }
    }

    @Override // o0.h.c.c0.c
    public c l() {
        if (this.p.isEmpty() || this.q != null) {
            throw new IllegalStateException();
        } else if (e0() instanceof q) {
            List<n> list = this.p;
            list.remove(list.size() - 1);
            return this;
        } else {
            throw new IllegalStateException();
        }
    }

    @Override // o0.h.c.c0.c
    public c u(String str) {
        if (this.p.isEmpty() || this.q != null) {
            throw new IllegalStateException();
        } else if (e0() instanceof q) {
            this.q = str;
            return this;
        } else {
            throw new IllegalStateException();
        }
    }
}
