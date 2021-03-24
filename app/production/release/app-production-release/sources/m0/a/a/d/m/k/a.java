package m0.a.a.d.m.k;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.data.model.BahasaProfile;
import java.util.ArrayList;
import n0.t;
import n0.z.b.p;
import n0.z.c.i;

public final class a extends RecyclerView.g<C0021a> {
    public ArrayList<BahasaProfile> c = new ArrayList<>();
    public final p<BahasaProfile, Integer, t> d;

    /* renamed from: m0.a.a.d.m.k.a$a  reason: collision with other inner class name */
    public static final class C0021a extends RecyclerView.d0 {
        public C0021a(View view) {
            super(view);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: n0.z.b.p<? super com.csdev.ekrutes.data.model.BahasaProfile, ? super java.lang.Integer, n0.t> */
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
    public void f(C0021a aVar, int i) {
        C0021a aVar2 = aVar;
        if (aVar2 != null) {
            BahasaProfile bahasaProfile = this.c.get(i);
            i.b(bahasaProfile, "listBahasa[position]");
            BahasaProfile bahasaProfile2 = bahasaProfile;
            if (this.d != null) {
                View view = aVar2.a;
                TextView textView = (TextView) view.findViewById(2131362501);
                i.b(textView, "tv_hapus");
                textView.setVisibility(8);
                TextView textView2 = (TextView) view.findViewById(2131362556);
                i.b(textView2, "tv_nama_bahasa");
                textView2.setText(bahasaProfile2.getNamaBahasa());
                ProgressBar progressBar = (ProgressBar) view.findViewById(2131362321);
                i.b(progressBar, "pb_lisan");
                progressBar.setProgress(Integer.parseInt(bahasaProfile2.getScoreLisan()));
                ProgressBar progressBar2 = (ProgressBar) view.findViewById(2131362323);
                i.b(progressBar2, "pb_tulisan");
                progressBar2.setProgress(Integer.parseInt(bahasaProfile2.getScoreTulisan()));
                TextView textView3 = (TextView) view.findViewById(2131362577);
                i.b(textView3, "tv_score_lisan");
                textView3.setText(bahasaProfile2.getScoreLisan());
                TextView textView4 = (TextView) view.findViewById(2131362578);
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
    public C0021a g(ViewGroup viewGroup, int i) {
        if (viewGroup != null) {
            View m = m0.b.a.a.a.m(viewGroup, 2131558463, viewGroup, false);
            i.b(m, "view");
            return new C0021a(m);
        }
        i.f("parent");
        throw null;
    }
}
