package m0.a.a.d.i;

import android.content.Intent;
import android.view.View;
import com.csdev.ekrutes.data.model.ListLamaran;
import com.csdev.ekrutes.industriui.detaillowongan.DetaiLowonganActivity;
import n0.z.b.p;

public final class a implements View.OnClickListener {
    public final /* synthetic */ View f;
    public final /* synthetic */ ListLamaran g;
    public final /* synthetic */ p h;

    public a(View view, ListLamaran listLamaran, p pVar, int i) {
        this.f = view;
        this.g = listLamaran;
        this.h = pVar;
    }

    public final void onClick(View view) {
        Intent intent = new Intent(this.f.getContext(), DetaiLowonganActivity.class);
        intent.putExtra("id_lowongan", Integer.parseInt(this.g.getIdLowongan()));
        intent.putExtra("is_hide", true);
        this.f.getContext().startActivity(intent);
    }
}
