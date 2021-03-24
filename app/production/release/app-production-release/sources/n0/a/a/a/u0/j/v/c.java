package n0.a.a.a.u0.j.v;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import m0.b.a.a.a;
import n0.a.a.a.u0.a.i;
import n0.a.a.a.u0.f.b;

public enum c {
    BOOLEAN(i.BOOLEAN, "boolean", "Z", "java.lang.Boolean"),
    CHAR(i.CHAR, "char", "C", "java.lang.Character"),
    BYTE(i.BYTE, "byte", "B", "java.lang.Byte"),
    SHORT(i.SHORT, "short", "S", "java.lang.Short"),
    INT(i.INT, "int", "I", "java.lang.Integer"),
    FLOAT(i.FLOAT, "float", "F", "java.lang.Float"),
    LONG(i.LONG, "long", "J", "java.lang.Long"),
    DOUBLE(i.DOUBLE, "double", "D", "java.lang.Double");
    
    public static final Set<b> r = new HashSet();
    public static final Map<String, c> s = new HashMap();
    public static final Map<i, c> t = new EnumMap(i.class);
    public static final Map<String, c> u = new HashMap();
    public final i f;
    public final String g;
    public final String h;
    public final b i;

    static {
        c[] values = values();
        for (int i2 = 0; i2 < 8; i2++) {
            c cVar = values[i2];
            r.add(cVar.p());
            Map<String, c> map = s;
            String str = cVar.g;
            if (str != null) {
                map.put(str, cVar);
                t.put(cVar.n(), cVar);
                u.put(cVar.m(), cVar);
            } else {
                f(11);
                throw null;
            }
        }
    }

    c(i iVar, String str, String str2, String str3) {
        if (iVar != null) {
            this.f = iVar;
            this.g = str;
            this.h = str2;
            this.i = new b(str3);
            return;
        }
        f(6);
        throw null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0020  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0025  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x002a  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x002f  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0034  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0045 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0066  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x006b  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0070  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0075  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0082  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0015  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static /* synthetic */ void f(int r7) {
        /*
        // Method dump skipped, instructions count: 250
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.u0.j.v.c.f(int):void");
    }

    public static c j(String str) {
        c cVar = s.get(str);
        if (cVar != null) {
            return cVar;
        }
        throw new AssertionError(a.h("Non-primitive type name passed: ", str));
    }

    public static c l(i iVar) {
        c cVar = t.get(iVar);
        if (cVar != null) {
            return cVar;
        }
        f(4);
        throw null;
    }

    public String m() {
        String str = this.h;
        if (str != null) {
            return str;
        }
        f(12);
        throw null;
    }

    public i n() {
        i iVar = this.f;
        if (iVar != null) {
            return iVar;
        }
        f(10);
        throw null;
    }

    public b p() {
        b bVar = this.i;
        if (bVar != null) {
            return bVar;
        }
        f(13);
        throw null;
    }
}
