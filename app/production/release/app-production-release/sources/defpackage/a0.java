package defpackage;

import android.content.Intent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Toast;
import com.chaos.view.PinView;
import com.csdev.ekrutes.industriui.daftartes.DaftarTesActivity;
import com.csdev.ekrutes.industriui.testtalent.TestTalentViewModel;
import com.csdev.ekrutes.industriui.undangantes.UndanganTesActivity;
import m0.a.a.d.o.b;
import m0.a.a.d.o.j;
import m0.a.a.e.i.f;
import n0.d0.g;
import n0.z.c.i;
import v0.a.j.a;

/* renamed from: a0  reason: default package */
/* compiled from: java-style lambda group */
public final class a0 implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public a0(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    public final void onClick(View view) {
        int i = this.f;
        if (i != 0) {
            boolean z = true;
            if (i == 1) {
                LinearLayout linearLayout = (LinearLayout) ((b) this.g).v0(2131362247);
                i.b(linearLayout, "ll_transparant");
                linearLayout.setVisibility(0);
                f.a(b.w0((b) this.g), (a) ((b) this.g).Z.getValue());
            } else if (i == 2) {
                b bVar = (b) this.g;
                int i2 = b.d0;
                PinView pinView = (PinView) bVar.v0(2131362335);
                i.b(pinView, "pv_kodetes");
                String obj = g.J(String.valueOf(pinView.getText())).toString();
                if (obj.length() != 0) {
                    z = false;
                }
                if (z) {
                    Toast.makeText(bVar.e(), "Masukan kode sesi terlebih dahulu", 0).show();
                    return;
                }
                TestTalentViewModel x02 = bVar.x0();
                x02.d.i(m0.a.a.b.c.a.f);
                a i3 = x02.i();
                m0.a.a.b.d.a aVar = x02.j;
                String str = x02.i;
                if (str != null) {
                    m0.a.a.e.f.e(i3, aVar.a.a.O(str, obj), new m0.a.a.d.o.i(x02), null, new j(x02), 4);
                } else {
                    i.f("token");
                    throw null;
                }
            } else if (i == 3) {
                ((b) this.g).r0(new Intent(((b) this.g).e(), DaftarTesActivity.class));
            } else if (i == 4) {
                ((b) this.g).r0(new Intent(((b) this.g).e(), UndanganTesActivity.class));
            } else {
                throw null;
            }
        } else {
            LinearLayout linearLayout2 = (LinearLayout) ((b) this.g).v0(2131362247);
            i.b(linearLayout2, "ll_transparant");
            linearLayout2.setVisibility(8);
            f.b(b.w0((b) this.g));
        }
    }
}
