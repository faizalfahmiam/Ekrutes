package p0.a.a.a.u0.d.a.e0;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Objects;
import p0.a.a.a.u0.b.w0;
import p0.a.a.a.u0.d.a.a;
import p0.a.a.a.u0.d.a.b0.h;
import p0.a.a.a.u0.f.d;
import p0.a.a.a.u0.m.d0;
import p0.a.a.a.u0.m.i1;
import p0.a.a.a.u0.o.i;
import p0.a.a.a.u0.o.k;
import p0.z.c.j;

public final class l {
    public final p0.a.a.a.u0.d.a.a a;
    public final i b;

    public static class a {
        public final d0 a;
        public final boolean b;
        public final boolean c;

        public a(d0 d0Var, boolean z, boolean z2) {
            if (d0Var != null) {
                this.a = d0Var;
                this.b = z;
                this.c = z2;
                return;
            }
            p0.z.c.i.f("type");
            throw null;
        }
    }

    public final class b {
        public final p0.a.a.a.u0.b.a1.a a;
        public final d0 b;
        public final Collection<d0> c;
        public final boolean d;
        public final h e;
        public final a.EnumC0145a f;
        public final /* synthetic */ l g;

        public static final class a extends j implements p0.z.b.l<Integer, d> {
            public final /* synthetic */ x g;
            public final /* synthetic */ p0.z.b.l h;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public a(x xVar, p0.z.b.l lVar) {
                super(1);
                this.g = xVar;
                this.h = lVar;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // p0.z.b.l
            public d i(Integer num) {
                int intValue = num.intValue();
                d dVar = this.g.a.get(Integer.valueOf(intValue));
                return dVar != null ? dVar : (d) this.h.i(Integer.valueOf(intValue));
            }
        }

        /* renamed from: p0.a.a.a.u0.d.a.e0.l$b$b  reason: collision with other inner class name */
        public static final class C0152b extends j implements p0.z.b.l<i1, Boolean> {
            public static final C0152b g = new C0152b();

