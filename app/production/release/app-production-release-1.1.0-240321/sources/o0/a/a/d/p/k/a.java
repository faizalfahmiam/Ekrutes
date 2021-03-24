package o0.a.a.d.p.k;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.data.model.BahasaProfile;
import com.karumi.dexter.R;
import java.util.ArrayList;
import p0.t;
import p0.z.b.p;
import p0.z.c.i;

public final class a extends RecyclerView.g<C0035a> {
    public ArrayList<BahasaProfile> c = new ArrayList<>();
    public final p<BahasaProfile, Integer, t> d;

    /* renamed from: o0.a.a.d.p.k.a$a  reason: collision with other inner class name */
    public static final class C0035a extends RecyclerView.d0 {
        public C0035a(View view) {
            super(view);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: p0.z.b.p<? super com.csdev.ekrutes.data.model.BahasaProfile, ? super java.lang.Integer, p0.t> */
    /* JADX WARN: Multi-variable type inference failed */
    public a(p<? super BahasaProfile, ? super Integer, t> pVar) {
        this.d = pVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int c() {
        return this.c.size();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$d0, int] */
    @Override // androidx.recyclerview.widget.RecyclerView.g
    public void f(C0035a aVar, int i) {
        C0035a aVar2 = aVar;
        if (aVar2 != null) {
            BahasaProfile bahasaProfile = this.c.get(i);
            i.b(bahasaProfile, "listBahasa[position]");
            BahasaProfile bahasaProfile2 = bahasaProfile;
            if (this.d != null) {
                View view = aVar2.a;
                TextView textView = (TextView) view.findViewById(R.id.tv_hapus);
                i.b(textView, "tv_hapus");
                textView.setVisibility(8);
                TextView textView2 = (TextView) view.findViewById(R.id.tv_nama_bahasa);
                i.b(textView2, "tv_nama_bahasa");
                textView2.setText(bahasaProfile2.getNamaBahasa());
                ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.pb_lisan);
                i.b(progressBar, "pb_lisan");
                progressBar.setProgress(Integer.parseInt(bahasaProfile2.getScoreLisan()));
                ProgressBar progressBar2 = (ProgressBar) view.findViewById(R.id.pb_tulisan);
                i.b(progressBar2, "pb_tulisan");
                progressBar2.setProgress(Integer.parseInt(bahasaProfile2.getScoreTulisan()));
                TextView textView3 = (TextView) view.findViewById(R.id.tv_score_lisan);
                i.b(textView3, "tv_score_lisan");
                textView3.setText(bahasaProfile2.getScoreLisan());
                TextView textView4 = (TextView) view.findViewById(R.id.tv_score_tulisan);
                i.b(textView4, "tv_score_tulisan");
                textView4.setText(bahasaProfile2.getScoreTulisan());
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
    public C0035a g(ViewGroup viewGroup, int i) {
        if (viewGroup != null) {
            View m = o0.b.a.a.a.m(viewGroup, R.layout.item_bahasa, viewGroup, false);
            i.b(m, "view");
            return new C0035a(m);
        }
        i.f("parent");
        throw null;
    }
}
