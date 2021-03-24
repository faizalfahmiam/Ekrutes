package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import com.csdev.ekrutes.industriui.editprofiletalent.cv.ProfileCvActivity;

/* renamed from: b0  reason: default package */
/* compiled from: java-style lambda group */
public final class b0 implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public b0(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    public final void onClick(View view) {
        int i = this.f;
        if (i == 0) {
            ((ProfileCvActivity) this.g).finish();
        } else if (i == 1) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(((ProfileCvActivity) this.g).v));
            ((ProfileCvActivity) this.g).startActivity(intent);
        } else {
            throw null;
        }
    }
}
