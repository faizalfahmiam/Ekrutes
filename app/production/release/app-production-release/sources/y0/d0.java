package y0;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import n0.l;
import n0.v.m;
import n0.z.c.i;
import y0.l0.c;
import y0.l0.g.f;
import y0.v;

public final class d0 {
    public e a;
    public final w b;
    public final String c;
    public final v d;
    public final e0 e;
    public final Map<Class<?>, Object> f;

    public static class a {
        public w a;
        public String b;
        public v.a c;
        public e0 d;
        public Map<Class<?>, Object> e;

        public a() {
            this.e = new LinkedHashMap();
            this.b = "GET";
            this.c = new v.a();
        }

        public a(d0 d0Var) {
            LinkedHashMap linkedHashMap;
            if (d0Var != null) {
                this.e = new LinkedHashMap();
                this.a = d0Var.b;
                this.b = d0Var.c;
                this.d = d0Var.e;
                if (d0Var.f.isEmpty()) {
                    linkedHashMap = new LinkedHashMap();
                } else {
                    Map<Class<?>, Object> map = d0Var.f;
                    if (map != null) {
                        linkedHashMap = new LinkedHashMap(map);
                    } else {
                        i.f("$this$toMutableMap");
                        throw null;
                    }
                }
                this.e = linkedHashMap;
                this.c = d0Var.d.h();
                return;
            }
            i.f("request");
            throw null;
        }

        public d0 a() {
            Map map;
            w wVar = this.a;
            if (wVar != null) {
                String str = this.b;
                v d2 = this.c.d();
                e0 e0Var = this.d;
                Map<Class<?>, Object> map2 = this.e;
                byte[] bArr = c.a;
                if (map2 != null) {
                    if (map2.isEmpty()) {
                        map = m.f;
                    } else {
                        map = Collections.unmodifiableMap(new LinkedHashMap(map2));
                        i.b(map, "Collections.unmodifiableMap(LinkedHashMap(this))");
                    }
                    return new d0(wVar, str, d2, e0Var, map);
                }
                i.f("$this$toImmutableMap");
                throw null;
            }
            throw new IllegalStateException("url == null".toString());
        }

        public a b(e eVar) {
            if (eVar != null) {
                String eVar2 = eVar.toString();
                if (eVar2.length() == 0) {
                    f("Cache-Control");
                } else {
                    c("Cache-Control", eVar2);
                }
                return this;
            }
            i.f("cacheControl");
            throw null;
        }

        public a c(String str, String str2) {
            if (str == null) {
                i.f("name");
                throw null;
            } else if (str2 != null) {
                this.c.g(str, str2);
                return this;
            } else {
                i.f("value");
                throw null;
            }
        }

        public a d(v vVar) {
            if (vVar != null) {
                this.c = vVar.h();
                return this;
            }
            i.f("headers");
            throw null;
        }

        public a e(String str, e0 e0Var) {
            if (str != null) {
                boolean z = false;
                if (str.length() > 0) {
                    if (e0Var == null) {
                        if (i.a(str, "POST") || i.a(str, "PUT") || i.a(str, "PATCH") || i.a(str, "PROPPATCH") || i.a(str, "REPORT")) {
                            z = true;
                        }
                        if (!(!z)) {
                            throw new IllegalArgumentException(m0.b.a.a.a.i("method ", str, " must have a request body.").toString());
                        }
                    } else if (!f.a(str)) {
                        throw new IllegalArgumentException(m0.b.a.a.a.i("method ", str, " must not have a request body.").toString());
                    }
                    this.b = str;
                    this.d = e0Var;
                    return this;
                }
                throw new IllegalArgumentException("method.isEmpty() == true".toString());
            }
            i.f("method");
            throw null;
        }

        public a f(String str) {
            this.c.f(str);
            return this;
        }

