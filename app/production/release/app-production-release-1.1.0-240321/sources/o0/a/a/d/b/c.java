package o0.a.a.d.b;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.data.model.BasicTes;
import com.csdev.ekrutes.industriui.daftartes.DaftarTesActivity;
import com.karumi.dexter.R;
import java.util.List;
import java.util.Objects;
import p0.z.c.i;
import u0.o.p;

public final class c<T> implements p<List<? extends BasicTes>> {
    public final /* synthetic */ DaftarTesActivity a;

    public c(DaftarTesActivity daftarTesActivity) {
        this.a = daftarTesActivity;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // u0.o.p
    public void a(List<? extends BasicTes> list) {
        List<? extends BasicTes> list2 = list;
        i.b(list2, "it");
        if (!list2.isEmpty()) {
            RecyclerView recyclerView = (RecyclerView) this.a.y(R.id.rv_daftartes);
            i.b(recyclerView, "rv_daftartes");
            recyclerView.setVisibility(0);
            DaftarTesActivity daftarTesActivity = this.a;
            Objects.requireNonNull(daftarTesActivity);
            g gVar = new g(new a(daftarTesActivity));
            gVar.c.clear();
            gVar.c.addAll(list2);
            RecyclerView recyclerView2 = (RecyclerView) daftarTesActivity.y(R.id.rv_daftartes);
            recyclerView2.setLayoutManager(new LinearLayoutManager(recyclerView2.getContext()));
            recyclerView2.setHasFixedSize(true);
            recyclerView2.setAdapter(gVar);
            return;
        }
        RecyclerView recyclerView3 = (RecyclerView) this.a.y(R.id.rv_daftartes);
        i.b(recyclerView3, "rv_daftartes");
        recyclerView3.setVisibility(8);
    }
}
