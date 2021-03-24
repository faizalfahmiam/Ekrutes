package o0.a.a.d.l;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.data.model.LowonganEvent;
import com.karumi.dexter.R;
import de.hdodenhof.circleimageview.CircleImageView;
import java.util.ArrayList;
import o0.d.a.b;
import p0.q;
import p0.t;
import p0.z.b.p;
import p0.z.c.i;

public final class g extends RecyclerView.g<a> {
    public ArrayList<LowonganEvent> c = new ArrayList<>();
    public final p<LowonganEvent, Integer, t> d;

    public static final class a extends RecyclerView.d0 {
        public a(View view) {
            super(view);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: p0.z.b.p<? super com.csdev.ekrutes.data.model.LowonganEvent, ? super java.lang.Integer, p0.t> */
    /* JADX WARN: Multi-variable type inference failed */
    public g(p<? super LowonganEvent, ? super Integer, t> pVar) {
        this.d = pVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int c() {
        return this.c.size();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$d0, int] */
    @Override // androidx.recyclerview.widget.RecyclerView.g
    public void f(a aVar, int i) {
        String str;
        TextView textView;
        a aVar2 = aVar;
        Boolean bool = null;
        if (aVar2 != null) {
            LowonganEvent lowonganEvent = this.c.get(i);
            i.b(lowonganEvent, "listData[position]");
            LowonganEvent lowonganEvent2 = lowonganEvent;
            p<LowonganEvent, Integer, t> pVar = this.d;
            if (pVar != null) {
                View view = aVar2.a;
                b.e(view.getContext()).p(lowonganEvent2.getLogoPerusahaan()).B((CircleImageView) view.findViewById(R.id.civ_perusahaan));
                TextView textView2 = (TextView) view.findViewById(R.id.tv_namalowongan);
                i.b(textView2, "tv_namalowongan");
                textView2.setText(lowonganEvent2.getJudul());
                if (lowonganEvent2.getLokasiLowongan() != null) {
                    String lokasiLowongan = lowonganEvent2.getLokasiLowongan();
                    if (lokasiLowongan != null) {
                        bool = Boolean.valueOf(lokasiLowongan.length() > 0);
                    }
                    if (bool == null) {
                        throw new q("null cannot be cast to non-null type kotlin.Boolean");
                    } else if (bool.booleanValue()) {
                        textView = (TextView) view.findViewById(R.id.tv_lokasilowongan);
                        i.b(textView, "tv_lokasilowongan");
                        str = lowonganEvent2.getLokasiLowongan();
                        textView.setText(str);
                        ((ConstraintLayout) view.findViewById(R.id.cl_lowongan_event)).setOnClickListener(new f(lowonganEvent2, pVar, i));
                        return;
                    }
                }
                textView = (TextView) view.findViewById(R.id.tv_lokasilowongan);
                i.b(textView, "tv_lokasilowongan");
                str = "-";
                textView.setText(str);
                ((ConstraintLayout) view.findViewById(R.id.cl_lowongan_event)).setOnClickListener(new f(lowonganEvent2, pVar, i));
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
            View m = o0.b.a.a.a.m(viewGroup, R.layout.item_lowongan_event, viewGroup, false);
            i.b(m, "view");
            return new a(m);
        }
        i.f("parent");
        throw null;
    }
}
