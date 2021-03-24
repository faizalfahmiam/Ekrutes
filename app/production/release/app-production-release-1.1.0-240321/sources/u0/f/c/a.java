package u0.f.c;

import android.content.Context;
import android.util.AttributeSet;

public class a extends c {
    public int m;
    public int n;
    public u0.f.b.h.a o;

    public a(Context context) {
        super(context);
        super.setVisibility(8);
    }

    @Override // u0.f.c.c
    public void f(AttributeSet attributeSet) {
        super.f(null);
        u0.f.b.h.a aVar = new u0.f.b.h.a();
        this.o = aVar;
        this.i = aVar;
        k();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x000b, code lost:
        if (r0 == 6) goto L_0x0010;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0014, code lost:
        if (r0 == 6) goto L_0x0016;
     */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x001c  */
    /* JADX WARNING: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    @Override // u0.f.c.c
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void g(u0.f.b.h.d r4, boolean r5) {
        /*
            r3 = this;
            int r0 = r3.m
            r3.n = r0
            r1 = 6
            r2 = 5
            if (r5 == 0) goto L_0x000e
            if (r0 != r2) goto L_0x000b
            goto L_0x0016
        L_0x000b:
            if (r0 != r1) goto L_0x0018
            goto L_0x0010
        L_0x000e:
            if (r0 != r2) goto L_0x0014
        L_0x0010:
            r5 = 0
        L_0x0011:
            r3.n = r5
            goto L_0x0018
        L_0x0014:
            if (r0 != r1) goto L_0x0018
        L_0x0016:
            r5 = 1
            goto L_0x0011
        L_0x0018:
            boolean r5 = r4 instanceof u0.f.b.h.a
            if (r5 == 0) goto L_0x0022
            u0.f.b.h.a r4 = (u0.f.b.h.a) r4
            int r5 = r3.n
            r4.n0 = r5
        L_0x0022:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.f.c.a.g(u0.f.b.h.d, boolean):void");
    }

    public int getMargin() {
        return this.o.f48p0;
    }

    public int getType() {
        return this.m;
    }

    public void setAllowsGoneWidget(boolean z) {
        this.o.f47o0 = z;
    }

    public void setDpMargin(int i) {
        this.o.f48p0 = (int) ((((float) i) * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setMargin(int i) {
        this.o.f48p0 = i;
    }

    public void setType(int i) {
        this.m = i;
    }
}
