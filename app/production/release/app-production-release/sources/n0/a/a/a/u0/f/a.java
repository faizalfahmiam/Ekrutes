package n0.a.a.a.u0.f;

import com.karumi.dexter.BuildConfig;
import n0.d0.g;
import n0.z.c.i;

public final class a {
    public final b a;
    public final b b;
    public final boolean c;

    public a(b bVar, b bVar2, boolean z) {
        if (bVar != null) {
            this.a = bVar;
            this.b = bVar2;
            this.c = z;
            return;
        }
        a(1);
        throw null;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public a(b bVar, d dVar) {
        this(bVar, b.j(dVar), false);
        if (bVar == null) {
            a(3);
            throw null;
        } else if (dVar != null) {
        } else {
            a(4);
            throw null;
        }
    }

    public static /* synthetic */ void a(int i) {
        String str = (i == 5 || i == 6 || i == 7 || i == 9 || i == 13 || i == 14) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[((i == 5 || i == 6 || i == 7 || i == 9 || i == 13 || i == 14) ? 2 : 3)];
        switch (i) {
            case 1:
            case 3:
                objArr[0] = "packageFqName";
                break;
            case 2:
                objArr[0] = "relativeClassName";
                break;
            case 4:
                objArr[0] = "topLevelName";
                break;
            case 5:
            case 6:
            case 7:
            case 9:
            case 13:
            case 14:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/name/ClassId";
                break;
            case 8:
                objArr[0] = "name";
                break;
            case 10:
                objArr[0] = "segment";
                break;
            case 11:
            case 12:
                objArr[0] = "string";
                break;
            default:
                objArr[0] = "topLevelFqName";
                break;
        }
        if (i == 5) {
            objArr[1] = "getPackageFqName";
        } else if (i == 6) {
            objArr[1] = "getRelativeClassName";
        } else if (i == 7) {
            objArr[1] = "getShortClassName";
        } else if (i == 9) {
            objArr[1] = "asSingleFqName";
        } else if (i == 13 || i == 14) {
            objArr[1] = "asString";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/name/ClassId";
        }
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
                objArr[2] = "<init>";
                break;
            case 5:
            case 6:
            case 7:
            case 9:
            case 13:
            case 14:
                break;
            case 8:
                objArr[2] = "createNestedClassId";
                break;
            case 10:
                objArr[2] = "startsWith";
                break;
            case 11:
            case 12:
                objArr[2] = "fromString";
                break;
            default:
                objArr[2] = "topLevel";
                break;
        }
        String format = String.format(str, objArr);
        if (i == 5 || i == 6 || i == 7 || i == 9 || i == 13 || i == 14) {
            throw new IllegalStateException(format);
        }
        throw new IllegalArgumentException(format);
    }

    public static a e(String str) {
        return f(str, false);
    }

    public static a f(String str, boolean z) {
        String str2;
        if (str == null) {
            a(12);
            throw null;
        } else if (str != null) {
            int o = g.o(str, '/', 0, false, 6);
            if (o == -1) {
                str2 = BuildConfig.FLAVOR;
            } else {
                str2 = str.substring(0, o);
                i.b(str2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            }
            return new a(new b(str2.replace('/', '.')), new b(g.F(str, '/', str)), z);
        } else {
            i.f("$this$substringBeforeLast");
            throw null;
        }
    }

    public static a l(b bVar) {
        if (bVar != null) {
            return new a(bVar.e(), bVar.f());
        }
        a(0);
        throw null;
    }

    public b b() {
        if (this.a.d()) {
            b bVar = this.b;
            if (bVar != null) {
                return bVar;
            }
            a(9);
            throw null;
        }
        return new b(this.a.b() + "." + this.b.b());
    }

    public String c() {
        if (this.a.d()) {
            String b2 = this.b.b();
            if (b2 != null) {
                return b2;
            }
            a(13);
            throw null;
        }
        String str = this.a.b().replace('.', '/') + "/" + this.b.b();
        if (str != null) {
            return str;
        }
        a(14);
        throw null;
    }

    public a d(d dVar) {
        if (dVar != null) {
            return new a(h(), this.b.c(dVar), this.c);
        }
        a(8);
        throw null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return this.a.equals(aVar.a) && this.b.equals(aVar.b) && this.c == aVar.c;
    }

    public a g() {
        b e = this.b.e();
        if (e.d()) {
            return null;
        }
        return new a(h(), e, this.c);
    }

    public b h() {
        b bVar = this.a;
        if (bVar != null) {
            return bVar;
        }
        a(5);
        throw null;
    }

    public int hashCode() {
        int hashCode = this.b.hashCode();
        return Boolean.valueOf(this.c).hashCode() + ((hashCode + (this.a.hashCode() * 31)) * 31);
    }

    public b i() {
        b bVar = this.b;
        if (bVar != null) {
            return bVar;
        }
        a(6);
        throw null;
    }

    public d j() {
        d f = this.b.f();
        if (f != null) {
            return f;
        }
        a(7);
        throw null;
    }

    public boolean k() {
        return !this.b.e().d();
    }

    public String toString() {
        if (!this.a.d()) {
            return c();
        }
        StringBuilder s = m0.b.a.a.a.s("/");
        s.append(c());
        return s.toString();
    }
}
