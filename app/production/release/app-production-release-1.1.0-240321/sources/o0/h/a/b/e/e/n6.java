package o0.h.a.b.e.e;

import java.util.Map;

public final class n6 implements Comparable<n6>, Map.Entry<K, V> {
    public final K f;
    public V g;
    public final /* synthetic */ g6 h;

    public n6(g6 g6Var, K k, V v) {
        this.h = g6Var;
        this.f = k;
        this.g = v;
    }

    public n6(g6 g6Var, Map.Entry<K, V> entry) {
        V value = entry.getValue();
        this.h = g6Var;
        this.f = entry.getKey();
        this.g = value;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(n6 n6Var) {
        return this.f.compareTo(n6Var.f);
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        K k = this.f;
        Object key = entry.getKey();
        if (k == null ? key == null : k.equals(key)) {
            V v = this.g;
            Object value = entry.getValue();
            if (v == null) {
                z = value == null;
            } else {
                z = v.equals(value);
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.f;
    }

    @Override // java.util.Map.Entry
    public final V getValue() {
        return this.g;
    }

    public final int hashCode() {
        K k = this.f;
        int i = 0;
        int hashCode = k == null ? 0 : k.hashCode();
        V v = this.g;
        if (v != null) {
            i = v.hashCode();
        }
        return hashCode ^ i;
    }

    @Override // java.util.Map.Entry
    public final V setValue(V v) {
        g6 g6Var = this.h;
        int i = g6.l;
        g6Var.h();
        V v2 = this.g;
        this.g = v;
        return v2;
    }

    public final String toString() {
        String valueOf = String.valueOf(this.f);
        String valueOf2 = String.valueOf(this.g);
        StringBuilder sb = new StringBuilder(valueOf2.length() + valueOf.length() + 1);
        sb.append(valueOf);
        sb.append("=");
        sb.append(valueOf2);
        return sb.toString();
    }
}
