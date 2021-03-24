package m0.a.a.d.a;

import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.data.model.Alamat;
import com.csdev.ekrutes.data.model.Lowongan;
import com.csdev.ekrutes.industriui.bookmarktalent.BookmarkViewModel;
import de.hdodenhof.circleimageview.CircleImageView;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import m0.d.a.b;
import m0.d.a.g;
import n0.v.f;
import n0.z.c.i;
import n0.z.c.t;

public final class c extends RecyclerView.g<a> {
    public final ArrayList<Lowongan> c;
    public final BookmarkViewModel d;

    public static final class a extends RecyclerView.d0 {
        public a(View view) {
            super(view);
        }
    }

    public c(ArrayList<Lowongan> arrayList, BookmarkViewModel bookmarkViewModel) {
        if (bookmarkViewModel != null) {
            this.c = arrayList;
            this.d = bookmarkViewModel;
            return;
        }
        i.f("viewModel");
        throw null;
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
            Lowongan lowongan = this.c.get(i);
            i.b(lowongan, "lowongan[position]");
            Lowongan lowongan2 = lowongan;
            BookmarkViewModel bookmarkViewModel = this.d;
            if (bookmarkViewModel != null) {
                View view = aVar2.a;
                i.b(view, "itemView");
                TextView textView = (TextView) view.findViewById(2131362485);
                i.b(textView, "itemView.tv_bidang");
                textView.setText(lowongan2.getJudul());
                View view2 = aVar2.a;
                i.b(view2, "itemView");
                TextView textView2 = (TextView) view2.findViewById(2131362567);
                i.b(textView2, "itemView.tv_perusahaan");
                textView2.setText(lowongan2.getNamaPerusahaan());
                View view3 = aVar2.a;
                i.b(view3, "itemView");
                TextView textView3 = (TextView) view3.findViewById(2131362592);
                i.b(textView3, "itemView.tv_tanggal_post");
                textView3.setText(lowongan2.getTanggal());
                ArrayList arrayList = new ArrayList();
                List<Alamat> alamat = lowongan2.getAlamat();
                if (alamat != null) {
                    int size = alamat.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        List<Alamat> alamat2 = lowongan2.getAlamat();
                        if (alamat2 != null) {
                            String namaKota = alamat2.get(i2).getNamaKota();
                            if (namaKota != null) {
                                arrayList.add(namaKota);
                            }
                        } else {
                            i.e();
                            throw null;
                        }
                    }
                    String x = arrayList.size() > 0 ? f.x(arrayList, ",", null, null, 0, null, null, 62) : "-";
                    View view4 = aVar2.a;
                    i.b(view4, "itemView");
                    TextView textView4 = (TextView) view4.findViewById(2131362565);
                    i.b(textView4, "itemView.tv_penempatan");
                    textView4.setText(x);
                    View view5 = aVar2.a;
                    i.b(view5, "itemView");
                    TextView textView5 = (TextView) view5.findViewById(2131362573);
                    StringBuilder r = m0.b.a.a.a.r(textView5, "itemView.tv_salary");
                    String valueOf = String.valueOf(lowongan2.getGajiDari());
                    DecimalFormat decimalFormat = new DecimalFormat("###,###,##0");
                    StringBuilder s = m0.b.a.a.a.s("Rp ");
                    s.append(decimalFormat.format(Double.parseDouble(valueOf)));
                    r.append(s.toString());
                    r.append(" - ");
                    String valueOf2 = String.valueOf(lowongan2.getGajiSampai());
                    DecimalFormat decimalFormat2 = new DecimalFormat("###,###,##0");
                    StringBuilder s2 = m0.b.a.a.a.s("Rp ");
                    s2.append(decimalFormat2.format(Double.parseDouble(valueOf2)));
                    r.append(s2.toString());
                    textView5.setText(r.toString());
                    View view6 = aVar2.a;
                    i.b(view6, "itemView");
                    CircleImageView circleImageView = (CircleImageView) view6.findViewById(2131361945);
                    i.b(circleImageView, "itemView.civ_perusahaan");
                    View view7 = aVar2.a;
                    i.b(view7, "itemView");
                    ((g) b.e(circleImageView.getContext()).o(lowongan2.getLogoPerusahaan()).j(2131230910)).B((CircleImageView) view7.findViewById(2131361945));
                    t tVar = new t();
                    T t = (T) lowongan2.isBookmark();
                    tVar.f = t;
                    if (t != null && t.intValue() == 1) {
                        View view8 = aVar2.a;
                        i.b(view8, "itemView");
                        ImageView imageView = (ImageView) view8.findViewById(2131362193);
                        i.b(imageView, "itemView.iv_bookmark");
                        g<Drawable> n = b.e(imageView.getContext()).n(2131230925);
                        View view9 = aVar2.a;
                        i.b(view9, "itemView");
                        n.B((ImageView) view9.findViewById(2131362193));
                    }
                    View view10 = aVar2.a;
                    i.b(view10, "itemView");
                    ((ImageView) view10.findViewById(2131362193)).setOnClickListener(new a(aVar2, tVar, bookmarkViewModel, lowongan2));
                    aVar2.a.setOnClickListener(new b(aVar2, lowongan2));
                    return;
                }
                i.e();
                throw null;
            }
            i.f("viewModel");
            throw null;
        }
        i.f("holder");
        throw null;
    }

    /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$d0' to match base method */
    @Override // androidx.recyclerview.widget.RecyclerView.g
    public a g(ViewGroup viewGroup, int i) {
        if (viewGroup != null) {
            View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(2131558472, viewGroup, false);
            i.b(inflate, "LayoutInflater.from(pare…      false\n            )");
            return new a(inflate);
        }
        i.f("parent");
        throw null;
    }
}
