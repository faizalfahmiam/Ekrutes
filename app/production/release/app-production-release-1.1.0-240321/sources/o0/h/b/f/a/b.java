package o0.h.b.f.a;

import android.os.Bundle;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import o0.h.b.f.a.a;
import o0.h.b.f.a.c.d;
import o0.h.b.f.a.c.f;

public class b implements a {
    public static volatile a c;
    public final o0.h.a.b.f.a.a a;
    public final Map<String, Object> b = new ConcurrentHashMap();

    public class a implements a.AbstractC0087a {
        public a(b bVar, String str) {
        }
    }

    public b(o0.h.a.b.f.a.a aVar) {
        Objects.requireNonNull(aVar, "null reference");
        this.a = aVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x002f, code lost:
        if (r9.equals("fiam") == false) goto L_0x0063;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0060, code lost:
        if (r9.equals("frc") == false) goto L_0x0063;
     */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0066 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0067  */
    @Override // o0.h.b.f.a.a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(java.lang.String r9, java.lang.String r10, java.lang.Object r11) {
        /*
        // Method dump skipped, instructions count: 127
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.b.f.a.b.a(java.lang.String, java.lang.String, java.lang.Object):void");
    }

    @Override // o0.h.b.f.a.a
    public a.AbstractC0087a b(String str, a.b bVar) {
        Objects.requireNonNull(bVar, "null reference");
        if (!o0.h.b.f.a.c.a.a(str)) {
            return null;
        }
        if (!str.isEmpty() && this.b.containsKey(str) && this.b.get(str) != null) {
            return null;
        }
        o0.h.a.b.f.a.a aVar = this.a;
        Object dVar = "fiam".equals(str) ? new d(aVar, bVar) : ("crash".equals(str) || "clx".equals(str)) ? new f(aVar, bVar) : null;
        if (dVar == null) {
            return null;
        }
        this.b.put(str, dVar);
        return new a(this, str);
    }

    @Override // o0.h.b.f.a.a
    public void c(String str, String str2, Bundle bundle) {
        boolean z;
        String str3;
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (o0.h.b.f.a.c.a.a(str)) {
            boolean z2 = true;
            if (o0.h.b.f.a.c.a.b.contains(str2)) {
                z = false;
            } else {
                Iterator<String> it = o0.h.b.f.a.c.a.d.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (bundle.containsKey(it.next())) {
                            break;
                        }
                    } else {
                        z = true;
                        break;
                    }
                }
                z = false;
            }
            if (z) {
                if ("_cmp".equals(str2)) {
                    if (o0.h.b.f.a.c.a.a(str)) {
                        Iterator<String> it2 = o0.h.b.f.a.c.a.d.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (bundle.containsKey(it2.next())) {
                                    break;
                                }
                            } else {
                                char c2 = 65535;
                                switch (str.hashCode()) {
                                    case 101200:
                                        if (str.equals("fcm")) {
                                            c2 = 0;
                                            break;
                                        }
                                        break;
                                    case 101230:
                                        if (str.equals("fdl")) {
                                            c2 = 1;
                                            break;
                                        }
                                        break;
                                    case 3142703:
                                        if (str.equals("fiam")) {
                                            c2 = 2;
                                            break;
                                        }
                                        break;
                                }
                                switch (c2) {
                                    case 0:
                                        str3 = "fcm_integration";
                                        bundle.putString("_cis", str3);
                                        break;
                                    case 1:
                                        str3 = "fdl_integration";
                                        bundle.putString("_cis", str3);
                                        break;
                                    case 2:
                                        str3 = "fiam_integration";
                                        bundle.putString("_cis", str3);
                                        break;
                                }
                            }
                        }
                    }
                    z2 = false;
                }
                if (z2) {
                    if ("clx".equals(str) && "_ae".equals(str2)) {
                        bundle.putLong("_r", 1);
                    }
                    this.a.a.c(str, str2, bundle);
                }
            }
        }
    }
}
