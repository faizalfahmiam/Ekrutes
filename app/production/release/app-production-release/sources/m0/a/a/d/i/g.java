package m0.a.a.d.i;

import com.csdev.ekrutes.industriui.lamarantalent.LamaranTalentFragment;
import n0.z.c.i;
import s0.o.p;

public final class g<T> implements p<Boolean> {
    public final /* synthetic */ LamaranTalentFragment a;

    public g(LamaranTalentFragment lamaranTalentFragment) {
        this.a = lamaranTalentFragment;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // s0.o.p
    public void a(Boolean bool) {
        Boolean bool2 = bool;
        i.b(bool2, "it");
        if (bool2.booleanValue()) {
            LamaranTalentFragment lamaranTalentFragment = this.a;
            int i = LamaranTalentFragment.a0;
            lamaranTalentFragment.w0().g.i(Boolean.FALSE);
            this.a.x0();
        }
    }
}
