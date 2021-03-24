package m0.a.a.d.n;

import com.csdev.ekrutes.generalui.onboarding.OnBoardingActivity;
import com.csdev.ekrutes.industriui.registertalent.RegisterTalentActivity;
import m0.a.a.b.c.a;
import m0.a.a.e.f;
import n0.z.c.i;
import s0.o.p;

public final class c<T> implements p<a> {
    public final /* synthetic */ RegisterTalentActivity a;

    public c(RegisterTalentActivity registerTalentActivity) {
        this.a = registerTalentActivity;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // s0.o.p
    public void a(a aVar) {
        a aVar2 = aVar;
        if (aVar2 != null) {
            int ordinal = aVar2.ordinal();
            if (ordinal == 0) {
                RegisterTalentActivity registerTalentActivity = this.a;
                String string = registerTalentActivity.getString(2131886296);
                i.b(string, "getString(R.string.str_menuunggu)");
                f.f(registerTalentActivity, string);
            } else if (ordinal == 1) {
                f.c();
                this.a.finish();
                f.g(this.a, OnBoardingActivity.class);
            } else if (ordinal == 2 || ordinal == 4) {
                f.c();
            }
        }
    }
}
