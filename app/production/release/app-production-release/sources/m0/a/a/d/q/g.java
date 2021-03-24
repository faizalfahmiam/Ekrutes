package m0.a.a.d.q;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.data.model.ListWawancara;
import com.csdev.ekrutes.industriui.wawancaratalent.WawancaraTalentFragment;
import java.util.List;
import java.util.Objects;
import n0.z.c.i;
import s0.o.p;

public final class g<T> implements p<List<? extends ListWawancara>> {
    public final /* synthetic */ WawancaraTalentFragment a;

    public g(WawancaraTalentFragment wawancaraTalentFragment) {
        this.a = wawancaraTalentFragment;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // s0.o.p
    public void a(List<? extends ListWawancara> list) {
        List<? extends ListWawancara> list2 = list;
        i.b(list2, "it");
        if (!list2.isEmpty()) {
            View v02 = this.a.v0(2131362175);
            i.b(v02, "inc_no_data");
            v02.setVisibility(8);
            WawancaraTalentFragment wawancaraTalentFragment = this.a;
            Objects.requireNonNull(wawancaraTalentFragment);
            b bVar = new b(new d(wawancaraTalentFragment));
            bVar.c.clear();
            bVar.c.addAll(list2);
            RecyclerView recyclerView = (RecyclerView) wawancaraTalentFragment.v0(2131362365);
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
            recyclerView.setHasFixedSize(true);
            recyclerView.setAdapter(bVar);
            return;
        }
        View v03 = this.a.v0(2131362175);
        i.b(v03, "inc_no_data");
        v03.setVisibility(0);
    }
}
