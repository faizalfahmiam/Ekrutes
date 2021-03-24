package o0.a.a.d.p.k;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.data.model.PengalamanProfile;
import com.karumi.dexter.R;
import java.text.DecimalFormat;
import java.util.ArrayList;
import p0.t;
import p0.z.b.p;
import p0.z.c.i;

public final class e extends RecyclerView.g<a> {
    public ArrayList<PengalamanProfile> c = new ArrayList<>();
    public final p<PengalamanProfile, Integer, t> d;

    public static final class a extends RecyclerView.d0 {
        public a(View view) {
            super(view);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: p0.z.b.p<? super com.csdev.ekrutes.data.model.PengalamanProfile, ? super java.lang.Integer, p0.t> */
    /* JADX WARN: Multi-variable type inference failed */
    public e(p<? super PengalamanProfile, ? super Integer, t> pVar) {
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
            PengalamanProfile pengalamanProfile = this.c.get(i);
            i.b(pengalamanProfile, "listPengalaman[position]");
            PengalamanProfile pengalamanProfile2 = pengalamanProfile;
            if (this.d != null) {
                View view = aVar2.a;
                TextView textView = (TextView) view.findViewById(R.id.btn_hapus);
                i.b(textView, "btn_hapus");
                textView.setVisibility(8);
                TextView textView2 = (TextView) view.findViewById(R.id.tv_nama_perusahaan);
                i.b(textView2, "tv_nama_perusahaan");
                textView2.setText(pengalamanProfile2.getNamaPerusahaan());
                TextView textView3 = (TextView) view.findViewById(R.id.tv_posisi);
                i.b(textView3, "tv_posisi");
                textView3.setText(pengalamanProfile2.getPosisiKerja());
                if (pengalamanProfile2.getNominal() != null) {
                    TextView textView4 = (TextView) view.findViewById(R.id.tv_gaji);
                    i.b(textView4, "tv_gaji");
                    String nominal = pengalamanProfile2.getNominal();
                    if (nominal != null) {
                        DecimalFormat decimalFormat = new DecimalFormat("###,###,##0");
                        StringBuilder s = o0.b.a.a.a.s("Rp ");
                        s.append(decimalFormat.format(Double.parseDouble(nominal)));
                        textView4.setText(s.toString());
                    } else {
                        i.f("nominal");
                        throw null;
                    }
                } else {
                    TextView textView5 = (TextView) view.findViewById(R.id.tv_gaji);
                    i.b(textView5, "tv_gaji");
                    DecimalFormat decimalFormat2 = new DecimalFormat("###,###,##0");
                    StringBuilder s2 = o0.b.a.a.a.s("Rp ");
                    s2.append(decimalFormat2.format(Double.parseDouble("0")));
                    textView5.setText(s2.toString());
                }
                TextView textView6 = (TextView) view.findViewById(R.id.tv_deskripsi);
                i.b(textView6, "tv_deskripsi");
                textView6.setText(pengalamanProfile2.getDeskripsi());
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
            View m = o0.b.a.a.a.m(viewGroup, R.layout.item_pengalaman, viewGroup, false);
            i.b(m, "view");
            return new a(m);
        }
        i.f("parent");
        throw null;
    }
}
