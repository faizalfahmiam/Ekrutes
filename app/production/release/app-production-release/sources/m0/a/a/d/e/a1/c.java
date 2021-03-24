package m0.a.a.d.e.a1;

import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import com.csdev.ekrutes.data.model.Perusahaan;
import com.csdev.ekrutes.industriui.editprofiletalent.pengalaman.KelolaPengalamanActivity;
import java.util.ArrayList;
import java.util.List;
import n0.z.c.i;
import s0.o.p;

public final class c<T> implements p<List<? extends Perusahaan>> {
    public final /* synthetic */ KelolaPengalamanActivity a;

    public c(KelolaPengalamanActivity kelolaPengalamanActivity) {
        this.a = kelolaPengalamanActivity;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // s0.o.p
    public void a(List<? extends Perusahaan> list) {
        List<? extends Perusahaan> list2 = list;
        i.b(list2, "it");
        if (!list2.isEmpty()) {
            this.a.C.addAll(list2);
            ArrayList arrayList = new ArrayList();
            int size = this.a.C.size();
            for (int i = 0; i < size; i++) {
                arrayList.add(this.a.C.get(i).getNamaPerusahaan());
            }
            ((AutoCompleteTextView) this.a.y(2131362095)).setAdapter(new ArrayAdapter(this.a, 17367050, arrayList));
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) this.a.y(2131362095);
            i.b(autoCompleteTextView, "et_nama_perusahaan");
            autoCompleteTextView.setThreshold(1);
        }
    }
}
