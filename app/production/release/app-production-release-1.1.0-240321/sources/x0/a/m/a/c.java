package x0.a.m.a;

import x0.a.m.c.a;

public enum c implements a<Object> {
    INSTANCE,
    NEVER;

    public void clear() {
    }

    @Override // x0.a.j.b
    public void f() {
    }

    public boolean isEmpty() {
        return true;
    }

    public boolean j(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public Object l() {
        return null;
    }

    @Override // x0.a.m.c.a
    public int m(int i) {
        return i & 2;
    }
}
