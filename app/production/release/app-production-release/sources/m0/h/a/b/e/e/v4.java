package m0.h.a.b.e.e;

import java.util.Map;

public final class v4<K> implements Map.Entry<K, Object> {
    public Map.Entry<K, t4> f;

    public v4(Map.Entry entry, s4 s4Var) {
        this.f = entry;
    }

    @Override // java.util.Map.Entry
    public final K getKey() {
        return this.f.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.f.getValue() == null) {
            return null;
        }
        int i = t4.c;
        throw new NoSuchMethodError();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj instanceof o5) {
            t4 value = this.f.getValue();
            o5 o5Var = value.a;
            value.b = null;
            value.a = (o5) obj;
            return o5Var;
        }
        throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
    }
}
