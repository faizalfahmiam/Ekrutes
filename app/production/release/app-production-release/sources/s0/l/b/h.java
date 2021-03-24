package s0.l.b;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import s0.h.f.a;
import s0.l.b.f0;
import s0.l.b.q;

public final class h extends AnimatorListenerAdapter {
    public final /* synthetic */ ViewGroup a;
    public final /* synthetic */ View b;
    public final /* synthetic */ Fragment c;
    public final /* synthetic */ f0.a d;
    public final /* synthetic */ a e;

    public h(ViewGroup viewGroup, View view, Fragment fragment, f0.a aVar, a aVar2) {
        this.a = viewGroup;
        this.b = view;
        this.c = fragment;
        this.d = aVar;
        this.e = aVar2;
    }

    public void onAnimationEnd(Animator animator) {
        this.a.endViewTransition(this.b);
        Fragment fragment = this.c;
        Fragment.a aVar = fragment.L;
        Animator animator2 = aVar == null ? null : aVar.b;
        fragment.l0(null);
        if (animator2 != null && this.a.indexOfChild(this.b) < 0) {
            ((q.b) this.d).a(this.c, this.e);
        }
    }
}
