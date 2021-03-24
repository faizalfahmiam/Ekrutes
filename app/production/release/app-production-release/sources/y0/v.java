package y0;

import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import n0.b0.d;
import n0.d0.g;
import n0.l;
import n0.q;
import n0.z.c.f;
import n0.z.c.i;
import y0.l0.c;

public final class v implements Iterable<l<? extends String, ? extends String>>, n0.z.c.y.a {
    public static final b g = new b(null);
    public final String[] f;

    public static final class a {
        public final List<String> a = new ArrayList(20);

        public final a a(String str, String str2) {
            if (str == null) {
                i.f("name");
                throw null;
            } else if (str2 != null) {
                b bVar = v.g;
                bVar.a(str);
                bVar.b(str2, str);
                c(str, str2);
                return this;
            } else {
                i.f("value");
                throw null;
            }
        }

        public final a b(String str) {
            int k = g.k(str, ':', 1, false, 4);
            if (k != -1) {
                String substring = str.substring(0, k);
                i.b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                String substring2 = str.substring(k + 1);
                i.b(substring2, "(this as java.lang.String).substring(startIndex)");
                c(substring, substring2);
            } else {
                if (str.charAt(0) == ':') {
                    str = str.substring(1);
                    i.b(str, "(this as java.lang.String).substring(startIndex)");
                }
                c(BuildConfig.FLAVOR, str);
            }
            return this;
        }

        public final a c(String str, String str2) {
            if (str == null) {
                i.f("name");
                throw null;
            } else if (str2 != null) {
                this.a.add(str);
                this.a.add(g.J(str2).toString());
                return this;
            } else {
                i.f("value");
                throw null;
            }
        }

        public final v d() {
            Object[] array = this.a.toArray(new String[0]);
            if (array != null) {
                return new v((String[]) array, null);
            }
            throw new q("null cannot be cast to non-null type kotlin.Array<T>");
        }

        public final String e(String str) {
            if (str != null) {
                n0.b0.a c = d.c(d.b(this.a.size() - 2, 0), 2);
                int i = c.f;
                int i2 = c.g;
                int i3 = c.h;
                if (i3 < 0 ? i >= i2 : i <= i2) {
                    while (!g.e(str, this.a.get(i), true)) {
                        if (i != i2) {
                            i += i3;
                        }
                    }
                    return this.a.get(i + 1);
                }
                return null;
            }
            i.f("name");
            throw null;
        }

        public final a f(String str) {
            if (str != null) {
                int i = 0;
                while (i < this.a.size()) {
                    if (g.e(str, this.a.get(i), true)) {
                        this.a.remove(i);
                        this.a.remove(i);
                        i -= 2;
                    }
                    i += 2;
                }
                return this;
            }
            i.f("name");
            throw null;
        }

        public final a g(String str, String str2) {
            b bVar = v.g;
            bVar.a(str);
            bVar.b(str2, str);
            f(str);
            c(str, str2);
            return this;
        }
    }

    public static final class b {
        public b(f fVar) {
        }

