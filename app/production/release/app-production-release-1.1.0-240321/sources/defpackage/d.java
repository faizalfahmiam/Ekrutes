package defpackage;

import android.content.Intent;
import android.view.View;
import com.csdev.ekrutes.industriui.filterlowongan.FilterActivity;
import com.csdev.ekrutes.industriui.jobtalent.QrScanActivity;
import com.csdev.ekrutes.industriui.listevent.ListEventActivity;
import o0.a.a.d.h.c;
import o0.a.a.e.f;
import p0.z.c.i;
import u0.l.b.e;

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
            e e = ((c) this.g).e();
            if (e != null) {
                i.b(e, "it1");
                f.g(e, QrScanActivity.class);
            }
        } else if (i == 1) {
            Intent intent = new Intent(((c) this.g).e(), FilterActivity.class);
            c cVar = (c) this.g;
            cVar.s0(intent, cVar.b0);
        } else if (i == 2) {
            ((c) this.g).r0(new Intent(((c) this.g).e(), ListEventActivity.class));
        } else {
            throw null;
        }
    }
}
