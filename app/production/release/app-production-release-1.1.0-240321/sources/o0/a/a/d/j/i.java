package o0.a.a.d.j;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.data.model.ListLamaran;
import com.csdev.ekrutes.industriui.lamarantalent.LamaranTalentFragment;
import com.karumi.dexter.R;
import java.util.List;
import java.util.Objects;
import u0.o.p;

public final class i<T> implements p<List<? extends ListLamaran>> {
    public final /* synthetic */ LamaranTalentFragment a;

    public i(LamaranTalentFragment lamaranTalentFragment) {
        this.a = lamaranTalentFragment;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // u0.o.p
    public void a(List<? extends ListLamaran> list) {
        List<? extends ListLamaran> list2 = list;
        p0.z.c.i.b(list2, "it");
        if (!list2.isEmpty()) {
            View v02 = this.a.v0(R.id.inc_no_data);
            p0.z.c.i.b(v02, "inc_no_data");
            v02.setVisibility(8);
            LamaranTalentFragment lamaranTalentFragment = this.a;
            Objects.requireNonNull(lamaranTalentFragment);
            c cVar = new c(new e(lamaranTalentFragment));
            cVar.c.clear();
            cVar.c.addAll(list2);
            RecyclerView recyclerView = (RecyclerView) lamaranTalentFragment.v0(R.id.rv_lamaran);
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
            recyclerView.setHasFixedSize(true);
            recyclerView.setAdapter(cVar);
            return;
        }
        View v03 = this.a.v0(R.id.inc_no_data);
        p0.z.c.i.b(v03, "inc_no_data");
        v03.setVisibility(0);
    }
}
