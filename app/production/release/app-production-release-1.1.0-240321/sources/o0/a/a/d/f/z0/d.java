package o0.a.a.d.f.z0;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.data.model.Pendidikan;
import com.karumi.dexter.R;
import java.util.ArrayList;
import p0.t;
import p0.z.b.p;
import p0.z.c.i;

public final class d extends RecyclerView.g<a> {
    public ArrayList<Pendidikan> c = new ArrayList<>();
    public boolean d;
    public final p<Pendidikan, Integer, t> e;
    public final p<Pendidikan, Integer, t> f;

    public static final class a extends RecyclerView.d0 {
        public a(View view) {
            super(view);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: p0.z.b.p<? super com.csdev.ekrutes.data.model.Pendidikan, ? super java.lang.Integer, p0.t> */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: p0.z.b.p<? super com.csdev.ekrutes.data.model.Pendidikan, ? super java.lang.Integer, p0.t> */
    /* JADX WARN: Multi-variable type inference failed */
    public d(p<? super Pendidikan, ? super Integer, t> pVar, p<? super Pendidikan, ? super Integer, t> pVar2) {
        this.e = pVar;
        this.f = pVar2;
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
            Pendidikan pendidikan = this.c.get(i);
            i.b(pendidikan, "listPendidikan[position]");
            Pendidikan pendidikan2 = pendidikan;
            p<Pendidikan, Integer, t> pVar = this.e;
            p<Pendidikan, Integer, t> pVar2 = this.f;
            boolean z = this.d;
            if (pVar == null) {
                i.f("onItemClicked");
                throw null;
            } else if (pVar2 != null) {
                View view = aVar2.a;
                TextView textView = (TextView) view.findViewById(R.id.tv_hapus);
                i.b(textView, "tv_hapus");
                textView.setVisibility(z ? 0 : 8);
                TextView textView2 = (TextView) view.findViewById(R.id.tv_kampus);
                i.b(textView2, "tv_kampus");
                textView2.setText(pendidikan2.getNamaInstitusi());
                TextView textView3 = (TextView) view.findViewById(R.id.tv_tahunlulus);
                i.b(textView3, "tv_tahunlulus");
                textView3.setText(pendidikan2.getTahunKelulusan());
                TextView textView4 = (TextView) view.findViewById(R.id.tv_bidang);
                i.b(textView4, "tv_bidang");
                textView4.setText(pendidikan2.getNamaProgramstudi());
                ((ConstraintLayout) view.findViewById(R.id.cl_pendidikan)).setOnClickListener(new e(0, i, pendidikan2, pVar, pVar2, z));
                ((TextView) view.findViewById(R.id.tv_hapus)).setOnClickListener(new e(1, i, pendidikan2, pVar, pVar2, z));
            } else {
                i.f("onDeleteClicked");
                throw null;
            }
        } else {
            i.f("holder");
            throw null;
        }
    }

    /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$d0' to match base method */
    @Override // androidx.recyclerview.widget.RecyclerView.g
    public a g(ViewGroup viewGroup, int i) {
        if (viewGroup != null) {
            View m = o0.b.a.a.a.m(viewGroup, R.layout.item_pendidikan, viewGroup, false);
            i.b(m, "view");
            return new a(m);
        }
        i.f("parent");
        throw null;
    }
}
