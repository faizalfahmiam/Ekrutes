package o0.d.a.m;

import android.content.Context;
import androidx.fragment.app.Fragment;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import o0.d.a.b;
import o0.d.a.h;
import u0.l.b.q;

public class o extends Fragment {
    public final a Y;
    public final m Z = new a();
    public final Set<o> a0 = new HashSet();
    public o b0;
    public h c0;
    public Fragment d0;

    public class a implements m {
        public a() {
        }

        public String toString() {
            return super.toString() + "{fragment=" + o.this + "}";
        }
    }

    public o() {
        a aVar = new a();
        this.Y = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.fragment.app.Fragment] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // androidx.fragment.app.Fragment
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void F(android.content.Context r4) {
        /*
            r3 = this;
            super.F(r4)
            r4 = r3
        L_0x0004:
            androidx.fragment.app.Fragment r0 = r4.y
            if (r0 == 0) goto L_0x000a
            r4 = r0
            goto L_0x0004
        L_0x000a:
            u0.l.b.q r4 = r4.v
            r0 = 5
            java.lang.String r1 = "SupportRMFragment"
            if (r4 != 0) goto L_0x001d
            boolean r4 = android.util.Log.isLoggable(r1, r0)
            if (r4 == 0) goto L_0x001c
            java.lang.String r4 = "Unable to register fragment with root, ancestor detached"
            android.util.Log.w(r1, r4)
        L_0x001c:
            return
        L_0x001d:
            android.content.Context r2 = r3.h()     // Catch:{ IllegalStateException -> 0x0025 }
            r3.u0(r2, r4)     // Catch:{ IllegalStateException -> 0x0025 }
            goto L_0x0031
        L_0x0025:
            r4 = move-exception
            boolean r0 = android.util.Log.isLoggable(r1, r0)
            if (r0 == 0) goto L_0x0031
            java.lang.String r0 = "Unable to register fragment with root"
            android.util.Log.w(r1, r0, r4)
        L_0x0031:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.d.a.m.o.F(android.content.Context):void");
    }

    @Override // androidx.fragment.app.Fragment
    public void M() {
        this.G = true;
        this.Y.c();
        v0();
    }

    @Override // androidx.fragment.app.Fragment
    public void O() {
        this.G = true;
        this.d0 = null;
        v0();
    }

    @Override // androidx.fragment.app.Fragment
    public void Z() {
        this.G = true;
        this.Y.d();
    }

    @Override // androidx.fragment.app.Fragment
    public void a0() {
        this.G = true;
        this.Y.e();
    }

    public final Fragment t0() {
        Fragment fragment = this.y;
        return fragment != null ? fragment : this.d0;
    }

    @Override // androidx.fragment.app.Fragment
    public String toString() {
        return super.toString() + "{parent=" + t0() + "}";
    }

    public final void u0(Context context, q qVar) {
        v0();
        l lVar = b.b(context).k;
        Objects.requireNonNull(lVar);
        o j = lVar.j(qVar, null, l.k(context));
        this.b0 = j;
        if (!equals(j)) {
            this.b0.a0.add(this);
        }
    }

    public final void v0() {
        o oVar = this.b0;
        if (oVar != null) {
            oVar.a0.remove(this);
            this.b0 = null;
        }
    }
}
