package n0.a.a.a.u0.a.o;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import n0.a.a.a.u0.a.k;
import n0.a.a.a.u0.a.o.b;
import n0.a.a.a.u0.b.e;
import n0.a.a.a.u0.b.w;
import n0.a.a.a.u0.b.y;
import n0.a.a.a.u0.f.d;
import n0.a.a.a.u0.l.j;
import n0.d0.g;
import n0.v.n;
import n0.z.c.f;
import n0.z.c.i;

public final class a implements n0.a.a.a.u0.b.b1.b {
    public static final C0121a c = new C0121a(null);
    public final j a;
    public final w b;

    /* renamed from: n0.a.a.a.u0.a.o.a$a  reason: collision with other inner class name */
    public static final class C0121a {
        public C0121a(f fVar) {
        }

        public final b a(String str, n0.a.a.a.u0.f.b bVar) {
            boolean z;
            b.EnumC0122b bVar2;
            Integer num;
            Objects.requireNonNull(b.EnumC0122b.m);
            if (bVar == null) {
                i.f("packageFqName");
                throw null;
            } else if (str != null) {
                b.EnumC0122b[] values = b.EnumC0122b.values();
                int i = 0;
                int i2 = 0;
                while (true) {
                    z = true;
                    if (i2 >= 4) {
                        bVar2 = null;
                        break;
                    }
                    bVar2 = values[i2];
                    if (i.a(bVar2.f, bVar) && g.C(str, bVar2.g, false)) {
                        break;
                    }
                    i2++;
                }
                if (bVar2 != null) {
                    String substring = str.substring(bVar2.g.length());
                    i.b(substring, "(this as java.lang.String).substring(startIndex)");
                    if (substring.length() != 0) {
                        z = false;
                    }
                    if (!z) {
                        int length = substring.length();
                        int i3 = 0;
                        while (true) {
                            if (i < length) {
                                int charAt = substring.charAt(i) - '0';
                                if (charAt < 0 || 9 < charAt) {
                                    break;
                                }
                                i3 = (i3 * 10) + charAt;
                                i++;
                            } else {
                                num = Integer.valueOf(i3);
                                break;
                            }
                        }
                    }
                    num = null;
                    if (num != null) {
                        return new b(bVar2, num.intValue());
                    }
                }
                return null;
            } else {
                i.f("className");
                throw null;
            }
        }
    }

    public static final class b {
        public final b.EnumC0122b a;
        public final int b;

        public b(b.EnumC0122b bVar, int i) {
            if (bVar != null) {
                this.a = bVar;
                this.b = i;
                return;
            }
            i.f("kind");
            throw null;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return i.a(this.a, bVar.a) && this.b == bVar.b;
        }

        public int hashCode() {
            b.EnumC0122b bVar = this.a;
            return ((bVar != null ? bVar.hashCode() : 0) * 31) + this.b;
        }

        public String toString() {
            StringBuilder s = m0.b.a.a.a.s("KindWithArity(kind=");
            s.append(this.a);
            s.append(", arity=");
            return m0.b.a.a.a.k(s, this.b, ")");
        }
    }

    public a(j jVar, w wVar) {
        if (jVar == null) {
            i.f("storageManager");
            throw null;
        } else if (wVar != null) {
            this.a = jVar;
            this.b = wVar;
        } else {
            i.f("module");
            throw null;
        }
    }

    @Override // n0.a.a.a.u0.b.b1.b
    public Collection<e> a(n0.a.a.a.u0.f.b bVar) {
        if (bVar != null) {
            return n.f;
        }
        i.f("packageFqName");
        throw null;
    }

    @Override // n0.a.a.a.u0.b.b1.b
    public boolean b(n0.a.a.a.u0.f.b bVar, d dVar) {
        if (bVar != null) {
            String j = dVar.j();
            i.b(j, "name.asString()");
            if ((g.C(j, "Function", false) || g.C(j, k.d, false) || g.C(j, "SuspendFunction", false) || g.C(j, k.e, false)) && c.a(j, bVar) != null) {
                return true;
            }
            return false;
        }
        i.f("packageFqName");
        throw null;
    }

    @Override // n0.a.a.a.u0.b.b1.b
    public e c(n0.a.a.a.u0.f.a aVar) {
        if (aVar != null) {
            if (!aVar.c && !aVar.k()) {
                String b2 = aVar.i().b();
                i.b(b2, "classId.relativeClassName.asString()");
                if (!g.c(b2, "Function", false, 2)) {
                    return null;
                }
                n0.a.a.a.u0.f.b h = aVar.h();
                i.b(h, "classId.packageFqName");
                b a2 = c.a(b2, h);
                if (a2 != null) {
                    b.EnumC0122b bVar = a2.a;
                    int i = a2.b;
                    List<y> c0 = this.b.n0(h).c0();
                    ArrayList arrayList = new ArrayList();
                    for (T t : c0) {
                        if (t instanceof n0.a.a.a.u0.a.b) {
                            arrayList.add(t);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        if (next instanceof n0.a.a.a.u0.a.e) {
                            arrayList2.add(next);
                        }
                    }
                    y yVar = (n0.a.a.a.u0.a.e) n0.v.f.q(arrayList2);
                    if (yVar == null) {
                        yVar = (n0.a.a.a.u0.a.b) n0.v.f.o(arrayList);
                    }
                    return new b(this.a, yVar, bVar, i);
                }
            }
            return null;
        }
        i.f("classId");
        throw null;
    }
}
