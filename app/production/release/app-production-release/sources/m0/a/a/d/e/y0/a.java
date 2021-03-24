package m0.a.a.d.e.y0;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.data.model.KeahlianUser;
import java.util.ArrayList;
import n0.q;
import n0.t;
import n0.z.b.p;
import n0.z.c.i;

public final class a extends RecyclerView.g<C0017a> {
    public ArrayList<KeahlianUser> c = new ArrayList<>();
    public final p<KeahlianUser, Integer, t> d;
    public final p<KeahlianUser, Integer, t> e;

    /* renamed from: m0.a.a.d.e.y0.a$a  reason: collision with other inner class name */
    public static final class C0017a extends RecyclerView.d0 {
        public C0017a(View view) {
            super(view);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: n0.z.b.p<? super com.csdev.ekrutes.data.model.KeahlianUser, ? super java.lang.Integer, n0.t> */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: n0.z.b.p<? super com.csdev.ekrutes.data.model.KeahlianUser, ? super java.lang.Integer, n0.t> */
    /* JADX WARN: Multi-variable type inference failed */
    public a(p<? super KeahlianUser, ? super Integer, t> pVar, p<? super KeahlianUser, ? super Integer, t> pVar2) {
        this.d = pVar;
        this.e = pVar2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int c() {
        return this.c.size();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$d0, int] */
    @Override // androidx.recyclerview.widget.RecyclerView.g
    public void f(C0017a aVar, int i) {
        C0017a aVar2 = aVar;
        if (aVar2 != null) {
            KeahlianUser keahlianUser = this.c.get(i);
            i.b(keahlianUser, "listKeahlian[position]");
            KeahlianUser keahlianUser2 = keahlianUser;
            p<KeahlianUser, Integer, t> pVar = this.d;
            p<KeahlianUser, Integer, t> pVar2 = this.e;
            if (pVar == null) {
                i.f("onItemClicked");
                throw null;
            } else if (pVar2 != null) {
                View view = aVar2.a;
                TextView textView = (TextView) view.findViewById(2131362534);
                i.b(textView, "tv_keahlian");
                textView.setText(keahlianUser2.getNamaKeahlian());
                ProgressBar progressBar = (ProgressBar) view.findViewById(2131362320);
                i.b(progressBar, "pb_keahlian");
                Integer scoreKeahlian = keahlianUser2.getScoreKeahlian();
                if (scoreKeahlian != null) {
                    progressBar.setProgress(scoreKeahlian.intValue());
                    TextView textView2 = (TextView) view.findViewById(2131362576);
                    i.b(textView2, "tv_score_keahlian");
                    textView2.setText(String.valueOf(keahlianUser2.getScoreKeahlian()));
                    ((ConstraintLayout) view.findViewById(2131361975)).setOnClickListener(new z(0, i, keahlianUser2, pVar, pVar2));
                    ((TextView) view.findViewById(2131362501)).setOnClickListener(new z(1, i, keahlianUser2, pVar, pVar2));
                    return;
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
    public C0017a g(ViewGroup viewGroup, int i) {
        if (viewGroup != null) {
            View m = m0.b.a.a.a.m(viewGroup, 2131558468, viewGroup, false);
            i.b(m, "view");
            return new C0017a(m);
        }
        i.f("parent");
        throw null;
    }
}
