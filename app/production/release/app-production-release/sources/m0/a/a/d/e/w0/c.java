package m0.a.a.d.e.w0;

import android.view.View;
import android.widget.AdapterView;
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel;
import com.csdev.ekrutes.industriui.editprofiletalent.ekspektasilokasi.KelolaLokasiActivity;
import java.util.ArrayList;
import java.util.Objects;
import m0.a.a.d.e.w;
import m0.a.a.d.e.x;
import m0.a.a.e.f;
import m0.b.a.a.a;
import n0.z.c.i;

public final class c implements AdapterView.OnItemSelectedListener {
    public final /* synthetic */ d f;
    public final /* synthetic */ ArrayList g;

    public c(d dVar, ArrayList arrayList) {
        this.f = dVar;
        this.g = arrayList;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
        if (adapterView == null) {
            i.f("parent");
            throw null;
        } else if (view != null) {
            KelolaLokasiActivity kelolaLokasiActivity = this.f.a;
            Object obj = this.g.get(i);
            i.b(obj, "prov_id[position]");
            kelolaLokasiActivity.u = ((Number) obj).intValue();
            EditProfileTalentViewModel z = this.f.a.z();
            int i2 = this.f.a.u;
            Objects.requireNonNull(z);
            StringBuilder sb = new StringBuilder();
            sb.append("Bearer ");
            String J = a.J(z.t, sb);
            z.m.i(m0.a.a.b.c.a.f);
            v0.a.j.a i3 = z.i();
            m0.a.a.b.d.a aVar = z.t;
            if (J != null) {
                f.e(i3, aVar.a.a.E(J, i2), new w(z), null, new x(z), 4);
            } else {
                i.f("token");
                throw null;
            }
        } else {
            i.f("view");
            throw null;
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
        if (adapterView == null) {
            i.f("parent");
            throw null;
        }
    }
}
