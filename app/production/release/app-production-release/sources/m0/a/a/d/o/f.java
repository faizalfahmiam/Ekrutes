package m0.a.a.d.o;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.data.model.HistoryTes;
import java.util.List;
import java.util.Objects;
import m0.b.a.a.a;
import n0.z.c.i;
import s0.o.p;

public final class f<T> implements p<List<? extends HistoryTes>> {
    public final /* synthetic */ b a;

    public f(b bVar) {
        this.a = bVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // s0.o.p
    public void a(List<? extends HistoryTes> list) {
        List<? extends HistoryTes> list2 = list;
        if (list2 != null) {
            RecyclerView recyclerView = (RecyclerView) this.a.v0(2131362363);
            i.b(recyclerView, "rv_test");
            recyclerView.setVisibility(0);
            View v02 = this.a.v0(2131362180);
            i.b(v02, "inc_no_tes");
            v02.setVisibility(8);
            TextView textView = (TextView) this.a.v0(2131362596);
            StringBuilder r = a.r(textView, "tv_test_diselesaikan");
            r.append(list2.size());
            r.append(" Tes diselesaikan");
            textView.setText(r.toString());
            b bVar = this.a;
            Objects.requireNonNull(bVar);
            a aVar = new a();
            aVar.c.clear();
            aVar.c.addAll(list2);
            RecyclerView recyclerView2 = (RecyclerView) bVar.v0(2131362363);
            recyclerView2.setLayoutManager(new LinearLayoutManager(recyclerView2.getContext()));
            recyclerView2.setHasFixedSize(true);
            recyclerView2.setAdapter(aVar);
            return;
        }
        RecyclerView recyclerView3 = (RecyclerView) this.a.v0(2131362363);
        i.b(recyclerView3, "rv_test");
        recyclerView3.setVisibility(8);
        View v03 = this.a.v0(2131362180);
        i.b(v03, "inc_no_tes");
        v03.setVisibility(0);
    }
}
