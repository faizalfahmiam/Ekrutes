package u0.l.b;

import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.fragment.app.Fragment;
import u0.l.b.f0;
import u0.l.b.q;

public final class g implements Animation.AnimationListener {
    public final /* synthetic */ ViewGroup a;
    public final /* synthetic */ Fragment b;
    public final /* synthetic */ f0.a c;
    public final /* synthetic */ u0.h.f.a d;

    public class a implements Runnable {
        public a() {
        }

        public void run() {
            if (g.this.b.f() != null) {
                g.this.b.k0(null);
                g gVar = g.this;
                ((q.b) gVar.c).a(gVar.b, gVar.d);
            }
        }
    }

    public g(ViewGroup viewGroup, Fragment fragment, f0.a aVar, u0.h.f.a aVar2) {
        this.a = viewGroup;
        this.b = fragment;
        this.c = aVar;
        this.d = aVar2;
    }

    public void onAnimationEnd(Animation animation) {
        this.a.post(new a());
    }

    public void onAnimationRepeat(Animation animation) {
    }

    public void onAnimationStart(Animation animation) {
    }
}
