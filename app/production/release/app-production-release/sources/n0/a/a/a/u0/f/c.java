package n0.a.a.a.u0.f;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import n0.z.b.l;
import n0.z.c.i;

public final class c {
    public static final d e = d.t("<root>");
    public static final Pattern f = Pattern.compile("\\.");
    public static final l<String, d> g = new a();
    public final String a;
    public transient b b;
    public transient c c;
    public transient d d;

    public static class a implements l<String, d> {
        @Override // n0.z.b.l
        public d i(String str) {
            return d.m(str);
        }
    }

    public c(String str) {
        if (str != null) {
            this.a = str;
        } else {
            a(2);
            throw null;
        }
    }

    public c(String str, b bVar) {
        if (str != null) {
            this.a = str;
            this.b = bVar;
            return;
        }
        a(0);
        throw null;
    }

    public c(String str, c cVar, d dVar) {
        if (str != null) {
            this.a = str;
            this.c = cVar;
            this.d = dVar;
            return;
        }
        a(3);
        throw null;
    }

    public static /* synthetic */ void a(int i) {
        String str;
        int i2;
        switch (i) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 17:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 9:
            case 15:
            case 16:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 17:
                i2 = 2;
                break;
            case 9:
            case 15:
            case 16:
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        if (i != 1) {
            switch (i) {
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 17:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe";
                    break;
                case 9:
                    objArr[0] = "name";
                    break;
                case 15:
                    objArr[0] = "segment";
                    break;
                case 16:
                    objArr[0] = "shortName";
                    break;
                default:
                    objArr[0] = "fqName";
                    break;
            }
        } else {
            objArr[0] = "safe";
        }
        switch (i) {
            case 4:
                objArr[1] = "asString";
                break;
            case 5:
            case 6:
                objArr[1] = "toSafe";
                break;
            case 7:
            case 8:
                objArr[1] = "parent";
                break;
            case 9:
            case 15:
            case 16:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe";
                break;
            case 10:
            case 11:
                objArr[1] = "shortName";
                break;
            case 12:
            case 13:
                objArr[1] = "shortNameOrSpecial";
                break;
            case 14:
                objArr[1] = "pathSegments";
                break;
            case 17:
                objArr[1] = "toString";
                break;
        }
        switch (i) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 17:
                break;
            case 9:
                objArr[2] = "child";
                break;
            case 15:
                objArr[2] = "startsWith";
                break;
            case 16:
                objArr[2] = "topLevel";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        switch (i) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 17:
                throw new IllegalStateException(format);
            case 9:
            case 15:
            case 16:
            default:
                throw new IllegalArgumentException(format);
        }
    }

    public String b() {
        String str = this.a;
        if (str != null) {
            return str;
        }
        a(4);
        throw null;
    }

    public c c(d dVar) {
        String str;
        if (dVar != null) {
            if (e()) {
                str = dVar.j();
            } else {
                str = this.a + "." + dVar.j();
            }
            return new c(str, this, dVar);
        }
        a(9);
        throw null;
    }

    public final void d() {
        int lastIndexOf = this.a.lastIndexOf(46);
        if (lastIndexOf >= 0) {
            this.d = d.m(this.a.substring(lastIndexOf + 1));
            this.c = new c(this.a.substring(0, lastIndexOf));
            return;
        }
        this.d = d.m(this.a);
        this.c = b.c.i();
    }

    public boolean e() {
        return this.a.isEmpty();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.a.equals(((c) obj).a);
    }

    public boolean f() {
        return this.b != null || b().indexOf(60) < 0;
    }

    public List<d> g() {
        List<d> list;
        if (e()) {
            list = Collections.emptyList();
        } else {
            String[] split = f.split(this.a);
            l<String, d> lVar = g;
            if (split == null) {
                i.f("$this$map");
                throw null;
            } else if (lVar != null) {
                ArrayList arrayList = new ArrayList(split.length);
                for (String str : split) {
                    arrayList.add(lVar.i(str));
                }
                list = arrayList;
            } else {
                i.f("transform");
                throw null;
            }
        }
        if (list != null) {
            return list;
        }
        a(14);
        throw null;
    }

    public d h() {
        d dVar = this.d;
        if (dVar != null) {
            if (dVar != null) {
                return dVar;
            }
            a(10);
            throw null;
        } else if (!e()) {
            d();
            d dVar2 = this.d;
            if (dVar2 != null) {
                return dVar2;
            }
            a(11);
            throw null;
        } else {
            throw new IllegalStateException("root");
        }
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public b i() {
        b bVar = this.b;
        if (bVar == null) {
            b bVar2 = new b(this);
            this.b = bVar2;
            if (bVar2 != null) {
                return bVar2;
            }
            a(6);
            throw null;
        } else if (bVar != null) {
            return bVar;
        } else {
            a(5);
            throw null;
        }
    }

    public String toString() {
        String j = e() ? e.j() : this.a;
        if (j != null) {
            return j;
        }
        a(17);
        throw null;
    }
}
