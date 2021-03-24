package m0.a.a.d.o;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.data.model.HistoryTes;
import java.util.ArrayList;
import java.util.List;
import m0.a.a.e.e;
import n0.d0.g;
import n0.z.c.i;

public final class a extends RecyclerView.g<C0022a> {
    public ArrayList<HistoryTes> c = new ArrayList<>();

    /* renamed from: m0.a.a.d.o.a$a  reason: collision with other inner class name */
    public static final class C0022a extends RecyclerView.d0 {
        public C0022a(View view) {
            super(view);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int c() {
        return this.c.size();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$d0, int] */
    @Override // androidx.recyclerview.widget.RecyclerView.g
    public void f(C0022a aVar, int i) {
        C0022a aVar2 = aVar;
        if (aVar2 != null) {
            HistoryTes historyTes = this.c.get(i);
            i.b(historyTes, "listTes[position]");
            HistoryTes historyTes2 = historyTes;
            View view = aVar2.a;
            TextView textView = (TextView) view.findViewById(2131362525);
            i.b(textView, "tv_judul_tes");
            textView.setText(historyTes2.getJudul());
            List z = g.z((CharSequence) g.z(historyTes2.getWaktuSelesaiDikerjakan(), new String[]{" "}, false, 0, 6).get(0), new String[]{"-"}, false, 0, 6);
            TextView textView2 = (TextView) view.findViewById(2131362591);
            StringBuilder r = m0.b.a.a.a.r(textView2, "tv_tanggal_dikerjakan");
            r.append(e.a((String) m0.b.a.a.a.x(r, (String) z.get(2), " ", z, 1)));
            r.append(" ");
            r.append((String) z.get(0));
            textView2.setText(r.toString());
            return;
        }
        i.f("holder");
        throw null;
    }

    /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$d0' to match base method */
    @Override // androidx.recyclerview.widget.RecyclerView.g
    public C0022a g(ViewGroup viewGroup, int i) {
        if (viewGroup != null) {
            View m = m0.b.a.a.a.m(viewGroup, 2131558467, viewGroup, false);
            i.b(m, "view");
            return new C0022a(m);
        }
        i.f("parent");
        throw null;
    }
}
