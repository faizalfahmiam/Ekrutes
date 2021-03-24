package u0.h.j;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import java.lang.ref.WeakReference;
import u0.b.c.u;

public final class q {
    public WeakReference<View> a;
    public int b = -1;

    public class a extends AnimatorListenerAdapter {
        public final /* synthetic */ r a;
        public final /* synthetic */ View b;

        public a(q qVar, r rVar, View view) {
            this.a = rVar;
            this.b = view;
        }

        public void onAnimationCancel(Animator animator) {
            this.a.a(this.b);
        }

        public void onAnimationEnd(Animator animator) {
            this.a.b(this.b);
        }

        public void onAnimationStart(Animator animator) {
            this.a.c(this.b);
        }
    }

    public class b implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ t a;
        public final /* synthetic */ View b;

        public b(q qVar, t tVar, View view) {
            this.a = tVar;
            this.b = view;
        }

        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ((View) u.this.d.getParent()).invalidate();
        }
    }

    public q(View view) {
        this.a = new WeakReference<>(view);
    }

    public q a(float f) {
        View view = this.a.get();
        if (view != null) {
            view.animate().alpha(f);
        }
        return this;
    }

    public void b() {
        View view = this.a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public q c(long j) {
        View view = this.a.get();
        if (view != null) {
            view.animate().setDuration(j);
        }
        return this;
    }

    public q d(r rVar) {
        View view = this.a.get();
        if (view != null) {
            e(view, rVar);
        }
        return this;
    }

    public final void e(View view, r rVar) {
        if (rVar != null) {
            view.animate().setListener(new a(this, rVar, view));
        } else {
            view.animate().setListener(null);
        }
    }

    public q f(t tVar) {
        View view = this.a.get();
        if (view != null) {
            b bVar = null;
            if (tVar != null) {
                bVar = new b(this, tVar, view);
            }
            view.animate().setUpdateListener(bVar);
        }
        return this;
    }

    public q g(float f) {
        View view = this.a.get();
        if (view != null) {
            view.animate().translationY(f);
        }
        return this;
    }
}
