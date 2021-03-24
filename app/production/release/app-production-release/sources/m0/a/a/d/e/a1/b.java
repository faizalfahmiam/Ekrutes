package m0.a.a.d.e.a1;

import android.view.View;
import android.widget.AdapterView;
import com.csdev.ekrutes.industriui.editprofiletalent.pengalaman.KelolaPengalamanActivity;

public final class b implements AdapterView.OnItemClickListener {
    public final /* synthetic */ KelolaPengalamanActivity f;

    public b(KelolaPengalamanActivity kelolaPengalamanActivity) {
        this.f = kelolaPengalamanActivity;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        KelolaPengalamanActivity kelolaPengalamanActivity = this.f;
        kelolaPengalamanActivity.A = i;
        kelolaPengalamanActivity.B = adapterView.getItemAtPosition(i).toString();
    }
}
