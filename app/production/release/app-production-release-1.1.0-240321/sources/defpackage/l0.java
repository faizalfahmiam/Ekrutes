package defpackage;

import android.view.View;
import com.csdev.ekrutes.data.model.Pengalaman;
import p0.z.b.p;

/* renamed from: l0  reason: default package */
/* compiled from: java-style lambda group */
public final class l0 implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ int g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    public l0(int i2, int i3, Object obj, Object obj2, Object obj3) {
        this.f = i2;
        this.g = i3;
        this.h = obj;
        this.i = obj2;
        this.j = obj3;
    }

    public final void onClick(View view) {
        int i2 = this.f;
        if (i2 == 0) {
            ((p) this.i).h((Pengalaman) this.h, Integer.valueOf(this.g));
        } else if (i2 == 1) {
            ((p) this.j).h((Pengalaman) this.h, Integer.valueOf(this.g));
        } else {
            throw null;
        }
    }
}
