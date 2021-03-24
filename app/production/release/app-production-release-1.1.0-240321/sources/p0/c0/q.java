package p0.c0;

import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p0.a.a.a.u0.m.o1.c;
import p0.v.f;
import p0.z.b.l;
import p0.z.c.i;
import p0.z.c.j;

public class q extends p {

    public static final class a implements Iterable<T>, p0.z.c.y.a {
        public final /* synthetic */ h f;

        public a(h hVar) {
            this.f = hVar;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return this.f.iterator();
        }
    }

    public static final class b extends j implements l<h<? extends R>, Iterator<? extends R>> {
        public static final b g = new b();

        public b() {
            super(1);
        }

        @Override // p0.z.b.l
        public Object i(Object obj) {
            h hVar = (h) obj;
            if (hVar != null) {
                return hVar.iterator();
            }
            i.f("it");
            throw null;
        }
    }

    public static final <T> Iterable<T> a(h<? extends T> hVar) {
        return new a(hVar);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: p0.c0.h<? extends T> */
    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> h<T> b(h<? extends T> hVar, int i) {
        if (i >= 0) {
            return i == 0 ? hVar : hVar instanceof c ? ((c) hVar).a(i) : new b(hVar, i);
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    public static final <T> h<T> c(h<? extends T> hVar, l<? super T, Boolean> lVar) {
        if (lVar != null) {
            return new e(hVar, true, lVar);
        }
        i.f("predicate");
        throw null;
    }

    public static final <T> h<T> d(h<? extends T> hVar, l<? super T, Boolean> lVar) {
        return new e(hVar, false, lVar);
    }

    public static final <T, R> h<R> e(h<? extends T> hVar, l<? super T, ? extends h<? extends R>> lVar) {
        return new f(hVar, lVar, b.g);
    }

    public static String f(h hVar, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, l lVar, int i2) {
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        int i3 = i2 & 2;
        String str = BuildConfig.FLAVOR;
        String str2 = i3 != 0 ? str : null;
        if ((i2 & 4) == 0) {
            str = null;
        }
        if ((i2 & 8) != 0) {
            i = -1;
        }
        String str3 = (i2 & 16) != 0 ? "..." : null;
        int i4 = i2 & 32;
        if (hVar == null) {
            i.f("$this$joinToString");
            throw null;
        } else if (charSequence == null) {
            i.f("separator");
            throw null;
        } else if (str2 == null) {
            i.f("prefix");
            throw null;
        } else if (str == null) {
            i.f("postfix");
            throw null;
        } else if (str3 != null) {
            StringBuilder sb = new StringBuilder();
            sb.append((CharSequence) str2);
            int i5 = 0;
            for (Object obj : hVar) {
                i5++;
                if (i5 > 1) {
                    sb.append(charSequence);
                }
                if (i >= 0 && i5 > i) {
                    break;
                }
                c.e(sb, obj, null);
            }
            if (i >= 0 && i5 > i) {
                sb.append((CharSequence) str3);
            }
            sb.append((CharSequence) str);
            String sb2 = sb.toString();
            i.b(sb2, "joinTo(StringBuilder(), …ed, transform).toString()");
            return sb2;
        } else {
            i.f("truncated");
            throw null;
        }
    }

    public static final <T, R> h<R> g(h<? extends T> hVar, l<? super T, ? extends R> lVar) {
        if (lVar != null) {
            return new t(hVar, lVar);
        }
        i.f("transform");
        throw null;
    }

    public static final <T, R> h<R> h(h<? extends T> hVar, l<? super T, ? extends R> lVar) {
        return d(new t(hVar, lVar), r.g);
    }

    public static final <T> h<T> i(h<? extends T> hVar, T t) {
        return c.A(c.g0(hVar, c.g0(t)));
    }

    public static final <T> List<T> j(h<? extends T> hVar) {
        return f.G(k(hVar));
    }

    public static final <T> List<T> k(h<? extends T> hVar) {
        ArrayList arrayList = new ArrayList();
        Iterator<? extends T> it = hVar.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
