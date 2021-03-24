package androidx.savedstate;

import s0.o.e;
import s0.o.h;
import s0.o.j;
import s0.v.a;

public class SavedStateRegistry$1 implements h {
    public final /* synthetic */ a a;

    public SavedStateRegistry$1(a aVar) {
        this.a = aVar;
    }

    @Override // s0.o.h
    public void d(j jVar, e.a aVar) {
        a aVar2;
        boolean z;
        if (aVar == e.a.ON_START) {
            aVar2 = this.a;
            z = true;
        } else if (aVar == e.a.ON_STOP) {
            aVar2 = this.a;
            z = false;
        } else {
            return;
        }
        aVar2.e = z;
    }
}
