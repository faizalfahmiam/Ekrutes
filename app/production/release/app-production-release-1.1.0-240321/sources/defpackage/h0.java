package defpackage;

import android.content.Intent;
import android.view.View;
import com.csdev.ekrutes.industriui.detailevent.DetailEventActivity;
import com.csdev.ekrutes.industriui.lowonganevent.LowonganEventActivity;

/* renamed from: h0  reason: default package */
/* compiled from: java-style lambda group */
public final class h0 implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public h0(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    public final void onClick(View view) {
        int i = this.f;
        if (i == 0) {
            ((DetailEventActivity) this.g).finish();
        } else if (i == 1) {
            Intent intent = new Intent((DetailEventActivity) this.g, LowonganEventActivity.class);
            intent.putExtra("idEvent", ((DetailEventActivity) this.g).v);
            ((DetailEventActivity) this.g).startActivity(intent);
        } else {
            throw null;
        }
    }
}
