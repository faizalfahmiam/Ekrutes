package m0.a.a.d.f.h;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.data.model.Facet;
import java.util.ArrayList;
import n0.z.c.i;

public final class a extends RecyclerView.g<C0019a> {
    public ArrayList<Facet> c = new ArrayList<>();

    /* renamed from: m0.a.a.d.f.h.a$a  reason: collision with other inner class name */
    public static final class C0019a extends RecyclerView.d0 {
        public C0019a(View view) {
            super(view);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int c() {
        return this.c.size();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$d0, int] */
    @Override // androidx.recyclerview.widget.RecyclerView.g
    public void f(C0019a aVar, int i) {
        C0019a aVar2 = aVar;
        Integer num = null;
        if (aVar2 != null) {
            Facet facet = this.c.get(i);
            i.b(facet, "listData[position]");
            Facet facet2 = facet;
            View view = aVar2.a;
            TextView textView = (TextView) view.findViewById(2131362498);
            i.b(textView, "tv_facet");
            textView.setText(facet2.getNamaFacet1());
            String skor = facet2.getSkor();
            Double valueOf = skor != null ? Double.valueOf(Double.parseDouble(skor)) : null;
            if (valueOf != null) {
                num = Integer.valueOf((int) valueOf.doubleValue());
            }
            TextView textView2 = (TextView) view.findViewById(2131362574);
            StringBuilder r = m0.b.a.a.a.r(textView2, "tv_score_facet");
            r.append(String.valueOf(num));
            r.append(" / ");
            r.append(String.valueOf(facet2.getBobotMaksimum()));
            textView2.setText(r.toString());
            ProgressBar progressBar = (ProgressBar) view.findViewById(2131362318);
            i.b(progressBar, "pb_facet");
            Integer bobotMaksimum = facet2.getBobotMaksimum();
            progressBar.setMax(bobotMaksimum != null ? bobotMaksimum.intValue() : 0);
            if (num != null) {
                ProgressBar progressBar2 = (ProgressBar) view.findViewById(2131362318);
                i.b(progressBar2, "pb_facet");
                progressBar2.setProgress(num.intValue());
                return;
            }
            return;
        }
        i.f("holder");
        throw null;
    }

    /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$d0' to match base method */
    @Override // androidx.recyclerview.widget.RecyclerView.g
    public C0019a g(ViewGroup viewGroup, int i) {
        if (viewGroup != null) {
            View m = m0.b.a.a.a.m(viewGroup, 2131558465, viewGroup, false);
            i.b(m, "view");
            return new C0019a(m);
        }
        i.f("parent");
        throw null;
    }
}
