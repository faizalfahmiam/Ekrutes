package o0.a.a.d.q;

import com.csdev.ekrutes.generalui.onboarding.OnBoardingActivity;
import com.csdev.ekrutes.industriui.registertalent.RegisterTalentActivity;
import com.karumi.dexter.R;
import o0.a.a.b.c.a;
import o0.a.a.e.f;
import p0.z.c.i;
import u0.o.p;

public final class c<T> implements p<a> {
    public final /* synthetic */ RegisterTalentActivity a;

    public c(RegisterTalentActivity registerTalentActivity) {
        this.a = registerTalentActivity;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // u0.o.p
    public void a(a aVar) {
        a aVar2 = aVar;
        if (aVar2 != null) {
            int ordinal = aVar2.ordinal();
            if (ordinal == 0) {
                RegisterTalentActivity registerTalentActivity = this.a;
                String string = registerTalentActivity.getString(R.string.str_menuunggu);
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
