package c1.a.c.h;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import o0.b.a.a.a;
import p0.z.c.i;

public final class e {
    public final Map<String, Object> a;

    public e() {
        this(null, 1);
    }

    public e(Map map, int i) {
        ConcurrentHashMap concurrentHashMap = (i & 1) != 0 ? new ConcurrentHashMap() : null;
        if (concurrentHashMap != null) {
            this.a = concurrentHashMap;
        } else {
            i.f("data");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof e) && i.a(this.a, ((e) obj).a);
        }
        return true;
    }

    public int hashCode() {
        Map<String, Object> map = this.a;
        if (map != null) {
            return map.hashCode();
        }
        return 0;
    }

    public String toString() {
        StringBuilder s = a.s("Properties(data=");
        s.append(this.a);
        s.append(")");
        return s.toString();
    }
}
