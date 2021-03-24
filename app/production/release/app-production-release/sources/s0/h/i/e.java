package s0.h.i;

public class e<T> extends d<T> {
    public final Object c = new Object();

    public e(int i) {
        super(i);
    }

    @Override // s0.h.i.c, s0.h.i.d
    public boolean a(T t) {
        boolean a;
        synchronized (this.c) {
            a = super.a(t);
        }
        return a;
    }

    @Override // s0.h.i.c, s0.h.i.d
    public T b() {
        T t;
        synchronized (this.c) {
            t = (T) super.b();
        }
        return t;
    }
}
