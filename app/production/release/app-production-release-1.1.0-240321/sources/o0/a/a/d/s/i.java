package o0.a.a.d.s;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.data.model.UndanganTes;
import com.karumi.dexter.R;
import java.util.ArrayList;
import java.util.List;
import o0.a.a.e.e;
import p0.d0.g;
import p0.t;
import p0.z.b.p;

public final class i extends RecyclerView.g<a> {
    public ArrayList<UndanganTes> c = new ArrayList<>();
    public final p<UndanganTes, Integer, t> d;

    public static final class a extends RecyclerView.d0 {
        public a(View view) {
            super(view);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: p0.z.b.p<? super com.csdev.ekrutes.data.model.UndanganTes, ? super java.lang.Integer, p0.t> */
    /* JADX WARN: Multi-variable type inference failed */
    public i(p<? super UndanganTes, ? super Integer, t> pVar) {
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
            UndanganTes undanganTes = this.c.get(i);
            p0.z.c.i.b(undanganTes, "listTes[position]");
            UndanganTes undanganTes2 = undanganTes;
            p<UndanganTes, Integer, t> pVar = this.d;
            if (pVar != null) {
                View view = aVar2.a;
                TextView textView = (TextView) view.findViewById(R.id.tv_judul_undangan_tes);
                p0.z.c.i.b(textView, "tv_judul_undangan_tes");
                textView.setText(undanganTes2.getJudul());
                TextView textView2 = (TextView) view.findViewById(R.id.tv_instans_undang_tes);
                p0.z.c.i.b(textView2, "tv_instans_undang_tes");
                textView2.setText(undanganTes2.getNamaPerusahaan());
                List z = g.z((CharSequence) g.z(undanganTes2.getWaktuDiundang(), new String[]{" "}, false, 0, 6).get(0), new String[]{"-"}, false, 0, 6);
                String a2 = e.a((String) z.get(1));
                TextView textView3 = (TextView) view.findViewById(R.id.tv_tanggal_undangan_tes);
                StringBuilder r = o0.b.a.a.a.r(textView3, "tv_tanggal_undangan_tes");
                r.append((String) z.get(2));
                r.append(' ');
                r.append(a2);
                textView3.setText(r.toString());
                ((ConstraintLayout) view.findViewById(R.id.cl_undangan_tes)).setOnClickListener(new h(view, undanganTes2, pVar, i));
                return;
            }
            p0.z.c.i.f("onItemClicked");
            throw null;
        }
        p0.z.c.i.f("holder");
        throw null;
    }

    /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$d0' to match base method */
    @Override // androidx.recyclerview.widget.RecyclerView.g
    public a g(ViewGroup viewGroup, int i) {
        if (viewGroup != null) {
            View m = o0.b.a.a.a.m(viewGroup, R.layout.item_undangan_tes, viewGroup, false);
            p0.z.c.i.b(m, "view");
            return new a(m);
        }
        p0.z.c.i.f("parent");
        throw null;
    }
}
