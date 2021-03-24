package o0.h.a.c.m;

import android.view.View;
import android.widget.AdapterView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.MaterialCalendarGridView;
import java.util.Iterator;
import o0.h.a.c.m.g;

public class u implements AdapterView.OnItemClickListener {
    public final /* synthetic */ MaterialCalendarGridView f;
    public final /* synthetic */ v g;

    public u(v vVar, MaterialCalendarGridView materialCalendarGridView) {
        this.g = vVar;
        this.f = materialCalendarGridView;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        t a = this.f.getAdapter();
        if (i >= a.a() && i <= a.c()) {
            g.f fVar = this.g.e;
            long longValue = this.f.getAdapter().getItem(i).longValue();
            g.d dVar = (g.d) fVar;
            if (g.this.b0.i.m(longValue)) {
                g.this.a0.u(longValue);
                Iterator<w<S>> it = g.this.Y.iterator();
                while (it.hasNext()) {
                    it.next().a(g.this.a0.t());
                }
                g.this.g0.getAdapter().a.b();
                RecyclerView recyclerView = g.this.f0;
                if (recyclerView != null) {
                    recyclerView.getAdapter().a.b();
                }
            }
        }
    }
}
