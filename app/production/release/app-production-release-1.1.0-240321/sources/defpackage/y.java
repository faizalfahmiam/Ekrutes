package defpackage;

import android.content.Intent;
import android.view.View;
import android.widget.Toast;
import com.csdev.ekrutes.generalui.list.ListActivity;
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel;
import com.csdev.ekrutes.industriui.editprofiletalent.bahasa.KelolaBahasaActivity;
import o0.a.a.b.c.a;
import o0.a.a.d.f.b;
import o0.a.a.d.f.i0;
import o0.a.a.d.f.j0;
import o0.a.a.e.f;
import p0.z.c.i;

/* renamed from: y  reason: default package */
/* compiled from: java-style lambda group */
public final class y implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public y(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    public final void onClick(View view) {
        int i = this.f;
        if (i == 0) {
            ((KelolaBahasaActivity) this.g).finish();
        } else if (i == 1) {
            Intent intent = new Intent((KelolaBahasaActivity) this.g, ListActivity.class);
            intent.putExtra("type", "bahasa");
            intent.putExtra("search", 0);
            KelolaBahasaActivity kelolaBahasaActivity = (KelolaBahasaActivity) this.g;
            kelolaBahasaActivity.startActivityForResult(intent, kelolaBahasaActivity.z);
        } else if (i == 2) {
            KelolaBahasaActivity kelolaBahasaActivity2 = (KelolaBahasaActivity) this.g;
            a aVar = a.f;
            if (kelolaBahasaActivity2.A) {
                EditProfileTalentViewModel z = kelolaBahasaActivity2.z();
                String valueOf = String.valueOf(kelolaBahasaActivity2.w);
                String valueOf2 = String.valueOf(kelolaBahasaActivity2.x);
                String valueOf3 = String.valueOf(kelolaBahasaActivity2.y);
                if (valueOf == null) {
                    i.f("idUserBahasa");
                    throw null;
                } else if (valueOf2 == null) {
                    i.f("scoreLisan");
                    throw null;
                } else if (valueOf3 != null) {
                    z.m.i(aVar);
                    x0.a.j.a i2 = z.i();
                    o0.a.a.b.d.a aVar2 = z.t;
                    String str = z.s;
                    if (str != null) {
                        f.e(i2, aVar2.a.a.I(str, valueOf, valueOf2, valueOf3), new i0(z), null, new j0(z), 4);
                    } else {
                        i.f("token");
                        throw null;
                    }
                } else {
                    i.f("scoreTulisan");
                    throw null;
                }
            } else if (kelolaBahasaActivity2.v == 0) {
                Toast.makeText(kelolaBahasaActivity2, "Bahasa tidak boleh kosong", 0).show();
            } else {
                EditProfileTalentViewModel z2 = kelolaBahasaActivity2.z();
                int i3 = kelolaBahasaActivity2.v;
                int i4 = kelolaBahasaActivity2.y;
                int i5 = kelolaBahasaActivity2.x;
                z2.m.i(aVar);
                x0.a.j.a i6 = z2.i();
                o0.a.a.b.d.a aVar3 = z2.t;
                String str2 = z2.s;
                if (str2 != null) {
                    f.e(i6, aVar3.a.a.c0(str2, i3, i4, i5), new o0.a.a.d.f.a(z2), null, new b(z2), 4);
                } else {
                    i.f("token");
                    throw null;
                }
            }
        } else {
            throw null;
        }
    }
}
