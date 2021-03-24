package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.chaos.view.PinView;
import com.karumi.dexter.R;
import o0.a.a.b.c.a;
import o0.a.a.d.r.b;
import o0.a.a.e.f;
import p0.z.c.i;
import u0.o.p;

/* renamed from: d0  reason: default package */
/* compiled from: java-style lambda group */
public final class d0<T> implements p<a> {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public d0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // u0.o.p
    public final void a(a aVar) {
        int i = this.a;
        if (i == 0) {
            a aVar2 = aVar;
            if (aVar2 != null) {
                int ordinal = aVar2.ordinal();
                if (ordinal == 0) {
                    Context h = ((b) this.b).h();
                    if (h != null) {
                        i.b(h, "it1");
                        String w = ((b) this.b).w(R.string.str_menuunggu);
                        i.b(w, "getString(R.string.str_menuunggu)");
                        f.f(h, w);
                    }
                } else if (ordinal == 1) {
                    f.c();
                    LinearLayout linearLayout = (LinearLayout) ((b) this.b).v0(R.id.ll_transparant);
                    i.b(linearLayout, "ll_transparant");
                    linearLayout.setVisibility(8);
                    o0.a.a.e.i.f.b(b.w0((b) this.b));
                    PinView pinView = (PinView) ((b) this.b).v0(R.id.pv_kodetes);
                    i.b(pinView, "pv_kodetes");
                    pinView.setText((CharSequence) null);
                } else if (ordinal == 2 || ordinal == 4) {
                    f.c();
                }
            }
        } else if (i == 1) {
            a aVar3 = aVar;
            if (aVar3 != null) {
                int ordinal2 = aVar3.ordinal();
                if (ordinal2 != 0) {
                    if (ordinal2 != 1) {
                        if (ordinal2 == 2) {
                            RecyclerView recyclerView = (RecyclerView) ((b) this.b).v0(R.id.rv_test);
                            i.b(recyclerView, "rv_test");
                            recyclerView.setVisibility(8);
                            View v02 = ((b) this.b).v0(R.id.inc_no_tes);
                            i.b(v02, "inc_no_tes");
                            v02.setVisibility(0);
                        } else if (ordinal2 != 4) {
                            return;
                        }
                    }
                    f.c();
                    return;
                }
                Context h2 = ((b) this.b).h();
                if (h2 != null) {
                    i.b(h2, "it1");
                    String w2 = ((b) this.b).w(R.string.str_menuunggu);
                    i.b(w2, "getString(R.string.str_menuunggu)");
                    f.f(h2, w2);
                }
            }
        } else {
            throw null;
        }
    }
}
