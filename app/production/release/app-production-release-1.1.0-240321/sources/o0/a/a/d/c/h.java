package o0.a.a.d.c;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.data.model.PerusahaanEvent;
import com.karumi.dexter.R;
import de.hdodenhof.circleimageview.CircleImageView;
import java.util.ArrayList;
import o0.d.a.b;
import o0.d.a.g;
import p0.t;
import p0.z.b.p;
import p0.z.c.i;

public final class h extends RecyclerView.g<a> {
    public ArrayList<PerusahaanEvent> c = new ArrayList<>();
    public final p<PerusahaanEvent, Integer, t> d;

    public static final class a extends RecyclerView.d0 {
        public a(View view) {
            super(view);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: p0.z.b.p<? super com.csdev.ekrutes.data.model.PerusahaanEvent, ? super java.lang.Integer, p0.t> */
    /* JADX WARN: Multi-variable type inference failed */
    public h(p<? super PerusahaanEvent, ? super Integer, t> pVar) {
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
            PerusahaanEvent perusahaanEvent = this.c.get(i);
            i.b(perusahaanEvent, "listData[position]");
            PerusahaanEvent perusahaanEvent2 = perusahaanEvent;
            p<PerusahaanEvent, Integer, t> pVar = this.d;
            if (pVar != null) {
                View view = aVar2.a;
                ((g) b.e(view.getContext()).p(perusahaanEvent2.getUrlLogo()).o(R.drawable.ic_img_profil_lowongan)).B((CircleImageView) view.findViewById(R.id.civ_perusahaan));
                TextView textView = (TextView) view.findViewById(R.id.tv_namaperusahaan);
                i.b(textView, "tv_namaperusahaan");
                textView.setText(perusahaanEvent2.getNamaPerusahaan());
                TextView textView2 = (TextView) view.findViewById(R.id.tv_bidangperusahaan);
                i.b(textView2, "tv_bidangperusahaan");
                textView2.setText(perusahaanEvent2.getBidangIndustri());
                ((ConstraintLayout) view.findViewById(R.id.cl_perusahaan_event)).setOnClickListener(new g(perusahaanEvent2, pVar, i));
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
            View m = o0.b.a.a.a.m(viewGroup, R.layout.item_perusahaan_event, viewGroup, false);
            i.b(m, "view");
            return new a(m);
        }
        i.f("parent");
        throw null;
    }
}
