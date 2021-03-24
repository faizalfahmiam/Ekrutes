package defpackage;

import android.graphics.drawable.Drawable;
import android.widget.TextView;
import com.csdev.ekrutes.industriui.mainindustri.MainIndustriActivity;
import com.karumi.dexter.R;
import de.hdodenhof.circleimageview.CircleImageView;
import o0.d.a.b;
import o0.d.a.g;
import p0.z.c.i;
import u0.o.p;

/* renamed from: h  reason: default package */
/* compiled from: java-style lambda group */
public final class h<T> implements p<String> {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public h(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // u0.o.p
    public final void a(String str) {
        int i = this.a;
        boolean z = false;
        if (i == 0) {
            String str2 = str;
            i.b(str2, "it");
            if (str2.length() > 0) {
                z = true;
            }
            if (z) {
                TextView textView = (TextView) ((MainIndustriActivity) this.b).y(R.id.tv_nama);
                i.b(textView, "tv_nama");
                textView.setText(str2);
            }
        } else if (i == 1) {
            String str3 = str;
            i.b(str3, "it");
            if (str3.length() > 0) {
                z = true;
            }
            if (z) {
                g<Drawable> l = b.g((MainIndustriActivity) this.b).l();
                l.K = str3;
                l.N = true;
                l.B((CircleImageView) ((MainIndustriActivity) this.b).y(R.id.cv_user));
            }
        } else if (i == 2) {
            String str4 = str;
            i.b(str4, "it");
            if (str4.length() > 0) {
                z = true;
            }
            if (z) {
                ((MainIndustriActivity) this.b).v = str4;
            }
        } else {
            throw null;
        }
    }
}
