package d1;

import a1.e0;
import a1.v;
import a1.z;
import d1.a;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.Objects;
import javax.annotation.Nullable;

public abstract class w<T> {

    public static final class a<T> extends w<T> {
        public final Method a;
        public final int b;
        public final j<T, e0> c;

        public a(Method method, int i, j<T, e0> jVar) {
            this.a = method;
            this.b = i;
            this.c = jVar;
        }

        @Override // d1.w
        public void a(y yVar, @Nullable T t) {
            if (t != null) {
                try {
                    yVar.k = this.c.a(t);
                } catch (IOException e) {
                    Method method = this.a;
                    int i = this.b;
                    throw g0.m(method, e, i, "Unable to convert " + ((Object) t) + " to RequestBody", new Object[0]);
                }
            } else {
                throw g0.l(this.a, this.b, "Body parameter value must not be null.", new Object[0]);
            }
        }
    }

    public static final class b<T> extends w<T> {
        public final String a;
        public final j<T, String> b;
        public final boolean c;

        public b(String str, j<T, String> jVar, boolean z) {
            Objects.requireNonNull(str, "name == null");
            this.a = str;
            this.b = jVar;
            this.c = z;
        }

        @Override // d1.w
        public void a(y yVar, @Nullable T t) {
            String a2;
            if (t != null && (a2 = this.b.a(t)) != null) {
                yVar.a(this.a, a2, this.c);
            }
        }
    }

    public static final class c<T> extends w<Map<String, T>> {
        public final Method a;
        public final int b;
        public final boolean c;

        public c(Method method, int i, j<T, String> jVar, boolean z) {
            this.a = method;
            this.b = i;
            this.c = z;
        }

