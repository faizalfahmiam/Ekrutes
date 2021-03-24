package p0.a.a.a.u0.b.c1;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p0.a.a.a.u0.b.m;
import p0.a.a.a.u0.b.w0;
import p0.a.a.a.u0.m.d0;

public class g0 extends e0 implements p0.a.a.a.u0.b.g0 {
    public d0 r;
    public final p0.a.a.a.u0.b.g0 s;

    /* JADX DEBUG: Multi-variable search result rejected for r21v0, resolved type: p0.a.a.a.u0.b.g0 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public g0(p0.a.a.a.u0.b.f0 r13, p0.a.a.a.u0.b.a1.h r14, p0.a.a.a.u0.b.v r15, p0.a.a.a.u0.b.z0 r16, boolean r17, boolean r18, boolean r19, p0.a.a.a.u0.b.b.a r20, p0.a.a.a.u0.b.g0 r21, p0.a.a.a.u0.b.m0 r22) {
        /*
            r12 = this;
            r0 = 0
            if (r14 == 0) goto L_0x005b
            if (r15 == 0) goto L_0x0055
            if (r16 == 0) goto L_0x004f
            if (r20 == 0) goto L_0x0049
            if (r22 == 0) goto L_0x0043
            java.lang.String r0 = "<get-"
            java.lang.StringBuilder r0 = o0.b.a.a.a.s(r0)
            p0.a.a.a.u0.f.d r1 = r13.d()
            r0.append(r1)
            java.lang.String r1 = ">"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            p0.a.a.a.u0.f.d r6 = p0.a.a.a.u0.f.d.t(r0)
            r1 = r12
            r2 = r15
            r3 = r16
            r4 = r13
            r5 = r14
            r7 = r17
            r8 = r18
            r9 = r19
            r10 = r20
            r11 = r22
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            if (r21 == 0) goto L_0x003e
            r1 = r12
            r0 = r21
            goto L_0x0040
        L_0x003e:
            r0 = r12
            r1 = r0
        L_0x0040:
            r1.s = r0
            return
        L_0x0043:
            r1 = r12
            r2 = 5
            Z(r2)
            throw r0
        L_0x0049:
            r1 = r12
            r2 = 4
            Z(r2)
            throw r0
        L_0x004f:
            r1 = r12
            r2 = 3
            Z(r2)
            throw r0
        L_0x0055:
            r1 = r12
            r2 = 2
            Z(r2)
            throw r0
        L_0x005b:
            r1 = r12
            r2 = 1
            Z(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.a.a.a.u0.b.c1.g0.<init>(p0.a.a.a.u0.b.f0, p0.a.a.a.u0.b.a1.h, p0.a.a.a.u0.b.v, p0.a.a.a.u0.b.z0, boolean, boolean, boolean, p0.a.a.a.u0.b.b$a, p0.a.a.a.u0.b.g0, p0.a.a.a.u0.b.m0):void");
    }

    public static /* synthetic */ void Z(int i) {
        String str = (i == 6 || i == 7 || i == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[((i == 6 || i == 7 || i == 8) ? 2 : 3)];
        switch (i) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "modality";
                break;
            case 3:
                objArr[0] = "visibility";
                break;
            case 4:
                objArr[0] = "kind";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
            case 7:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
                break;
            default:
                objArr[0] = "correspondingProperty";
                break;
        }
        if (i == 6) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i == 7) {
            objArr[1] = "getValueParameters";
        } else if (i != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
        } else {
            objArr[1] = "getOriginal";
        }
        if (!(i == 6 || i == 7 || i == 8)) {
            objArr[2] = "<init>";
        }
        String format = String.format(str, objArr);
        if (i == 6 || i == 7 || i == 8) {
            throw new IllegalStateException(format);
        }
        throw new IllegalArgumentException(format);
    }

    /* renamed from: P0 */
    public p0.a.a.a.u0.b.g0 v0() {
        p0.a.a.a.u0.b.g0 g0Var = this.s;
        if (g0Var != null) {
            return g0Var;
        }
        Z(8);
        throw null;
    }

    public void R0(d0 d0Var) {
        if (d0Var == null) {
            d0Var = y0().b();
        }
        this.r = d0Var;
    }

    @Override // p0.a.a.a.u0.b.b, p0.a.a.a.u0.b.a, p0.a.a.a.u0.b.s
    public Collection<? extends p0.a.a.a.u0.b.g0> g() {
        return J0(true);
    }

    @Override // p0.a.a.a.u0.b.a
    public d0 i() {
        return this.r;
    }

    @Override // p0.a.a.a.u0.b.k
    public <R, D> R i0(m<R, D> mVar, D d) {
        return mVar.b(this, d);
    }

    @Override // p0.a.a.a.u0.b.a
    public List<w0> j() {
        List<w0> emptyList = Collections.emptyList();
        if (emptyList != null) {
            return emptyList;
        }
        Z(7);
        throw null;
    }
}
