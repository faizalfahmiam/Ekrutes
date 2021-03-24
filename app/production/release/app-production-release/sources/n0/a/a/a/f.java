package n0.a.a.a;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import n0.a.a.a.u0.b.i0;
import n0.a.a.a.u0.b.r0;
import n0.a.a.a.u0.b.w0;
import n0.a.a.a.u0.m.d0;
import n0.a.h;
import n0.z.c.i;
import n0.z.c.j;

public abstract class f<R> implements n0.a.b<R> {
    public final j0<ArrayList<h>> f;

    public static final class a extends j implements n0.z.b.a<List<? extends Annotation>> {
        public final /* synthetic */ f g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(f fVar) {
            super(0);
            this.g = fVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // n0.z.b.a
        public List<? extends Annotation> invoke() {
            return r0.b(this.g.f());
        }
    }

    public static final class b extends j implements n0.z.b.a<ArrayList<h>> {
        public final /* synthetic */ f g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(f fVar) {
            super(0);
            this.g = fVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // n0.z.b.a
        public ArrayList<h> invoke() {
            int i;
            n0.a.a.a.u0.b.b f = this.g.f();
            ArrayList arrayList = new ArrayList();
            int i2 = 0;
            if (!this.g.k()) {
                i0 d = r0.d(f);
                if (d != null) {
                    arrayList.add(new v(this.g, 0, h.a.INSTANCE, new p0(0, d)));
                    i = 1;
                } else {
                    i = 0;
                }
                i0 S = f.S();
                if (S != null) {
                    arrayList.add(new v(this.g, i, h.a.EXTENSION_RECEIVER, new p0(1, S)));
                    i++;
                }
            } else {
                i = 0;
            }
            List<w0> j = f.j();
            i.b(j, "descriptor.valueParameters");
            int size = j.size();
            while (i2 < size) {
                arrayList.add(new v(this.g, i, h.a.VALUE, new h(f, i2)));
                i2++;
                i++;
            }
            if (this.g.j() && (f instanceof n0.a.a.a.u0.d.a.a0.b) && arrayList.size() > 1) {
                g gVar = new g();
                if (arrayList.size() > 1) {
                    Collections.sort(arrayList, gVar);
                }
            }
            arrayList.trimToSize();
            return arrayList;
        }
    }

    public static final class c extends j implements n0.z.b.a<e0> {
        public final /* synthetic */ f g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(f fVar) {
            super(0);
            this.g = fVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // n0.z.b.a
        public e0 invoke() {
            d0 i = this.g.f().i();
            if (i != null) {
                i.b(i, "descriptor.returnType!!");
                return new e0(i, new i(this));
            }
            i.e();
            throw null;
        }
    }

    public static final class d extends j implements n0.z.b.a<List<? extends g0>> {
        public final /* synthetic */ f g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(f fVar) {
            super(0);
            this.g = fVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // n0.z.b.a
        public List<? extends g0> invoke() {
            List<r0> A = this.g.f().A();
            i.b(A, "descriptor.typeParameters");
            ArrayList arrayList = new ArrayList(m0.k.a.a.A(A, 10));
            Iterator<T> it = A.iterator();
            while (it.hasNext()) {
                arrayList.add(new g0(it.next()));
            }
            return arrayList;
        }
    }

    public f() {
        i.b(m0.k.a.a.b2(new a(this)), "ReflectProperties.lazySo…or.computeAnnotations() }");
        j0<ArrayList<h>> b2 = m0.k.a.a.b2(new b(this));
        i.b(b2, "ReflectProperties.lazySo…ze()\n        result\n    }");
        this.f = b2;
        i.b(m0.k.a.a.b2(new c(this)), "ReflectProperties.lazySo…eturnType\n        }\n    }");
        i.b(m0.k.a.a.b2(new d(this)), "ReflectProperties.lazySo…KTypeParameterImpl)\n    }");
    }

    public abstract n0.a.a.a.t0.h<?> a();

    public abstract m c();

    @Override // n0.a.b
    public R e(Object... objArr) {
        try {
            return (R) a().e(objArr);
        } catch (IllegalAccessException e) {
            throw new n0.a.o.a(e);
        }
    }

    public abstract n0.a.a.a.u0.b.b f();

    public final boolean j() {
        return i.a(d(), "<init>") && c().c().isAnnotation();
    }

    public abstract boolean k();
}
