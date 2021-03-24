package o0.a.a.d.a;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.csdev.ekrutes.data.model.Lowongan;
import com.csdev.ekrutes.industriui.detaillowongan.DetaiLowonganActivity;
import o0.a.a.d.a.c;
import p0.z.c.i;

public final class b implements View.OnClickListener {
    public final /* synthetic */ c.a f;
    public final /* synthetic */ Lowongan g;

    public b(c.a aVar, Lowongan lowongan) {
        this.f = aVar;
        this.g = lowongan;
    }

    public final void onClick(View view) {
        View view2 = this.f.a;
        i.b(view2, "itemView");
        Context context = view2.getContext();
        Intent intent = new Intent(context, DetaiLowonganActivity.class);
        intent.putExtra("id_lowongan", this.g.getIdLowongan());
        context.startActivity(intent);
    }
}