        @Override // d1.w
        public void a(y yVar, @Nullable Object obj) {
            Map map = (Map) obj;
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    if (str != null) {
                        Object value = entry.getValue();
                        if (value != null) {
                            String obj2 = value.toString();
                            if (obj2 != null) {
                                yVar.a(str, obj2, this.c);
                            } else {
                                Method method = this.a;
                                int i = this.b;
                                throw g0.l(method, i, "Field map value '" + value + "' converted to null by " + a.d.class.getName() + " for key '" + str + "'.", new Object[0]);
                            }
                        } else {
                            throw g0.l(this.a, this.b, o0.b.a.a.a.i("Field map contained null value for key '", str, "'."), new Object[0]);
                        }
                    } else {
                        throw g0.l(this.a, this.b, "Field map contained null key.", new Object[0]);
                    }
                }
                return;
            }
            throw g0.l(this.a, this.b, "Field map was null.", new Object[0]);
        }
    }

    public static final class d<T> extends w<T> {
        public final String a;
        public final j<T, String> b;

        public d(String str, j<T, String> jVar) {
            Objects.requireNonNull(str, "name == null");
            this.a = str;
            this.b = jVar;
        }

        @Override // d1.w
        public void a(y yVar, @Nullable T t) {
            String a2;
            if (t != null && (a2 = this.b.a(t)) != null) {
                yVar.b(this.a, a2);
            }
        }
    }

    public static final class e<T> extends w<Map<String, T>> {
        public final Method a;
        public final int b;

        public e(Method method, int i, j<T, String> jVar) {
            this.a = method;
            this.b = i;
        }

        @Override // d1.w
        public void a(y yVar, @Nullable Object obj) {
            Map map = (Map) obj;
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    if (str != null) {
                        Object value = entry.getValue();
                        if (value != null) {
                            yVar.b(str, value.toString());
                        } else {
                            throw g0.l(this.a, this.b, o0.b.a.a.a.i("Header map contained null value for key '", str, "'."), new Object[0]);
                        }
                    } else {
                        throw g0.l(this.a, this.b, "Header map contained null key.", new Object[0]);
                    }
                }
                return;
            }
            throw g0.l(this.a, this.b, "Header map was null.", new Object[0]);
        }
    }

    public static final class f extends w<v> {
        public final Method a;
        public final int b;

        public f(Method method, int i) {
            this.a = method;
            this.b = i;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [d1.y, java.lang.Object] */
        @Override // d1.w
        public void a(y yVar, @Nullable v vVar) {
            v vVar2 = vVar;
            if (vVar2 != null) {
                v.a aVar = yVar.f;
                Objects.requireNonNull(aVar);
                int size = vVar2.size();
                for (int i = 0; i < size; i++) {
                    aVar.c(vVar2.g(i), vVar2.i(i));
                }
                return;
            }
            throw g0.l(this.a, this.b, "Headers parameter must not be null.", new Object[0]);
        }
    }

    public static final class g<T> extends w<T> {
        public final Method a;
        public final int b;
        public final v c;
        public final j<T, e0> d;

        public g(Method method, int i, v vVar, j<T, e0> jVar) {
            this.a = method;
            this.b = i;
            this.c = vVar;
            this.d = jVar;
        }

        @Override // d1.w
        public void a(y yVar, @Nullable T t) {
            if (t != null) {
                try {
                    yVar.c(this.c, this.d.a(t));
                } catch (IOException e) {
                    Method method = this.a;
                    int i = this.b;
                    throw g0.l(method, i, "Unable to convert " + ((Object) t) + " to RequestBody", e);
                }
            }
        }
    }

    public static final class h<T> extends w<Map<String, T>> {
        public final Method a;
        public final int b;
        public final j<T, e0> c;
        public final String d;

        public h(Method method, int i, j<T, e0> jVar, String str) {
            this.a = method;
            this.b = i;
            this.c = jVar;
            this.d = str;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r3v3, resolved type: d1.j<T, a1.e0> */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // d1.w
        public void a(y yVar, @Nullable Object obj) {
            Map map = (Map) obj;
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    if (str != null) {
                        Object value = entry.getValue();
                        if (value != null) {
                            yVar.c(v.g.c("Content-Disposition", o0.b.a.a.a.i("form-data; name=\"", str, "\""), "Content-Transfer-Encoding", this.d), (e0) this.c.a(value));
                        } else {
                            throw g0.l(this.a, this.b, o0.b.a.a.a.i("Part map contained null value for key '", str, "'."), new Object[0]);
                        }
                    } else {
                        throw g0.l(this.a, this.b, "Part map contained null key.", new Object[0]);
                    }
                }
                return;
            }
            throw g0.l(this.a, this.b, "Part map was null.", new Object[0]);
        }
    }

    public static final class i<T> extends w<T> {
        public final Method a;
        public final int b;
        public final String c;
        public final j<T, String> d;
        public final boolean e;

        public i(Method method, int i, String str, j<T, String> jVar, boolean z) {
            this.a = method;
            this.b = i;
            Objects.requireNonNull(str, "name == null");
            this.c = str;
            this.d = jVar;
            this.e = z;
        }

        @Override // d1.w
        public void a(y yVar, @Nullable T t) {
            String str;
            int i;
            int i2;
            if (t != null) {
                String str2 = this.c;
                String a2 = this.d.a(t);
                boolean z = this.e;
                if (yVar.c != null) {
                    int length = a2.length();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            str = a2;
                            break;
                        }
                        int codePointAt = a2.codePointAt(i3);
                        i = 47;
                        i2 = -1;
                        if (codePointAt < 32 || codePointAt >= 127 || " \"<>^`{}|\\?#".indexOf(codePointAt) != -1 || (!z && (codePointAt == 47 || codePointAt == 37))) {
                            b1.f fVar = new b1.f();
                            fVar.r0(a2, 0, i3);
                            b1.f fVar2 = null;
                        } else {
                            i3 += Character.charCount(codePointAt);
                        }
                    }
                    b1.f fVar3 = new b1.f();
                    fVar3.r0(a2, 0, i3);
                    b1.f fVar22 = null;
                    while (i3 < length) {
                        int codePointAt2 = a2.codePointAt(i3);
                        if (!z || !(codePointAt2 == 9 || codePointAt2 == 10 || codePointAt2 == 12 || codePointAt2 == 13)) {
                            if (codePointAt2 < 32 || codePointAt2 >= 127 || " \"<>^`{}|\\?#".indexOf(codePointAt2) != i2 || (!z && (codePointAt2 == i || codePointAt2 == 37))) {
                                if (fVar22 == null) {
                                    fVar22 = new b1.f();
                                }
                                fVar22.s0(codePointAt2);
                                while (!fVar22.x()) {
                                    int readByte = fVar22.readByte() & 255;
                                    fVar3.l0(37);
                                    char[] cArr = y.l;
                                    fVar3.l0(cArr[(readByte >> 4) & 15]);
                                    fVar3.l0(cArr[readByte & 15]);
                                }
                            } else {
                                fVar3.s0(codePointAt2);
                            }
                        }
                        i3 += Character.charCount(codePointAt2);
                        i = 47;
                        i2 = -1;
                    }
                    str = fVar3.f0();
                    String str3 = yVar.c;
                    String replace = str3.replace("{" + str2 + "}", str);
                    if (!y.m.matcher(replace).matches()) {
                        yVar.c = replace;
                        return;
                    }
                    throw new IllegalArgumentException(o0.b.a.a.a.h("@Path parameters shouldn't perform path traversal ('.' or '..'): ", a2));
                }
                throw new AssertionError();
            }
            throw g0.l(this.a, this.b, o0.b.a.a.a.l(o0.b.a.a.a.s("Path parameter \""), this.c, "\" value must not be null."), new Object[0]);
        }
    }

    public static final class j<T> extends w<T> {
        public final String a;
        public final j<T, String> b;
        public final boolean c;

        public j(String str, j<T, String> jVar, boolean z) {
            Objects.requireNonNull(str, "name == null");
            this.a = str;
            this.b = jVar;
            this.c = z;
        }

        @Override // d1.w
        public void a(y yVar, @Nullable T t) {
            String a2;
            if (t != null && (a2 = this.b.a(t)) != null) {
                yVar.d(this.a, a2, this.c);
            }
        }
    }

    public static final class k<T> extends w<Map<String, T>> {
        public final Method a;
        public final int b;
        public final boolean c;

        public k(Method method, int i, j<T, String> jVar, boolean z) {
            this.a = method;
            this.b = i;
            this.c = z;
        }

        @Override // d1.w
        public void a(y yVar, @Nullable Object obj) {
            Map map = (Map) obj;
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    if (str != null) {
                        Object value = entry.getValue();
                        if (value != null) {
                            String obj2 = value.toString();
                            if (obj2 != null) {
                                yVar.d(str, obj2, this.c);
                            } else {
                                Method method = this.a;
                                int i = this.b;
                                throw g0.l(method, i, "Query map value '" + value + "' converted to null by " + a.d.class.getName() + " for key '" + str + "'.", new Object[0]);
                            }
                        } else {
                            throw g0.l(this.a, this.b, o0.b.a.a.a.i("Query map contained null value for key '", str, "'."), new Object[0]);
                        }
                    } else {
                        throw g0.l(this.a, this.b, "Query map contained null key.", new Object[0]);
                    }
                }
                return;
            }
            throw g0.l(this.a, this.b, "Query map was null", new Object[0]);
        }
    }

    public static final class l<T> extends w<T> {
        public final boolean a;

        public l(j<T, String> jVar, boolean z) {
            this.a = z;
        }

        @Override // d1.w
        public void a(y yVar, @Nullable T t) {
            if (t != null) {
                yVar.d(t.toString(), null, this.a);
            }
        }
    }

    public static final class m extends w<z.c> {
        public static final m a = new m();

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [d1.y, java.lang.Object] */
        @Override // d1.w
        public void a(y yVar, @Nullable z.c cVar) {
            z.c cVar2 = cVar;
            if (cVar2 != null) {
                yVar.i.a(cVar2);
            }
        }
    }

    public static final class n extends w<Object> {
        public final Method a;
        public final int b;

        public n(Method method, int i) {
            this.a = method;
            this.b = i;
        }

        @Override // d1.w
        public void a(y yVar, @Nullable Object obj) {
            if (obj != null) {
                Objects.requireNonNull(yVar);
                yVar.c = obj.toString();
                return;
            }
            throw g0.l(this.a, this.b, "@Url parameter is null.", new Object[0]);
        }
    }

    public static final class o<T> extends w<T> {
        public final Class<T> a;

        public o(Class<T> cls) {
            this.a = cls;
        }

        @Override // d1.w
        public void a(y yVar, @Nullable T t) {
            yVar.e.g(this.a, t);
        }
    }

    public abstract void a(y yVar, @Nullable T t);
}
