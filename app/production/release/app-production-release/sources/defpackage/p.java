package defpackage;

import android.content.Intent;
import android.view.View;
import android.widget.Toast;
import com.csdev.ekrutes.generalui.list.ListActivity;
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel;
import com.csdev.ekrutes.industriui.editprofiletalent.keahlian.KelolaKeahlianActivity;
import m0.a.a.b.c.a;
import m0.a.a.d.e.c;
import m0.a.a.d.e.d;
import m0.a.a.d.e.q0;
import m0.a.a.d.e.r0;
import m0.a.a.e.f;
import n0.z.c.i;

/* renamed from: p  reason: default package */
/* compiled from: java-style lambda group */
public final class p implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public p(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    public final void onClick(View view) {
        int i = this.f;
        if (i == 0) {
            ((KelolaKeahlianActivity) this.g).finish();
        } else if (i == 1) {
            KelolaKeahlianActivity kelolaKeahlianActivity = (KelolaKeahlianActivity) this.g;
            a aVar = a.f;
            if (kelolaKeahlianActivity.z) {
                EditProfileTalentViewModel z = kelolaKeahlianActivity.z();
                String valueOf = String.valueOf(kelolaKeahlianActivity.x);
                String valueOf2 = String.valueOf(kelolaKeahlianActivity.w);
                String valueOf3 = String.valueOf(kelolaKeahlianActivity.y);
                if (valueOf == null) {
                    i.f("idUserKeahlian");
                    throw null;
                } else if (valueOf2 == null) {
                    i.f("idKeahlianRef");
                    throw null;
                } else if (valueOf3 != null) {
                    z.m.i(aVar);
                    v0.a.j.a i2 = z.i();
                    m0.a.a.b.d.a aVar2 = z.t;
                    String str = z.s;
                    if (str != null) {
                        f.e(i2, aVar2.a.a.P(str, valueOf, valueOf2, valueOf3), new q0(z), null, new r0(z), 4);
                    } else {
                        i.f("token");
                        throw null;
                    }
                } else {
                    i.f("scoreKeahlian");
                    throw null;
                }
            } else if (kelolaKeahlianActivity.w == 0) {
                Toast.makeText(kelolaKeahlianActivity, "Keahlian tidak boleh kosong", 0).show();
            } else {
                EditProfileTalentViewModel z2 = kelolaKeahlianActivity.z();
                int i3 = kelolaKeahlianActivity.w;
                int i4 = kelolaKeahlianActivity.y;
                z2.m.i(aVar);
                v0.a.j.a i5 = z2.i();
                m0.a.a.b.d.a aVar3 = z2.t;
                String str2 = z2.s;
                if (str2 != null) {
                    f.e(i5, aVar3.a.a.B(str2, i3, i4), new c(z2), null, new d(z2), 4);
                } else {
                    i.f("token");
                    throw null;
                }
            }
        } else if (i == 2) {
            Intent intent = new Intent((KelolaKeahlianActivity) this.g, ListActivity.class);
            intent.putExtra("type", "keahlian");
            intent.putExtra("search", 0);
            KelolaKeahlianActivity kelolaKeahlianActivity2 = (KelolaKeahlianActivity) this.g;
            kelolaKeahlianActivity2.startActivityForResult(intent, kelolaKeahlianActivity2.v);
        } else {
            throw null;
        }
    }
}
