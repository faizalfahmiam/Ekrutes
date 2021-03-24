package m0.h.a.c.q;

import android.view.ViewTreeObserver;

public class k implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ i f;

    public k(i iVar) {
        this.f = iVar;
    }

    public boolean onPreDraw() {
        i iVar = this.f;
        float rotation = iVar.s.getRotation();
        if (iVar.m == rotation) {
            return true;
        }
        iVar.m = rotation;
        iVar.s();
        return true;
    }
}
