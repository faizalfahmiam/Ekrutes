package o0.a.a.d.l;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.data.model.LowonganEvent;
import com.csdev.ekrutes.industriui.lowonganevent.LowonganEventActivity;
import com.karumi.dexter.R;
import java.util.List;
import java.util.Objects;
import u0.o.p;

public final class c<T> implements p<List<? extends LowonganEvent>> {
    public final /* synthetic */ LowonganEventActivity a;

    public c(LowonganEventActivity lowonganEventActivity) {
        this.a = lowonganEventActivity;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // u0.o.p
    public void a(List<? extends LowonganEvent> list) {
        List<? extends LowonganEvent> list2 = list;
        if (list2 != null) {
            LowonganEventActivity lowonganEventActivity = this.a;
            int i = LowonganEventActivity.x;
            Objects.requireNonNull(lowonganEventActivity);
            g gVar = new g(new a(lowonganEventActivity));
            gVar.c.clear();
            gVar.c.addAll(list2);
            RecyclerView recyclerView = (RecyclerView) lowonganEventActivity.y(R.id.rv_lowongan_event);
            recyclerView.setLayoutManager(new GridLayoutManager(recyclerView.getContext(), 2));
            recyclerView.setHasFixedSize(true);
            recyclerView.setAdapter(gVar);
        }
    }
}