            public C0152b() {
                super(1);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // p0.z.b.l
            public Boolean i(i1 i1Var) {
                p0.a.a.a.u0.b.h d = i1Var.W0().d();
                boolean z = false;
                if (d != null) {
                    p0.z.c.i.b(d, "it.constructor.declarati… ?: return@contains false");
                    d d2 = d.d();
                    p0.a.a.a.u0.a.p.c cVar = p0.a.a.a.u0.a.p.c.m;
                    p0.a.a.a.u0.f.b bVar = p0.a.a.a.u0.a.p.c.f;
                    if (p0.z.c.i.a(d2, bVar.f()) && p0.z.c.i.a(p0.a.a.a.u0.j.u.b.d(d), bVar)) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: java.util.Collection<? extends p0.a.a.a.u0.m.d0> */
        /* JADX WARN: Multi-variable type inference failed */
        public b(l lVar, p0.a.a.a.u0.b.a1.a aVar, d0 d0Var, Collection<? extends d0> collection, boolean z, h hVar, a.EnumC0145a aVar2) {
            if (d0Var == null) {
                p0.z.c.i.f("fromOverride");
                throw null;
            } else if (aVar2 != null) {
                this.g = lVar;
                this.a = aVar;
                this.b = d0Var;
                this.c = collection;
                this.d = z;
                this.e = hVar;
                this.f = aVar2;
            } else {
                p0.z.c.i.f("containerApplicabilityType");
                throw null;
            }
        }

        /* JADX WARNING: Code restructure failed: missing block: B:143:0x024d, code lost:
            if ((((r13 != null ? r13.P() : null) != null) && r11 && r8 == p0.a.a.a.u0.d.a.e0.g.NULLABLE) == false) goto L_0x0251;
         */
        /* JADX WARNING: Removed duplicated region for block: B:115:0x0214  */
        /* JADX WARNING: Removed duplicated region for block: B:116:0x0216  */
        /* JADX WARNING: Removed duplicated region for block: B:118:0x0219  */
        /* JADX WARNING: Removed duplicated region for block: B:119:0x021c  */
        /* JADX WARNING: Removed duplicated region for block: B:127:0x022c  */
        /* JADX WARNING: Removed duplicated region for block: B:153:0x026b  */
        /* JADX WARNING: Removed duplicated region for block: B:166:0x0291 A[ADDED_TO_REGION] */
        /* JADX WARNING: Removed duplicated region for block: B:169:0x029f  */
        /* JADX WARNING: Removed duplicated region for block: B:170:0x02a1  */
        /* JADX WARNING: Removed duplicated region for block: B:175:0x02c6  */
        /* JADX WARNING: Removed duplicated region for block: B:176:0x02cc  */
        /* JADX WARNING: Removed duplicated region for block: B:179:0x02d9  */
        /* JADX WARNING: Removed duplicated region for block: B:182:0x02de  */
        /* JADX WARNING: Removed duplicated region for block: B:191:0x0302  */
        /* JADX WARNING: Removed duplicated region for block: B:21:0x007c  */
        /* JADX WARNING: Removed duplicated region for block: B:22:0x007e  */
        /* JADX WARNING: Removed duplicated region for block: B:25:0x0087  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final p0.a.a.a.u0.d.a.e0.l.a a(p0.a.a.a.u0.d.a.e0.x r22) {
            /*
            // Method dump skipped, instructions count: 777
            */
            throw new UnsupportedOperationException("Method not decompiled: p0.a.a.a.u0.d.a.e0.l.b.a(p0.a.a.a.u0.d.a.e0.x):p0.a.a.a.u0.d.a.e0.l$a");
        }

        /* JADX WARNING: Removed duplicated region for block: B:19:0x004d  */
        /* JADX WARNING: Removed duplicated region for block: B:20:0x0050  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final p0.a.a.a.u0.d.a.e0.d b(p0.a.a.a.u0.m.d0 r11) {
            /*
            // Method dump skipped, instructions count: 124
            */
            throw new UnsupportedOperationException("Method not decompiled: p0.a.a.a.u0.d.a.e0.l.b.b(p0.a.a.a.u0.m.d0):p0.a.a.a.u0.d.a.e0.d");
        }
    }

    public static final class c extends a {
        public final boolean d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(d0 d0Var, boolean z, boolean z2, boolean z3) {
            super(d0Var, z2, z3);
            if (d0Var != null) {
                this.d = z;
                return;
            }
            p0.z.c.i.f("type");
            throw null;
        }
    }

