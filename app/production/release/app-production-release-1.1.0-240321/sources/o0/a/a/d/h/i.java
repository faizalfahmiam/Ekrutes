package o0.a.a.d.h;

import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.data.model.ListEvent;
import com.karumi.dexter.R;
import java.util.List;
import java.util.Objects;
import u0.o.p;

public final class i<T> implements p<List<? extends ListEvent>> {
    public final /* synthetic */ c a;

    public i(c cVar) {
        this.a = cVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // u0.o.p
    public void a(List<? extends ListEvent> list) {
        List<? extends ListEvent> list2 = list;
        if (list2 == null) {
            return;
        }
        if (!list2.isEmpty()) {
            TextView textView = (TextView) this.a.v0(R.id.tv_header_event);
            p0.z.c.i.b(textView, "tv_header_event");
            textView.setVisibility(0);
            TextView textView2 = (TextView) this.a.v0(R.id.tv_lihat_semua_event);
            p0.z.c.i.b(textView2, "tv_lihat_semua_event");
            textView2.setVisibility(0);
            RecyclerView recyclerView = (RecyclerView) this.a.v0(R.id.rv_event_banner);
            p0.z.c.i.b(recyclerView, "rv_event_banner");
            recyclerView.setVisibility(0);
            c cVar = this.a;
            Objects.requireNonNull(cVar);
            b bVar = new b(new g(cVar));
            bVar.c.clear();
            bVar.c.addAll(list2);
            u0.t.b.p pVar = new u0.t.b.p();
            RecyclerView recyclerView2 = (RecyclerView) cVar.v0(R.id.rv_event_banner);
            p0.z.c.i.b(recyclerView2, "rv_event_banner");
            recyclerView2.setOnFlingListener(null);
            RecyclerView recyclerView3 = (RecyclerView) cVar.v0(R.id.rv_event_banner);
            p0.z.c.i.b(recyclerView3, "rv_event_banner");
            if (recyclerView3.getOnFlingListener() == null) {
                pVar.b((RecyclerView) cVar.v0(R.id.rv_event_banner));
            }
            RecyclerView recyclerView4 = (RecyclerView) cVar.v0(R.id.rv_event_banner);
            p0.z.c.i.b(recyclerView4, "rv_event_banner");
            cVar.h();
            recyclerView4.setLayoutManager(new LinearLayoutManager(0, false));
            RecyclerView recyclerView5 = (RecyclerView) cVar.v0(R.id.rv_event_banner);
            p0.z.c.i.b(recyclerView5, "rv_event_banner");
            recyclerView5.setAdapter(bVar);
            return;
        }
        TextView textView3 = (TextView) this.a.v0(R.id.tv_header_event);
        p0.z.c.i.b(textView3, "tv_header_event");
        textView3.setVisibility(8);
        TextView textView4 = (TextView) this.a.v0(R.id.tv_lihat_semua_event);
        p0.z.c.i.b(textView4, "tv_lihat_semua_event");
        textView4.setVisibility(8);
        RecyclerView recyclerView6 = (RecyclerView) this.a.v0(R.id.rv_event_banner);
        p0.z.c.i.b(recyclerView6, "rv_event_banner");
        recyclerView6.setVisibility(8);
    }
}
