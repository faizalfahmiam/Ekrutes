package m0.a.a.d.p;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.data.model.UndanganTes;
import com.csdev.ekrutes.industriui.undangantes.UndanganTesActivity;
import java.util.List;
import java.util.Objects;
import n0.z.c.i;
import s0.o.p;

public final class c<T> implements p<List<? extends UndanganTes>> {
    public final /* synthetic */ UndanganTesActivity a;

    public c(UndanganTesActivity undanganTesActivity) {
        this.a = undanganTesActivity;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // s0.o.p
    public void a(List<? extends UndanganTes> list) {
        List<? extends UndanganTes> list2 = list;
        i.b(list2, "it");
        if (!list2.isEmpty()) {
            ConstraintLayout constraintLayout = (ConstraintLayout) this.a.y(2131361986);
            i.b(constraintLayout, "cl_nodata");
            constraintLayout.setVisibility(8);
            RecyclerView recyclerView = (RecyclerView) this.a.y(2131362364);
            i.b(recyclerView, "rv_undangantes");
            recyclerView.setVisibility(0);
            UndanganTesActivity undanganTesActivity = this.a;
            Objects.requireNonNull(undanganTesActivity);
            i iVar = new i(new a(undanganTesActivity));
            iVar.c.clear();
            iVar.c.addAll(list2);
            RecyclerView recyclerView2 = (RecyclerView) undanganTesActivity.y(2131362364);
            recyclerView2.setLayoutManager(new LinearLayoutManager(recyclerView2.getContext()));
            recyclerView2.setHasFixedSize(true);
            recyclerView2.setAdapter(iVar);
            return;
        }
        ConstraintLayout constraintLayout2 = (ConstraintLayout) this.a.y(2131361986);
        i.b(constraintLayout2, "cl_nodata");
        constraintLayout2.setVisibility(0);
        RecyclerView recyclerView3 = (RecyclerView) this.a.y(2131362364);
        i.b(recyclerView3, "rv_undangantes");
        recyclerView3.setVisibility(8);
    }
}
