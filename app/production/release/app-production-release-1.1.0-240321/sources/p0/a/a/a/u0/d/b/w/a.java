package p0.a.a.a.u0.d.b.w;

import java.util.LinkedHashMap;
import java.util.Map;
import p0.a.a.a.u0.e.a0.b.c;
import p0.a.a.a.u0.e.a0.b.f;
import p0.z.c.i;

public final class a {
    public final EnumC0159a a;
    public final f b;
    public final String[] c;
    public final String[] d;
    public final String[] e;
    public final String f;
    public final int g;

    /* renamed from: p0.a.a.a.u0.d.b.w.a$a  reason: collision with other inner class name */
    public enum EnumC0159a {
        UNKNOWN(0),
        CLASS(1),
        FILE_FACADE(2),
        SYNTHETIC_CLASS(3),
        MULTIFILE_CLASS(4),
        MULTIFILE_CLASS_PART(5);
        
        public static final Map<Integer, EnumC0159a> n;
        public static final C0160a o = new C0160a(null);
        public final int f;

        /* renamed from: p0.a.a.a.u0.d.b.w.a$a$a  reason: collision with other inner class name */
        public static final class C0160a {
            public C0160a(p0.z.c.f fVar) {
            }
        }

        /* access modifiers changed from: public */
        static {
            EnumC0159a[] values = values();
            int h2 = o0.k.a.a.h2(6);
            if (h2 < 16) {
                h2 = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(h2);
            for (EnumC0159a aVar : values) {
                linkedHashMap.put(Integer.valueOf(aVar.f), aVar);
            }
            n = linkedHashMap;
        }

        /* access modifiers changed from: public */
        EnumC0159a(int i) {
            this.f = i;
        }
    }

    public a(EnumC0159a aVar, f fVar, c cVar, String[] strArr, String[] strArr2, String[] strArr3, String str, int i, String str2) {
        if (aVar == null) {
            i.f("kind");
            throw null;
        } else if (cVar != null) {
            this.a = aVar;
            this.b = fVar;
            this.c = strArr;
            this.d = strArr2;
            this.e = strArr3;
            this.f = str;
            this.g = i;
        } else {
            i.f("bytecodeVersion");
            throw null;
        }
    }

    public final String a() {
        String str = this.f;
        if (this.a == EnumC0159a.MULTIFILE_CLASS_PART) {
            return str;
        }
        return null;
    }

    public String toString() {
        return this.a + " version=" + this.b;
    }
}
