package o0.a.a.d.h;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.data.model.ListEvent;
import com.karumi.dexter.R;
import java.util.ArrayList;
import o0.d.a.g;
import p0.t;
import p0.z.b.p;
import p0.z.c.i;

public final class b extends RecyclerView.g<a> {
    public ArrayList<ListEvent> c = new ArrayList<>();
    public final p<ListEvent, Integer, t> d;

    public static final class a extends RecyclerView.d0 {
        public a(View view) {
            super(view);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: p0.z.b.p<? super com.csdev.ekrutes.data.model.ListEvent, ? super java.lang.Integer, p0.t> */
    /* JADX WARN: Multi-variable type inference failed */
    public b(p<? super ListEvent, ? super Integer, t> pVar) {
        this.d = pVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int c() {
        return this.c.size();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$d0, int] */
    @Override // androidx.recyclerview.widget.RecyclerView.g
    public void f(a aVar, int i) {
        a aVar2 = aVar;
        if (aVar2 != null) {
            ListEvent listEvent = this.c.get(i);
            i.b(listEvent, "listEvent[position]");
            ListEvent listEvent2 = listEvent;
            p<ListEvent, Integer, t> pVar = this.d;
            if (pVar != null) {
                View view = aVar2.a;
                ((g) o0.d.a.b.f(view).p(listEvent2.getGambarHeader()).o(R.color.colorPrimary)).B((ImageView) view.findViewById(R.id.iv_banner));
                ((CardView) view.findViewById(R.id.cv_banner)).setOnClickListener(new a(listEvent2, pVar, i));
                return;
            }
            i.f("onItemClicked");
            throw null;
        }
        i.f("holder");
        throw null;
    }

    /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$d0' to match base method */
    @Override // androidx.recyclerview.widget.RecyclerView.g
    public a g(ViewGroup viewGroup, int i) {
        if (viewGroup != null) {
            View m = o0.b.a.a.a.m(viewGroup, R.layout.item_banner_home, viewGroup, false);
            i.b(m, "view");
            return new a(m);
        }
        i.f("parent");
        throw null;
    }
}
