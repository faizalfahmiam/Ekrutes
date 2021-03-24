package o0.a.a.d.h;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.data.model.Alamat;
import com.csdev.ekrutes.data.model.Lowongan;
import com.karumi.dexter.R;
import de.hdodenhof.circleimageview.CircleImageView;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import o0.d.a.b;
import o0.d.a.g;
import o0.d.a.h;
import p0.v.f;
import p0.z.b.p;
import p0.z.c.i;

public final class t extends RecyclerView.g<a> {
    public ArrayList<Lowongan> c = new ArrayList<>();
    public final p<Lowongan, Integer, p0.t> d;
    public final p<Lowongan, Boolean, p0.t> e;

    public static final class a extends RecyclerView.d0 {
        public a(View view) {
            super(view);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: p0.z.b.p<? super com.csdev.ekrutes.data.model.Lowongan, ? super java.lang.Integer, p0.t> */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: p0.z.b.p<? super com.csdev.ekrutes.data.model.Lowongan, ? super java.lang.Boolean, p0.t> */
    /* JADX WARN: Multi-variable type inference failed */
    public t(p<? super Lowongan, ? super Integer, p0.t> pVar, p<? super Lowongan, ? super Boolean, p0.t> pVar2) {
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
        int i2;
        TextView textView;
        int i3;
        h hVar;
        a aVar2 = aVar;
        if (aVar2 != null) {
            Lowongan lowongan = this.c.get(i);
            i.b(lowongan, "listLowongan[position]");
            Lowongan lowongan2 = lowongan;
            p<Lowongan, Integer, p0.t> pVar = this.d;
            p<Lowongan, Boolean, p0.t> pVar2 = this.e;
            if (pVar == null) {
                i.f("onItemClicked");
                throw null;
            } else if (pVar2 != null) {
                View view = aVar2.a;
                ((g) b.e(view.getContext()).o(lowongan2.getLogoPerusahaan()).j(R.drawable.ic_img_profil_lowongan)).B((CircleImageView) view.findViewById(R.id.civ_perusahaan));
                TextView textView2 = (TextView) view.findViewById(R.id.tv_bidang);
                i.b(textView2, "tv_bidang");
                textView2.setText(lowongan2.getJudul());
                TextView textView3 = (TextView) view.findViewById(R.id.tv_perusahaan);
                i.b(textView3, "tv_perusahaan");
                textView3.setText(lowongan2.getNamaPerusahaan());
                TextView textView4 = (TextView) view.findViewById(R.id.tv_tanggal_post);
                i.b(textView4, "tv_tanggal_post");
                textView4.setText(lowongan2.getTanggal());
                ArrayList arrayList = new ArrayList();
                if (lowongan2.getAlamat() != null) {
                    List<Alamat> alamat = lowongan2.getAlamat();
                    if (alamat != null) {
                        int size = alamat.size();
                        for (int i4 = 0; i4 < size; i4++) {
                            List<Alamat> alamat2 = lowongan2.getAlamat();
                            if (alamat2 != null) {
                                String namaKota = alamat2.get(i4).getNamaKota();
                                if (namaKota != null) {
                                    arrayList.add(namaKota);
                                }
                            } else {
                                i.e();
                                throw null;
                            }
                        }
                        String x = arrayList.size() > 0 ? f.x(arrayList, ",", null, null, 0, null, null, 62) : "-";
                        TextView textView5 = (TextView) view.findViewById(R.id.tv_penempatan);
                        i.b(textView5, "tv_penempatan");
                        textView5.setText(x);
                    } else {
                        i.e();
                        throw null;
                    }
                }
                Integer visibilityGaji = lowongan2.getVisibilityGaji();
                if (visibilityGaji == null || visibilityGaji.intValue() != 1 || lowongan2.getGajiDari() == null || lowongan2.getGajiSampai() == null) {
                    textView = (TextView) view.findViewById(R.id.tv_salary);
                    i.b(textView, "tv_salary");
                    i2 = 4;
                } else {
                    TextView textView6 = (TextView) view.findViewById(R.id.tv_salary);
                    StringBuilder r = o0.b.a.a.a.r(textView6, "tv_salary");
                    String valueOf = String.valueOf(lowongan2.getGajiDari());
                    DecimalFormat decimalFormat = new DecimalFormat("###,###,##0");
                    StringBuilder s = o0.b.a.a.a.s("Rp ");
                    s.append(decimalFormat.format(Double.parseDouble(valueOf)));
                    r.append(s.toString());
                    r.append(" - ");
                    String valueOf2 = String.valueOf(lowongan2.getGajiSampai());
                    DecimalFormat decimalFormat2 = new DecimalFormat("###,###,##0");
                    StringBuilder s2 = o0.b.a.a.a.s("Rp ");
                    s2.append(decimalFormat2.format(Double.parseDouble(valueOf2)));
                    r.append(s2.toString());
                    textView6.setText(r.toString());
                    textView = (TextView) view.findViewById(R.id.tv_salary);
                    i.b(textView, "tv_salary");
                    i2 = 0;
                }
                textView.setVisibility(i2);
                Integer isBookmark = lowongan2.isBookmark();
                if (isBookmark != null && isBookmark.intValue() == 1) {
                    hVar = b.e(view.getContext());
                    i3 = R.drawable.icon_bookmark_active;
                } else {
                    hVar = b.e(view.getContext());
                    i3 = R.drawable.icon_bookmark_grey;
                }
                hVar.n(Integer.valueOf(i3)).B((ImageView) view.findViewById(R.id.iv_bookmark));
                ((ImageView) view.findViewById(R.id.iv_bookmark)).setOnClickListener(new r(view, lowongan2, pVar2, pVar, i));
                ((ConstraintLayout) view.findViewById(R.id.cl_lowongan)).setOnClickListener(new s(lowongan2, pVar2, pVar, i));
            } else {
                i.f("onFavoriteClicked");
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
            View m = o0.b.a.a.a.m(viewGroup, R.layout.item_lowongan, viewGroup, false);
            i.b(m, "view");
            return new a(m);
        }
        i.f("parent");
        throw null;
    }
}
