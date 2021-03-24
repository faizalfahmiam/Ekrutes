package o0.a.a.d.f.w0;

import android.view.View;
import android.widget.AdapterView;
import com.csdev.ekrutes.industriui.editprofiletalent.ekspektasilokasi.KelolaLokasiActivity;
import java.util.ArrayList;
import p0.z.c.i;

public final class e implements AdapterView.OnItemSelectedListener {
    public final /* synthetic */ f f;
    public final /* synthetic */ ArrayList g;

    public e(f fVar, ArrayList arrayList) {
        this.f = fVar;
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
            i.b(obj, "kota_id[position]");
            kelolaLokasiActivity.v = ((Number) obj).intValue();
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
