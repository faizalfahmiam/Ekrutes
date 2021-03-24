package o0.a.a.c.b;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.karumi.dexter.R;
import com.squareup.picasso.PicassoProvider;
import java.util.List;
import java.util.Objects;
import o0.i.a.a0;
import o0.i.a.n;
import o0.i.a.s;
import o0.i.a.t;
import o0.i.a.v;
import o0.i.a.x;
import p0.z.c.i;
import u0.a0.a.a;

public final class f extends a {
    public final List<o> a;

    public f(List<o> list) {
        this.a = list;
    }

    @Override // u0.a0.a.a
    public void a(ViewGroup viewGroup, int i, Object obj) {
        if (obj != null) {
            viewGroup.removeView((View) obj);
        } else {
            i.f("object");
            throw null;
        }
    }

    @Override // u0.a0.a.a
    public int b() {
        return this.a.size();
    }

    @Override // u0.a0.a.a
    public Object c(ViewGroup viewGroup, int i) {
        View m = o0.b.a.a.a.m(viewGroup, R.layout.item_onboarding, viewGroup, false);
        o oVar = this.a.get(i);
        TextView textView = (TextView) m.findViewById(R.id.tv_judulonboarding);
        i.b(textView, "tv_judulonboarding");
        textView.setText(oVar.b);
        TextView textView2 = (TextView) m.findViewById(R.id.tv_desconboarding);
        i.b(textView2, "tv_desconboarding");
        textView2.setText(oVar.c);
        if (t.p == null) {
            synchronized (t.class) {
                if (t.p == null) {
                    Context context = PicassoProvider.f;
                    if (context != null) {
                        Context applicationContext = context.getApplicationContext();
                        s sVar = new s(applicationContext);
                        n nVar = new n(applicationContext);
                        v vVar = new v();
                        t.f fVar = t.f.a;
                        a0 a0Var = new a0(nVar);
                        t.p = new t(applicationContext, new o0.i.a.i(applicationContext, vVar, t.o, sVar, nVar, a0Var), nVar, null, fVar, null, a0Var, null, false, false);
                    } else {
                        throw new IllegalStateException("context == null");
                    }
                }
            }
        }
        t tVar = t.p;
        int i2 = oVar.a;
        Objects.requireNonNull(tVar);
        if (i2 != 0) {
            new x(tVar, null, i2).a((ImageView) m.findViewById(R.id.iv_imgonboarding), null);
            viewGroup.addView(m, 0);
            i.b(m, "view");
            return m;
        }
        throw new IllegalArgumentException("Resource ID must not be zero.");
    }

    @Override // u0.a0.a.a
    public boolean d(View view, Object obj) {
        if (view == null) {
            i.f("view");
            throw null;
        } else if (obj != null) {
            return i.a(view, obj);
        } else {
            i.f("object");
            throw null;
        }
    }
}
