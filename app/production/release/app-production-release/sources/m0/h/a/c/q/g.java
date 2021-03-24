package m0.h.a.c.q;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import m0.h.a.c.q.i;

public class g extends AnimatorListenerAdapter {
    public boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ i.f c;
    public final /* synthetic */ i d;

    public g(i iVar, boolean z, i.f fVar) {
        this.d = iVar;
        this.b = z;
        this.c = fVar;
    }

    public void onAnimationCancel(Animator animator) {
        this.a = true;
    }

    public void onAnimationEnd(Animator animator) {
        i iVar = this.d;
        iVar.o = 0;
        iVar.j = null;
        if (!this.a) {
            FloatingActionButton floatingActionButton = iVar.s;
            boolean z = this.b;
            floatingActionButton.b(z ? 8 : 4, z);
            i.f fVar = this.c;
            if (fVar != null) {
                f fVar2 = (f) fVar;
                fVar2.a.a(fVar2.b);
            }
        }
    }

    public void onAnimationStart(Animator animator) {
        this.d.s.b(0, this.b);
        i iVar = this.d;
        iVar.o = 1;
        iVar.j = animator;
        this.a = false;
    }
}
