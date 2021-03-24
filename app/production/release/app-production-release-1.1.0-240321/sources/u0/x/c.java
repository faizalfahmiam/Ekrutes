package u0.x;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import java.util.concurrent.atomic.AtomicInteger;
import u0.h.j.l;

public class c extends b0 {

    public class a extends l {
        public final /* synthetic */ View a;

        public a(c cVar, View view) {
            this.a = view;
        }

        @Override // u0.x.i.d
        public void e(i iVar) {
            View view = this.a;
            z zVar = t.a;
            zVar.e(view, 1.0f);
            zVar.a(this.a);
            iVar.C(this);
        }
    }

    public static class b extends AnimatorListenerAdapter {
        public final View a;
        public boolean b = false;

        public b(View view) {
            this.a = view;
        }

        public void onAnimationEnd(Animator animator) {
            t.a.e(this.a, 1.0f);
            if (this.b) {
                this.a.setLayerType(0, null);
            }
        }

        public void onAnimationStart(Animator animator) {
            View view = this.a;
            AtomicInteger atomicInteger = l.a;
            if (view.hasOverlappingRendering() && this.a.getLayerType() == 0) {
                this.b = true;
                this.a.setLayerType(2, null);
            }
        }
    }

    public c(int i) {
        if ((i & -4) == 0) {
            this.C = i;
            return;
        }
        throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
    }

    @Override // u0.x.b0
    public Animator S(ViewGroup viewGroup, View view, q qVar, q qVar2) {
        t.a.c(view);
        Float f = (Float) qVar.a.get("android:fade:transitionAlpha");
        return T(view, f != null ? f.floatValue() : 1.0f, 0.0f);
    }

    public final Animator T(View view, float f, float f2) {
        if (f == f2) {
            return null;
        }
        t.a.e(view, f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, t.b, f2);
        ofFloat.addListener(new b(view));
        b(new a(this, view));
        return ofFloat;
    }

    @Override // u0.x.i
    public void m(q qVar) {
        Q(qVar);
        qVar.a.put("android:fade:transitionAlpha", Float.valueOf(t.a(qVar.b)));
    }
}
