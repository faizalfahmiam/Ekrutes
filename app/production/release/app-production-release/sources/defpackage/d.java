package defpackage;

import android.content.Intent;
import android.view.View;
import com.csdev.ekrutes.industriui.filterlowongan.FilterActivity;
import com.csdev.ekrutes.industriui.jobtalent.QrScanActivity;
import m0.a.a.d.g.a;
import m0.a.a.e.f;
import n0.z.c.i;
import s0.l.b.e;

/* renamed from: d  reason: default package */
/* compiled from: java-style lambda group */
public final class d implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public d(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    public final void onClick(View view) {
        int i = this.f;
        if (i == 0) {
            e e = ((a) this.g).e();
            if (e != null) {
                i.b(e, "it1");
                f.g(e, QrScanActivity.class);
            }
        } else if (i == 1) {
            Intent intent = new Intent(((a) this.g).e(), FilterActivity.class);
            a aVar = (a) this.g;
            aVar.s0(intent, aVar.b0);
        } else {
            throw null;
        }
    }
}
