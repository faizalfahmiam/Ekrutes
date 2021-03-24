package o0.a.a.d.r;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.data.model.HistoryTes;
import com.karumi.dexter.R;
import java.util.ArrayList;
import java.util.List;
import o0.a.a.e.e;
import p0.d0.g;
import p0.z.c.i;

public final class a extends RecyclerView.g<C0036a> {
    public ArrayList<HistoryTes> c = new ArrayList<>();

    /* renamed from: o0.a.a.d.r.a$a  reason: collision with other inner class name */
    public static final class C0036a extends RecyclerView.d0 {
        public C0036a(View view) {
            super(view);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int c() {
        return this.c.size();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$d0, int] */
    @Override // androidx.recyclerview.widget.RecyclerView.g
    public void f(C0036a aVar, int i) {
        C0036a aVar2 = aVar;
        if (aVar2 != null) {
            HistoryTes historyTes = this.c.get(i);
            i.b(historyTes, "listTes[position]");
            HistoryTes historyTes2 = historyTes;
            View view = aVar2.a;
            TextView textView = (TextView) view.findViewById(R.id.tv_judul_tes);
            i.b(textView, "tv_judul_tes");
            textView.setText(historyTes2.getJudul());
            List z = g.z((CharSequence) g.z(historyTes2.getWaktuSelesaiDikerjakan(), new String[]{" "}, false, 0, 6).get(0), new String[]{"-"}, false, 0, 6);
            TextView textView2 = (TextView) view.findViewById(R.id.tv_tanggal_dikerjakan);
            StringBuilder r = o0.b.a.a.a.r(textView2, "tv_tanggal_dikerjakan");
            r.append(e.a((String) o0.b.a.a.a.x(r, (String) z.get(2), " ", z, 1)));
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
    public C0036a g(ViewGroup viewGroup, int i) {
        if (viewGroup != null) {
            View m = o0.b.a.a.a.m(viewGroup, R.layout.item_history, viewGroup, false);
            i.b(m, "view");
            return new C0036a(m);
        }
        i.f("parent");
        throw null;
    }
}
