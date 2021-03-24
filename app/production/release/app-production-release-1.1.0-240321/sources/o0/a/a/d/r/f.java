package o0.a.a.d.r;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.data.model.HistoryTes;
import com.karumi.dexter.R;
import java.util.List;
import java.util.Objects;
import o0.b.a.a.a;
import p0.z.c.i;
import u0.o.p;

public final class f<T> implements p<List<? extends HistoryTes>> {
    public final /* synthetic */ b a;

    public f(b bVar) {
        this.a = bVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // u0.o.p
    public void a(List<? extends HistoryTes> list) {
        List<? extends HistoryTes> list2 = list;
        if (list2 != null) {
            RecyclerView recyclerView = (RecyclerView) this.a.v0(R.id.rv_test);
            i.b(recyclerView, "rv_test");
            recyclerView.setVisibility(0);
            View v02 = this.a.v0(R.id.inc_no_tes);
            i.b(v02, "inc_no_tes");
            v02.setVisibility(8);
            TextView textView = (TextView) this.a.v0(R.id.tv_test_diselesaikan);
            StringBuilder r = a.r(textView, "tv_test_diselesaikan");
            r.append(list2.size());
            r.append(" Tes diselesaikan");
            textView.setText(r.toString());
            b bVar = this.a;
            Objects.requireNonNull(bVar);
            a aVar = new a();
            aVar.c.clear();
            aVar.c.addAll(list2);
            RecyclerView recyclerView2 = (RecyclerView) bVar.v0(R.id.rv_test);
            recyclerView2.setLayoutManager(new LinearLayoutManager(recyclerView2.getContext()));
            recyclerView2.setHasFixedSize(true);
            recyclerView2.setAdapter(aVar);
            return;
        }
        RecyclerView recyclerView3 = (RecyclerView) this.a.v0(R.id.rv_test);
        i.b(recyclerView3, "rv_test");
        recyclerView3.setVisibility(8);
        View v03 = this.a.v0(R.id.inc_no_tes);
        i.b(v03, "inc_no_tes");
        v03.setVisibility(0);
    }
}
