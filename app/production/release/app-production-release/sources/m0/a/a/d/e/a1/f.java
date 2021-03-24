package m0.a.a.d.e.a1;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.data.model.Pengalaman;
import java.text.DecimalFormat;
import java.util.ArrayList;
import n0.q;
import n0.t;
import n0.z.b.p;
import n0.z.c.i;

public final class f extends RecyclerView.g<a> {
    public ArrayList<Pengalaman> c = new ArrayList<>();
    public final p<Pengalaman, Integer, t> d;
    public final p<Pengalaman, Integer, t> e;

    public static final class a extends RecyclerView.d0 {
        public a(View view) {
            super(view);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: n0.z.b.p<? super com.csdev.ekrutes.data.model.Pengalaman, ? super java.lang.Integer, n0.t> */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: n0.z.b.p<? super com.csdev.ekrutes.data.model.Pengalaman, ? super java.lang.Integer, n0.t> */
    /* JADX WARN: Multi-variable type inference failed */
    public f(p<? super Pengalaman, ? super Integer, t> pVar, p<? super Pengalaman, ? super Integer, t> pVar2) {
        this.d = pVar;
        this.e = pVar2;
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
        String str2;
        StringBuilder sb;
        TextView textView2;
        a aVar2 = aVar;
        if (aVar2 != null) {
            Pengalaman pengalaman = this.c.get(i);
            i.b(pengalaman, "listPengalaman[position]");
            Pengalaman pengalaman2 = pengalaman;
            p<Pengalaman, Integer, t> pVar = this.d;
            p<Pengalaman, Integer, t> pVar2 = this.e;
            if (pVar == null) {
                i.f("onItemClicked");
                throw null;
            } else if (pVar2 != null) {
                View view = aVar2.a;
                TextView textView3 = (TextView) view.findViewById(2131362557);
                i.b(textView3, "tv_nama_perusahaan");
                textView3.setText(pengalaman2.getNamaPerusahaan());
                Integer idPosisi = pengalaman2.getIdPosisi();
                if (idPosisi != null && idPosisi.intValue() == 0) {
                    textView = (TextView) view.findViewById(2131362568);
                    i.b(textView, "tv_posisi");
                    str = pengalaman2.getCustomJabatan();
                } else {
                    textView = (TextView) view.findViewById(2131362568);
                    i.b(textView, "tv_posisi");
                    str = pengalaman2.getPosisiKerja();
                }
                textView.setText(str);
                if (pengalaman2.getNominal() != null) {
                    textView2 = (TextView) view.findViewById(2131362500);
                    i.b(textView2, "tv_gaji");
                    String nominal = pengalaman2.getNominal();
                    if (nominal != null) {
                        DecimalFormat decimalFormat = new DecimalFormat("###,###,##0");
                        sb = m0.b.a.a.a.s("Rp ");
                        str2 = decimalFormat.format(Double.parseDouble(nominal));
                    } else {
                        throw new q("null cannot be cast to non-null type kotlin.String");
                    }
                } else {
                    textView2 = (TextView) view.findViewById(2131362500);
                    i.b(textView2, "tv_gaji");
                    DecimalFormat decimalFormat2 = new DecimalFormat("###,###,##0");
                    sb = m0.b.a.a.a.s("Rp ");
                    str2 = decimalFormat2.format(Double.parseDouble("0"));
                }
                sb.append(str2);
                textView2.setText(sb.toString());
                TextView textView4 = (TextView) view.findViewById(2131362494);
                i.b(textView4, "tv_deskripsi");
                textView4.setText(pengalaman2.getDeskripsi());
                ((ConstraintLayout) view.findViewById(2131361989)).setOnClickListener(new j0(0, i, pengalaman2, pVar, pVar2));
                ((TextView) view.findViewById(2131361901)).setOnClickListener(new j0(1, i, pengalaman2, pVar, pVar2));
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
            View m = m0.b.a.a.a.m(viewGroup, 2131558475, viewGroup, false);
            i.b(m, "view");
            return new a(m);
        }
        i.f("parent");
        throw null;
    }
}
