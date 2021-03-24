package n0.a.a.a;

import java.io.ByteArrayInputStream;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Objects;
import n0.a.a.a.u0.b.l0;
import n0.a.a.a.u0.b.s;
import n0.a.a.a.u0.b.w0;
import n0.a.a.a.u0.e.a0.a;
import n0.a.a.a.u0.e.t;
import n0.a.a.a.u0.h.p;
import n0.a.a.a.u0.m.d0;
import n0.a.a.a.v0.a;
import n0.a.c;
import n0.a.e;
import n0.a.f;
import n0.a.g;
import n0.z.c.b;
import n0.z.c.h;
import n0.z.c.i;
import n0.z.c.j;
import n0.z.c.k;
import n0.z.c.l;
import n0.z.c.o;
import n0.z.c.v;

public class m0 extends v {
    public static m h(b bVar) {
        e f = bVar.f();
        return f instanceof m ? (m) f : c.d;
    }

    @Override // n0.z.c.v
    public f a(h hVar) {
        m h = h(hVar);
        String d = hVar.d();
        String j = hVar.j();
        Object obj = hVar.g;
        if (h == null) {
            i.f("container");
            throw null;
        } else if (d == null) {
            i.f("name");
            throw null;
        } else if (j != null) {
            return new b(h, d, j, null, obj);
        } else {
            i.f("signature");
            throw null;
        }
    }

    @Override // n0.z.c.v
    public c b(Class cls) {
        V v;
        n0.a.a.a.v0.b<String, Object> bVar;
        a aVar;
        String str;
        n0.a.a.a.v0.b<String, Object> bVar2 = j.a;
        Class<T> cls2 = null;
        if (cls != null) {
            String name = cls.getName();
            n0.a.a.a.v0.b<String, Object> bVar3 = j.a;
            Objects.requireNonNull(bVar3);
            V a = bVar3.a.a.a((long) name.hashCode());
            if (a == null) {
                a = a.i;
            }
            while (true) {
                if (a == null || a.h <= 0) {
                    v = null;
                } else {
                    E e = a.f;
                    if (e.f.equals(name)) {
                        v = e.g;
                        break;
                    }
                    a = a.g;
                }
            }
            v = null;
            if (v instanceof WeakReference) {
                a aVar2 = (a) v.get();
                if (aVar2 != null) {
                    cls2 = aVar2.e;
                }
                if (i.a(cls2, cls)) {
                    return aVar2;
                }
            } else if (v != null) {
                for (WeakReference weakReference : (WeakReference[]) v) {
                    a aVar3 = (a) weakReference.get();
                    if (i.a(aVar3 != null ? aVar3.e : null, cls)) {
                        return aVar3;
                    }
                }
                int length = ((Object[]) v).length;
                WeakReference[] weakReferenceArr = new WeakReference[(length + 1)];
                System.arraycopy(v, 0, weakReferenceArr, 0, length);
                aVar = new a(cls);
                weakReferenceArr[length] = new WeakReference(aVar);
                bVar = j.a.a(name, weakReferenceArr);
                str = "K_CLASS_CACHE.plus(name, newArray)";
                i.b(bVar, str);
                j.a = bVar;
                return aVar;
            }
            aVar = new a(cls);
            bVar = j.a.a(name, new WeakReference(aVar));
            str = "K_CLASS_CACHE.plus(name, WeakReference(newKClass))";
            i.b(bVar, str);
            j.a = bVar;
            return aVar;
        }
        i.f("jClass");
        throw null;
    }

    @Override // n0.z.c.v
    public e c(Class cls, String str) {
        return new u(cls, str);
    }

    @Override // n0.z.c.v
    public g d(k kVar) {
        return new s(h(kVar), ((l) kVar).j, ((l) kVar).k, kVar.g);
    }

    @Override // n0.z.c.v
    public n0.a.i e(o oVar) {
        return new z(h(oVar), oVar.d(), oVar.j(), oVar.g);
    }

    @Override // n0.z.c.v
    public String f(n0.z.c.g gVar) {
        b bVar;
        b a;
        if (gVar != null) {
            n0.i iVar = (n0.i) gVar.getClass().getAnnotation(n0.i.class);
            if (iVar != null) {
                String[] d1 = iVar.d1();
                boolean z = true;
                if (d1.length == 0) {
                    d1 = null;
                }
                if (d1 != null) {
                    String[] d2 = iVar.d2();
                    n0.a.a.a.u0.h.f fVar = n0.a.a.a.u0.e.a0.b.h.a;
                    if (d2 != null) {
                        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(n0.a.a.a.u0.e.a0.b.a.b(d1));
                        n0.a.a.a.u0.h.f fVar2 = n0.a.a.a.u0.e.a0.b.h.a;
                        a.e eVar = (a.e) ((n0.a.a.a.u0.h.b) a.e.m).c(byteArrayInputStream, fVar2);
                        i.b(eVar, "JvmProtoBuf.StringTableT…this, EXTENSION_REGISTRY)");
                        n0.a.a.a.u0.e.a0.b.g gVar2 = new n0.a.a.a.u0.e.a0.b.g(eVar, d2);
                        n0.a.a.a.u0.h.b bVar2 = (n0.a.a.a.u0.h.b) n0.a.a.a.u0.e.i.x;
                        p d = bVar2.d(byteArrayInputStream, fVar2);
                        bVar2.b(d);
                        n0.a.a.a.u0.e.i iVar2 = (n0.a.a.a.u0.e.i) d;
                        int[] mv = iVar.mv();
                        if ((iVar.xi() & 8) == 0) {
                            z = false;
                        }
                        n0.a.a.a.u0.e.a0.b.f fVar3 = new n0.a.a.a.u0.e.a0.b.f(mv, z);
                        Class<?> cls = gVar.getClass();
                        t tVar = iVar2.r;
                        i.b(tVar, "proto.typeTable");
                        l0 l0Var = (l0) r0.c(cls, iVar2, gVar2, new n0.a.a.a.u0.e.z.e(tVar), fVar3, n0.a.a.b.j);
                        if (l0Var != null) {
                            bVar = new b(c.d, l0Var);
                            if (bVar != null || (a = r0.a(bVar)) == null) {
                                return super.f(gVar);
                            }
                            n0 n0Var = n0.b;
                            s o = a.f();
                            if (o != null) {
                                StringBuilder sb = new StringBuilder();
                                n0.b(sb, o);
                                List<w0> j = o.j();
                                i.b(j, "invoke.valueParameters");
                                n0.v.f.v(j, sb, ", ", "(", ")", 0, null, o0.g, 48);
                                sb.append(" -> ");
                                d0 i = o.i();
                                if (i != null) {
                                    i.b(i, "invoke.returnType!!");
                                    sb.append(n0.e(i));
                                    String sb2 = sb.toString();
                                    i.b(sb2, "StringBuilder().apply(builderAction).toString()");
                                    return sb2;
                                }
                                i.e();
                                throw null;
                            }
                            i.f("invoke");
                            throw null;
                        }
                    } else {
                        i.f("strings");
                        throw null;
                    }
                }
            }
            bVar = null;
            if (bVar != null) {
            }
            return super.f(gVar);
        }
        i.f("$this$reflect");
        throw null;
    }

    @Override // n0.z.c.v
    public String g(j jVar) {
        return f(jVar);
    }
}
