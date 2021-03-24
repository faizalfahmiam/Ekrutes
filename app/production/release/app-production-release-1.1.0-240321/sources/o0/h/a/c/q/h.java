package o0.h.a.c.q;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import o0.h.a.c.q.i;

public class h extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ i.f b;
    public final /* synthetic */ i c;

    public h(i iVar, boolean z, i.f fVar) {
        this.c = iVar;
        this.a = z;
        this.b = fVar;
    }

    public void onAnimationEnd(Animator animator) {
        i iVar = this.c;
        iVar.o = 0;
        iVar.j = null;
        i.f fVar = this.b;
        if (fVar != null) {
            f fVar2 = (f) fVar;
            fVar2.a.b(fVar2.b);
        }
    }

    public void onAnimationStart(Animator animator) {
        this.c.s.b(0, this.a);
        i iVar = this.c;
        iVar.o = 2;
        iVar.j = animator;
    }
}