    public l(p0.a.a.a.u0.d.a.a aVar, i iVar) {
        if (iVar != null) {
            this.a = aVar;
            this.b = iVar;
            return;
        }
        p0.z.c.i.f("jsr305State");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v108, types: [p0.a.a.a.u0.b.c1.e0, java.lang.Object, p0.a.a.a.u0.b.c1.g0] */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0047, code lost:
        if (r0.g().size() == 1) goto L_0x0049;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:204:0x03ad, code lost:
        if (p0.a.a.a.u0.a.g.L(r6) != false) goto L_0x03b5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:274:0x0497, code lost:
        if (r6.b != true) goto L_0x049b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:288:0x04bf, code lost:
        if (r5 == false) goto L_0x04c2;
     */
    /* JADX WARNING: Removed duplicated region for block: B:108:0x0231 A[Catch:{ IllegalArgumentException -> 0x03b0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x023b A[Catch:{ IllegalArgumentException -> 0x03b0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:212:0x03b7  */
    /* JADX WARNING: Removed duplicated region for block: B:215:0x03c0  */
    /* JADX WARNING: Removed duplicated region for block: B:216:0x03c2  */
    /* JADX WARNING: Removed duplicated region for block: B:221:0x03d2  */
    /* JADX WARNING: Removed duplicated region for block: B:242:0x0433  */
    /* JADX WARNING: Removed duplicated region for block: B:243:0x0435  */
    /* JADX WARNING: Removed duplicated region for block: B:252:0x0459  */
    /* JADX WARNING: Removed duplicated region for block: B:253:0x045e  */
    /* JADX WARNING: Removed duplicated region for block: B:262:0x0475  */
    /* JADX WARNING: Removed duplicated region for block: B:270:0x048f  */
    /* JADX WARNING: Removed duplicated region for block: B:273:0x0494  */
    /* JADX WARNING: Removed duplicated region for block: B:275:0x049a  */
    /* JADX WARNING: Removed duplicated region for block: B:278:0x049f  */
    /* JADX WARNING: Removed duplicated region for block: B:291:0x04c7  */
    /* JADX WARNING: Removed duplicated region for block: B:292:0x04d4  */
    /* JADX WARNING: Removed duplicated region for block: B:294:0x04d7  */
    /* JADX WARNING: Removed duplicated region for block: B:295:0x04da  */
    /* JADX WARNING: Removed duplicated region for block: B:299:0x04f0 A[LOOP:5: B:297:0x04ea->B:299:0x04f0, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:313:0x0519 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:318:0x050b A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00cd  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00f5  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x017e  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final <D extends p0.a.a.a.u0.b.b> java.util.Collection<D> a(p0.a.a.a.u0.d.a.b0.h r32, java.util.Collection<? extends D> r33) {
        /*
        // Method dump skipped, instructions count: 1321
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.a.a.a.u0.d.a.e0.l.a(p0.a.a.a.u0.d.a.b0.h, java.util.Collection):java.util.Collection");
    }

    public final h b(p0.a.a.a.u0.b.a1.c cVar) {
        h c2;
        if (cVar != null) {
            h c3 = c(cVar);
            if (c3 != null) {
                return c3;
            }
            p0.a.a.a.u0.b.a1.c d = this.a.d(cVar);
            if (d == null) {
                return null;
            }
            k b2 = this.a.b(cVar);
            Objects.requireNonNull(b2);
            if (!(b2 == k.IGNORE) && (c2 = c(d)) != null) {
                return h.a(c2, null, b2.f(), 1);
            }
            return null;
        }
        p0.z.c.i.f("annotationDescriptor");
        throw null;
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0074, code lost:
        if (r2.equals("NEVER") != false) goto L_0x007f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x007d, code lost:
        if (r2.equals("MAYBE") != false) goto L_0x007f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x007f, code lost:
        r0 = new p0.a.a.a.u0.d.a.e0.h(r1, false);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final p0.a.a.a.u0.d.a.e0.h c(p0.a.a.a.u0.b.a1.c r8) {
        /*
        // Method dump skipped, instructions count: 254
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.a.a.a.u0.d.a.e0.l.c(p0.a.a.a.u0.b.a1.c):p0.a.a.a.u0.d.a.e0.h");
    }

    public final b d(p0.a.a.a.u0.b.b bVar, p0.a.a.a.u0.b.a1.a aVar, boolean z, h hVar, a.EnumC0145a aVar2, p0.z.b.l<? super p0.a.a.a.u0.b.b, ? extends d0> lVar) {
        d0 d0Var = (d0) lVar.i(bVar);
        Collection<? extends p0.a.a.a.u0.b.b> g = bVar.g();
        p0.z.c.i.b(g, "this.overriddenDescriptors");
        ArrayList arrayList = new ArrayList(o0.k.a.a.A(g, 10));
        for (T t : g) {
            p0.z.c.i.b(t, "it");
            arrayList.add((d0) lVar.i(t));
        }
        return new b(this, aVar, d0Var, arrayList, z, o0.k.a.a.N(hVar, ((d0) lVar.i(bVar)).r()), aVar2);
    }

    public final b e(p0.a.a.a.u0.b.b bVar, w0 w0Var, h hVar, p0.z.b.l<? super p0.a.a.a.u0.b.b, ? extends d0> lVar) {
        if (w0Var != null) {
            hVar = o0.k.a.a.N(hVar, w0Var.r());
        }
        return d(bVar, w0Var, false, hVar, a.EnumC0145a.VALUE_PARAMETER, lVar);
    }
}
