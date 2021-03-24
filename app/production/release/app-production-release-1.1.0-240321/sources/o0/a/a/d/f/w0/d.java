package o0.a.a.d.f.w0;

import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import com.csdev.ekrutes.data.model.ProvKot;
import com.csdev.ekrutes.industriui.editprofiletalent.ekspektasilokasi.KelolaLokasiActivity;
import com.karumi.dexter.R;
import java.util.ArrayList;
import java.util.List;
import p0.z.c.i;
import u0.o.p;

public final class d<T> implements p<List<? extends ProvKot>> {
    public final /* synthetic */ KelolaLokasiActivity a;

    public d(KelolaLokasiActivity kelolaLokasiActivity) {
        this.a = kelolaLokasiActivity;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // u0.o.p
    public void a(List<? extends ProvKot> list) {
        List<? extends ProvKot> list2 = list;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        i.b(list2, "it");
        int size = list2.size();
        for (int i = 0; i < size; i++) {
            Integer id = ((ProvKot) list2.get(i)).getId();
            if (id != null) {
                arrayList2.add(id);
                String value = ((ProvKot) list2.get(i)).getValue();
                if (value != null) {
                    arrayList.add(value);
                } else {
                    i.e();
                    throw null;
                }
            } else {
                i.e();
                throw null;
            }
        }
        ArrayAdapter arrayAdapter = new ArrayAdapter(this.a, 17367048, arrayList);
        arrayAdapter.setDropDownViewResource(17367043);
        Spinner spinner = (Spinner) this.a.y(R.id.et_provinsi);
        i.b(spinner, "et_provinsi");
        spinner.setAdapter((SpinnerAdapter) arrayAdapter);
        Spinner spinner2 = (Spinner) this.a.y(R.id.et_provinsi);
        i.b(spinner2, "et_provinsi");
        spinner2.setOnItemSelectedListener(new c(this, arrayList2));
    }
}
