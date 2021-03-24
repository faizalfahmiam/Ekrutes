package m0.h.a.b.e.e;

import java.util.Iterator;
import java.util.Map;

public final class m6 implements Iterator<Map.Entry<K, V>> {
    public int f = -1;
    public boolean g;
    public Iterator<Map.Entry<K, V>> h;
    public final /* synthetic */ g6 i;

    public m6(g6 g6Var, i6 i6Var) {
        this.i = g6Var;
    }

    public final Iterator<Map.Entry<K, V>> b() {
        if (this.h == null) {
            this.h = this.i.h.entrySet().iterator();
        }
        return this.h;
    }

    public final boolean hasNext() {
        if (this.f + 1 < this.i.g.size() || (!this.i.h.isEmpty() && b().hasNext())) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        this.g = true;
        int i2 = this.f + 1;
        this.f = i2;
        return (Map.Entry) (i2 < this.i.g.size() ? this.i.g.get(this.f) : b().next());
    }

    public final void remove() {
        if (this.g) {
            this.g = false;
            g6 g6Var = this.i;
            int i2 = g6.l;
            g6Var.h();
            if (this.f < this.i.g.size()) {
                g6 g6Var2 = this.i;
                int i3 = this.f;
                this.f = i3 - 1;
                g6Var2.f(i3);
                return;
            }
            b().remove();
            return;
        }
        throw new IllegalStateException("remove() was called before next()");
    }
}
