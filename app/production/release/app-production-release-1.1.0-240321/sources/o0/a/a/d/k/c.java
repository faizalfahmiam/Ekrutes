package o0.a.a.d.k;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.data.model.ListEvent;
import com.csdev.ekrutes.industriui.listevent.ListEventActivity;
import com.karumi.dexter.R;
import java.util.List;
import java.util.Objects;
import u0.o.p;

public final class c<T> implements p<List<? extends ListEvent>> {
    public final /* synthetic */ ListEventActivity a;

    public c(ListEventActivity listEventActivity) {
        this.a = listEventActivity;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // u0.o.p
    public void a(List<? extends ListEvent> list) {
        List<? extends ListEvent> list2 = list;
        if (list2 != null) {
            ListEventActivity listEventActivity = this.a;
            int i = ListEventActivity.w;
            Objects.requireNonNull(listEventActivity);
            g gVar = new g(new a(listEventActivity));
            gVar.c.clear();
            gVar.c.addAll(list2);
            RecyclerView recyclerView = (RecyclerView) listEventActivity.y(R.id.rv_event);
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
            recyclerView.setHasFixedSize(true);
            recyclerView.setAdapter(gVar);
        }
    }
}
