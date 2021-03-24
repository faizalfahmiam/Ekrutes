package o0.a.a.d.f.a1;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.data.model.Pengalaman;
import com.karumi.dexter.R;
import java.text.DecimalFormat;
import java.util.ArrayList;
import p0.q;
import p0.t;
import p0.z.b.p;
import p0.z.c.i;

public final class f extends RecyclerView.g<a> {
    public ArrayList<Pengalaman> c = new ArrayList<>();
    public final p<Pengalaman, Integer, t> d;
    public final p<Pengalaman, Integer, t> e;

    public static final class a extends RecyclerView.d0 {
        public a(View view) {
            super(view);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: p0.z.b.p<? super com.csdev.ekrutes.data.model.Pengalaman, ? super java.lang.Integer, p0.t> */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: p0.z.b.p<? super com.csdev.ekrutes.data.model.Pengalaman, ? super java.lang.Integer, p0.t> */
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
                TextView textView3 = (TextView) view.findViewById(R.id.tv_nama_perusahaan);
                i.b(textView3, "tv_nama_perusahaan");
                textView3.setText(pengalaman2.getNamaPerusahaan());
                Integer idPosisi = pengalaman2.getIdPosisi();
                if (idPosisi != null && idPosisi.intValue() == 0) {
                    textView = (TextView) view.findViewById(R.id.tv_posisi);
                    i.b(textView, "tv_posisi");
                    str = pengalaman2.getCustomJabatan();
                } else {
                    textView = (TextView) view.findViewById(R.id.tv_posisi);
                    i.b(textView, "tv_posisi");
                    str = pengalaman2.getPosisiKerja();
                }
                textView.setText(str);
                if (pengalaman2.getNominal() != null) {
                    textView2 = (TextView) view.findViewById(R.id.tv_gaji);
                    i.b(textView2, "tv_gaji");
                    String nominal = pengalaman2.getNominal();
                    if (nominal != null) {
                        DecimalFormat decimalFormat = new DecimalFormat("###,###,##0");
                        sb = o0.b.a.a.a.s("Rp ");
                        str2 = decimalFormat.format(Double.parseDouble(nominal));
                    } else {
                        throw new q("null cannot be cast to non-null type kotlin.String");
                    }
                } else {
                    textView2 = (TextView) view.findViewById(R.id.tv_gaji);
                    i.b(textView2, "tv_gaji");
                    DecimalFormat decimalFormat2 = new DecimalFormat("###,###,##0");
                    sb = o0.b.a.a.a.s("Rp ");
                    str2 = decimalFormat2.format(Double.parseDouble("0"));
                }
                sb.append(str2);
                textView2.setText(sb.toString());
                TextView textView4 = (TextView) view.findViewById(R.id.tv_deskripsi);
                i.b(textView4, "tv_deskripsi");
                textView4.setText(pengalaman2.getDeskripsi());
                ((ConstraintLayout) view.findViewById(R.id.cl_pengalaman)).setOnClickListener(new l0(0, i, pengalaman2, pVar, pVar2));
                ((TextView) view.findViewById(R.id.btn_hapus)).setOnClickListener(new l0(1, i, pengalaman2, pVar, pVar2));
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
            View m = o0.b.a.a.a.m(viewGroup, R.layout.item_pengalaman, viewGroup, false);
            i.b(m, "view");
            return new a(m);
        }
        i.f("parent");
        throw null;
    }
}
