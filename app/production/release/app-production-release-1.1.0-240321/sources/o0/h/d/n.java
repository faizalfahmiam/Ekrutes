package o0.h.d;

import java.util.EnumMap;
import java.util.Map;

public final class n {
    public final String a;
    public final byte[] b;
    public p[] c;
    public final a d;
    public Map<o, Object> e = null;

    public n(String str, byte[] bArr, int i, p[] pVarArr, a aVar, long j) {
        this.a = str;
        this.b = bArr;
        this.c = pVarArr;
        this.d = aVar;
    }

    public n(String str, byte[] bArr, p[] pVarArr, a aVar) {
        System.currentTimeMillis();
        this.a = str;
        this.b = bArr;
        this.c = pVarArr;
        this.d = aVar;
    }

    public void a(Map<o, Object> map) {
        if (map != null) {
            Map<o, Object> map2 = this.e;
            if (map2 == null) {
                this.e = map;
            } else {
                map2.putAll(map);
            }
        }
    }

    public void b(o oVar, Object obj) {
        if (this.e == null) {
            this.e = new EnumMap(o.class);
        }
        this.e.put(oVar, obj);
    }

    public String toString() {
        return this.a;
    }
}
