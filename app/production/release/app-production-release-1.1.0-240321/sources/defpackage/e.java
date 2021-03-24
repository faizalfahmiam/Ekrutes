package defpackage;

import android.view.View;
import com.csdev.ekrutes.data.model.Pendidikan;
import p0.z.b.p;

/* renamed from: e  reason: default package */
/* compiled from: java-style lambda group */
public final class e implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ int g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ boolean k;

    public e(int i2, int i3, Object obj, Object obj2, Object obj3, boolean z) {
        this.f = i2;
        this.g = i3;
        this.h = obj;
        this.i = obj2;
        this.j = obj3;
        this.k = z;
    }

    public final void onClick(View view) {
        int i2 = this.f;
        if (i2 == 0) {
            ((p) this.i).h((Pendidikan) this.h, Integer.valueOf(this.g));
        } else if (i2 == 1) {
            ((p) this.j).h((Pendidikan) this.h, Integer.valueOf(this.g));
        } else {
            throw null;
        }
    }
}