        public final void a(String str) {
            if (str.length() > 0) {
                int length = str.length();
                for (int i = 0; i < length; i++) {
                    char charAt = str.charAt(i);
                    if (!('!' <= charAt && '~' >= charAt)) {
                        throw new IllegalArgumentException(c.i("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(charAt), Integer.valueOf(i), str).toString());
                    }
                }
                return;
            }
            throw new IllegalArgumentException("name is empty".toString());
        }

        public final void b(String str, String str2) {
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char charAt = str.charAt(i);
                if (!(charAt == '\t' || (' ' <= charAt && '~' >= charAt))) {
                    throw new IllegalArgumentException(c.i("Unexpected char %#04x at %d in %s value: %s", Integer.valueOf(charAt), Integer.valueOf(i), str2, str).toString());
                }
            }
        }

        public final v c(String... strArr) {
            if (strArr != null) {
                if (strArr.length % 2 == 0) {
                    Object clone = strArr.clone();
                    if (clone != null) {
                        String[] strArr2 = (String[]) clone;
                        int length = strArr2.length;
                        for (int i = 0; i < length; i++) {
                            if (strArr2[i] != null) {
                                String str = strArr2[i];
                                if (str != null) {
                                    strArr2[i] = g.J(str).toString();
                                } else {
                                    throw new q("null cannot be cast to non-null type kotlin.CharSequence");
                                }
                            } else {
                                throw new IllegalArgumentException("Headers cannot be null".toString());
                            }
                        }
                        n0.b0.a c = d.c(d.d(0, strArr2.length), 2);
                        int i2 = c.f;
                        int i3 = c.g;
                        int i4 = c.h;
                        if (i4 < 0 ? i2 >= i3 : i2 <= i3) {
                            while (true) {
                                String str2 = strArr2[i2];
                                String str3 = strArr2[i2 + 1];
                                a(str2);
                                b(str3, str2);
                                if (i2 == i3) {
                                    break;
                                }
                                i2 += i4;
                            }
                        }
                        return new v(strArr2, null);
                    }
                    throw new q("null cannot be cast to non-null type kotlin.Array<kotlin.String>");
                }
                throw new IllegalArgumentException("Expected alternating header names and values".toString());
            }
            i.f("namesAndValues");
            throw null;
        }
    }

    public v(String[] strArr, f fVar) {
        this.f = strArr;
    }

    public boolean equals(Object obj) {
        return (obj instanceof v) && Arrays.equals(this.f, ((v) obj).f);
    }

    public final String f(String str) {
        if (str != null) {
            String[] strArr = this.f;
            n0.b0.a c = d.c(d.b(strArr.length - 2, 0), 2);
            int i = c.f;
            int i2 = c.g;
            int i3 = c.h;
            if (i3 >= 0) {
                if (i > i2) {
                    return null;
                }
            } else if (i < i2) {
                return null;
            }
            while (!g.e(str, strArr[i], true)) {
                if (i == i2) {
                    return null;
                }
                i += i3;
            }
            return strArr[i + 1];
        }
        i.f("name");
        throw null;
    }

    public final String g(int i) {
        return this.f[i * 2];
    }

    public final a h() {
        a aVar = new a();
        List<String> list = aVar.a;
        String[] strArr = this.f;
        if (list == null) {
            i.f("$this$addAll");
            throw null;
        } else if (strArr != null) {
            list.addAll(n0.v.f.c(strArr));
            return aVar;
        } else {
            i.f("elements");
            throw null;
        }
    }

    public int hashCode() {
        return Arrays.hashCode(this.f);
    }

    public final String i(int i) {
        return this.f[(i * 2) + 1];
    }

    /* Return type fixed from 'java.util.Iterator<n0.l<java.lang.String, java.lang.String>>' to match base method */
    @Override // java.lang.Iterable
    public Iterator<l<? extends String, ? extends String>> iterator() {
        int size = size();
        l[] lVarArr = new l[size];
        for (int i = 0; i < size; i++) {
            lVarArr[i] = new l(g(i), i(i));
        }
        return m0.k.a.a.U1(lVarArr);
    }

    public final List<String> l(String str) {
        ArrayList arrayList = null;
        if (str != null) {
            int size = size();
            for (int i = 0; i < size; i++) {
                if (g.e(str, g(i), true)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList(2);
                    }
                    arrayList.add(i(i));
                }
            }
            if (arrayList == null) {
                return n0.v.l.f;
            }
            List<String> unmodifiableList = Collections.unmodifiableList(arrayList);
            i.b(unmodifiableList, "Collections.unmodifiableList(result)");
            return unmodifiableList;
        }
        i.f("name");
        throw null;
    }

    public final int size() {
        return this.f.length / 2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int size = size();
        for (int i = 0; i < size; i++) {
            sb.append(g(i));
            sb.append(": ");
            sb.append(i(i));
            sb.append("\n");
        }
        String sb2 = sb.toString();
        i.b(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }
}
