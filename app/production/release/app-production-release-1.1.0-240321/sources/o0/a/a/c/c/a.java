package o0.a.a.c.c;

import com.csdev.ekrutes.generalui.onboarding.OnBoardingActivity;
import com.csdev.ekrutes.generalui.splash.SplashActivity;
import com.csdev.ekrutes.industriui.mainindustri.MainIndustriActivity;
import java.util.Objects;
import o0.a.a.c.c.b;
import o0.a.a.e.f;
import p0.t;
import p0.z.c.j;

public final class a extends j implements p0.z.b.a<t> {
    public final /* synthetic */ b.a g;
    public final /* synthetic */ String h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(b.a aVar, String str) {
        super(0);
        this.g = aVar;
        this.h = str;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // p0.z.b.a
    public t invoke() {
        if (this.h.length() == 0) {
            SplashActivity splashActivity = this.g.g.a;
            int i = SplashActivity.w;
            Objects.requireNonNull(splashActivity);
            f.g(splashActivity, OnBoardingActivity.class);
            splashActivity.finish();
        } else {
            SplashActivity splashActivity2 = this.g.g.a;
            int i2 = SplashActivity.w;
            Objects.requireNonNull(splashActivity2);
            f.g(splashActivity2, MainIndustriActivity.class);
            splashActivity2.finish();
        }
        return t.a;
    }
}
