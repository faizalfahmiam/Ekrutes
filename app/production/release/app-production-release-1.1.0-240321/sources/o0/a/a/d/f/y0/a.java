package o0.a.a.d.f.y0;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.data.model.KeahlianUser;
import com.karumi.dexter.R;
import java.util.ArrayList;
import p0.q;
import p0.t;
import p0.z.b.p;
import p0.z.c.i;

public final class a extends RecyclerView.g<C0031a> {
    public ArrayList<KeahlianUser> c = new ArrayList<>();
    public final p<KeahlianUser, Integer, t> d;
    public final p<KeahlianUser, Integer, t> e;

    /* renamed from: o0.a.a.d.f.y0.a$a  reason: collision with other inner class name */
    public static final class C0031a extends RecyclerView.d0 {
        public C0031a(View view) {
            super(view);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: p0.z.b.p<? super com.csdev.ekrutes.data.model.KeahlianUser, ? super java.lang.Integer, p0.t> */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: p0.z.b.p<? super com.csdev.ekrutes.data.model.KeahlianUser, ? super java.lang.Integer, p0.t> */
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
    public void f(C0031a aVar, int i) {
        C0031a aVar2 = aVar;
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
                TextView textView = (TextView) view.findViewById(R.id.tv_keahlian);
                i.b(textView, "tv_keahlian");
                textView.setText(keahlianUser2.getNamaKeahlian());
                ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.pb_keahlian);
                i.b(progressBar, "pb_keahlian");
                Integer scoreKeahlian = keahlianUser2.getScoreKeahlian();
                if (scoreKeahlian != null) {
                    progressBar.setProgress(scoreKeahlian.intValue());
                    TextView textView2 = (TextView) view.findViewById(R.id.tv_score_keahlian);
                    i.b(textView2, "tv_score_keahlian");
                    textView2.setText(String.valueOf(keahlianUser2.getScoreKeahlian()));
                    ((ConstraintLayout) view.findViewById(R.id.cl_keahlian)).setOnClickListener(new z(0, i, keahlianUser2, pVar, pVar2));
                    ((TextView) view.findViewById(R.id.tv_hapus)).setOnClickListener(new z(1, i, keahlianUser2, pVar, pVar2));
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
    public C0031a g(ViewGroup viewGroup, int i) {
        if (viewGroup != null) {
            View m = o0.b.a.a.a.m(viewGroup, R.layout.item_keahlian, viewGroup, false);
            i.b(m, "view");
            return new C0031a(m);
        }
        i.f("parent");
        throw null;
    }
}
