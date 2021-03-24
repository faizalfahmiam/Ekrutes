package m0.a.a.d.e.u0;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.data.model.BahasaUser;
import java.util.ArrayList;
import n0.q;
import n0.t;
import n0.z.b.p;
import n0.z.c.i;

public final class a extends RecyclerView.g<C0015a> {
    public ArrayList<BahasaUser> c = new ArrayList<>();
    public final p<BahasaUser, Integer, t> d;
    public final p<BahasaUser, Integer, t> e;

    /* renamed from: m0.a.a.d.e.u0.a$a  reason: collision with other inner class name */
    public static final class C0015a extends RecyclerView.d0 {
        public C0015a(View view) {
            super(view);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: n0.z.b.p<? super com.csdev.ekrutes.data.model.BahasaUser, ? super java.lang.Integer, n0.t> */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: n0.z.b.p<? super com.csdev.ekrutes.data.model.BahasaUser, ? super java.lang.Integer, n0.t> */
    /* JADX WARN: Multi-variable type inference failed */
    public a(p<? super BahasaUser, ? super Integer, t> pVar, p<? super BahasaUser, ? super Integer, t> pVar2) {
        this.d = pVar;
        this.e = pVar2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int c() {
        return this.c.size();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$d0, int] */
    @Override // androidx.recyclerview.widget.RecyclerView.g
    public void f(C0015a aVar, int i) {
        C0015a aVar2 = aVar;
        if (aVar2 != null) {
            BahasaUser bahasaUser = this.c.get(i);
            i.b(bahasaUser, "listBahasa[position]");
            BahasaUser bahasaUser2 = bahasaUser;
            p<BahasaUser, Integer, t> pVar = this.d;
            p<BahasaUser, Integer, t> pVar2 = this.e;
            if (pVar == null) {
                i.f("onItemClicked");
                throw null;
            } else if (pVar2 != null) {
                View view = aVar2.a;
                TextView textView = (TextView) view.findViewById(2131362556);
                i.b(textView, "tv_nama_bahasa");
                textView.setText(bahasaUser2.getNamaBahasa());
                ProgressBar progressBar = (ProgressBar) view.findViewById(2131362321);
                i.b(progressBar, "pb_lisan");
                Integer scoreLisan = bahasaUser2.getScoreLisan();
                if (scoreLisan != null) {
                    progressBar.setProgress(scoreLisan.intValue());
                    ProgressBar progressBar2 = (ProgressBar) view.findViewById(2131362323);
                    i.b(progressBar2, "pb_tulisan");
                    Integer scoreTulisan = bahasaUser2.getScoreTulisan();
                    if (scoreTulisan != null) {
                        progressBar2.setProgress(scoreTulisan.intValue());
                        TextView textView2 = (TextView) view.findViewById(2131362577);
                        i.b(textView2, "tv_score_lisan");
                        textView2.setText(String.valueOf(bahasaUser2.getScoreLisan()));
                        TextView textView3 = (TextView) view.findViewById(2131362578);
                        i.b(textView3, "tv_score_tulisan");
                        textView3.setText(String.valueOf(bahasaUser2.getScoreTulisan()));
                        ((ConstraintLayout) view.findViewById(2131361951)).setOnClickListener(new i(0, i, bahasaUser2, pVar, pVar2));
                        ((TextView) view.findViewById(2131362501)).setOnClickListener(new i(1, i, bahasaUser2, pVar, pVar2));
                        return;
                    }
                    throw new q("null cannot be cast to non-null type kotlin.Int");
                }
                throw new q("null cannot be cast to non-null type kotlin.Int");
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
    public C0015a g(ViewGroup viewGroup, int i) {
        if (viewGroup != null) {
            View m = m0.b.a.a.a.m(viewGroup, 2131558463, viewGroup, false);
            i.b(m, "view");
            return new C0015a(m);
        }
        i.f("parent");
        throw null;
    }
}
