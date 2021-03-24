package n0.a.a.a.u0.f;

import m0.b.a.a.a;

public final class d implements Comparable<d> {
    public final String f;
    public final boolean g;

    public d(String str, boolean z) {
        if (str != null) {
            this.f = str;
            this.g = z;
            return;
        }
        f(0);
        throw null;
    }

    public static /* synthetic */ void f(int i) {
        String str = (i == 1 || i == 2) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[((i == 1 || i == 2) ? 2 : 3)];
        if (i == 1 || i == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/name/Name";
        } else {
            objArr[0] = "name";
        }
        if (i == 1) {
            objArr[1] = "asString";
        } else if (i != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/name/Name";
        } else {
            objArr[1] = "getIdentifier";
        }
        switch (i) {
            case 1:
            case 2:
                break;
            case 3:
                objArr[2] = "identifier";
                break;
            case 4:
                objArr[2] = "isValidIdentifier";
                break;
            case 5:
                objArr[2] = "special";
                break;
            case 6:
                objArr[2] = "guessByFirstCharacter";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        if (i == 1 || i == 2) {
            throw new IllegalStateException(format);
        }
        throw new IllegalArgumentException(format);
    }

    public static d m(String str) {
        if (str != null) {
            return str.startsWith("<") ? t(str) : n(str);
        }
        f(6);
        throw null;
    }

    public static d n(String str) {
        if (str != null) {
            return new d(str, false);
        }
        f(3);
        throw null;
    }

    public static boolean p(String str) {
        if (str == null) {
            f(4);
            throw null;
        } else if (str.isEmpty() || str.startsWith("<")) {
            return false;
        } else {
            for (int i = 0; i < str.length(); i++) {
                char charAt = str.charAt(i);
                if (charAt == '.' || charAt == '/' || charAt == '\\') {
                    return false;
                }
            }
            return true;
        }
    }

    public static d t(String str) {
        if (str == null) {
            f(5);
            throw null;
        } else if (str.startsWith("<")) {
            return new d(str, true);
        } else {
            throw new IllegalArgumentException(a.h("special name must start with '<': ", str));
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // java.lang.Comparable
    public int compareTo(d dVar) {
        return this.f.compareTo(dVar.f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.g == dVar.g && this.f.equals(dVar.f);
    }

    public int hashCode() {
        return (this.f.hashCode() * 31) + (this.g ? 1 : 0);
    }

    public String j() {
        String str = this.f;
        if (str != null) {
            return str;
        }
        f(1);
        throw null;
    }

    public String l() {
        if (!this.g) {
            String j = j();
            if (j != null) {
                return j;
            }
            f(2);
            throw null;
        }
        throw new IllegalStateException("not identifier: " + this);
    }

    public String toString() {
        return this.f;
    }
}