        public <T> a g(Class<? super T> cls, T t) {
            if (cls != null) {
                if (t == null) {
                    this.e.remove(cls);
                } else {
                    if (this.e.isEmpty()) {
                        this.e = new LinkedHashMap();
                    }
                    Map<Class<?>, Object> map = this.e;
                    Object cast = cls.cast(t);
                    if (cast != null) {
                        map.put(cls, cast);
                    } else {
                        i.e();
                        throw null;
                    }
                }
                return this;
            }
            i.f("type");
            throw null;
        }

        /* JADX WARNING: Removed duplicated region for block: B:10:0x0035  */
        /* JADX WARNING: Removed duplicated region for block: B:12:0x0044  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public y0.d0.a h(java.lang.String r5) {
            /*
                r4 = this;
                r0 = 0
                if (r5 == 0) goto L_0x004a
                java.lang.String r1 = "ws:"
                r2 = 1
                boolean r1 = n0.d0.g.C(r5, r1, r2)
                java.lang.String r3 = "(this as java.lang.String).substring(startIndex)"
                if (r1 == 0) goto L_0x0016
                java.lang.String r1 = "http:"
                java.lang.StringBuilder r1 = m0.b.a.a.a.s(r1)
                r2 = 3
                goto L_0x0025
            L_0x0016:
                java.lang.String r1 = "wss:"
                boolean r1 = n0.d0.g.C(r5, r1, r2)
                if (r1 == 0) goto L_0x0033
                java.lang.String r1 = "https:"
                java.lang.StringBuilder r1 = m0.b.a.a.a.s(r1)
                r2 = 4
            L_0x0025:
                java.lang.String r5 = r5.substring(r2)
                n0.z.c.i.b(r5, r3)
                r1.append(r5)
                java.lang.String r5 = r1.toString()
            L_0x0033:
                if (r5 == 0) goto L_0x0044
                y0.w$a r1 = new y0.w$a
                r1.<init>()
                r1.e(r0, r5)
                y0.w r5 = r1.b()
                r4.a = r5
                return r4
            L_0x0044:
                java.lang.String r5 = "$this$toHttpUrl"
                n0.z.c.i.f(r5)
                throw r0
            L_0x004a:
                java.lang.String r5 = "url"
                n0.z.c.i.f(r5)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: y0.d0.a.h(java.lang.String):y0.d0$a");
        }

        public a i(w wVar) {
            if (wVar != null) {
                this.a = wVar;
                return this;
            }
            i.f("url");
            throw null;
        }
    }

    public d0(w wVar, String str, v vVar, e0 e0Var, Map<Class<?>, ? extends Object> map) {
        if (str != null) {
            this.b = wVar;
            this.c = str;
            this.d = vVar;
            this.e = e0Var;
            this.f = map;
            return;
        }
        i.f("method");
        throw null;
    }

    public final e a() {
        e eVar = this.a;
        if (eVar != null) {
            return eVar;
        }
        e b2 = e.o.b(this.d);
        this.a = b2;
        return b2;
    }

    public final String b(String str) {
        return this.d.f(str);
    }

    public String toString() {
        StringBuilder s = m0.b.a.a.a.s("Request{method=");
        s.append(this.c);
        s.append(", url=");
        s.append(this.b);
        if (this.d.size() != 0) {
            s.append(", headers=[");
            int i = 0;
            for (Object obj : this.d) {
                int i2 = i + 1;
                if (i >= 0) {
                    l lVar = (l) obj;
                    A a2 = lVar.f;
                    B b2 = lVar.g;
                    if (i > 0) {
                        s.append(", ");
                    }
                    s.append((String) a2);
                    s.append(':');
                    s.append((String) b2);
                    i = i2;
                } else {
                    n0.v.f.T();
                    throw null;
                }
            }
            s.append(']');
        }
        if (!this.f.isEmpty()) {
            s.append(", tags=");
            s.append(this.f);
        }
        s.append('}');
        String sb = s.toString();
        i.b(sb, "StringBuilder().apply(builderAction).toString()");
        return sb;
    }
}
