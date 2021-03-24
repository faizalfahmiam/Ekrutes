package o0.h.a.c.m;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;

public class j extends RecyclerView.t {
    public final /* synthetic */ v a;
    public final /* synthetic */ MaterialButton b;
    public final /* synthetic */ g c;

    public j(g gVar, v vVar, MaterialButton materialButton) {
        this.c = gVar;
        this.a = vVar;
        this.b = materialButton;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t
    public void a(RecyclerView recyclerView, int i) {
        if (i == 0) {
            recyclerView.announceForAccessibility(this.b.getText());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t
    public void b(RecyclerView recyclerView, int i, int i2) {
        LinearLayoutManager t02 = this.c.t0();
        int k1 = i < 0 ? t02.k1() : t02.m1();
        this.c.c0 = this.a.l(k1);
        this.b.setText(this.a.c.f.B(k1).g);
    }
}
