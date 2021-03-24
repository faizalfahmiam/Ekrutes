package o0.a.a.d.h;

import android.widget.Toast;
import com.csdev.ekrutes.App;
import com.csdev.ekrutes.generalui.onboarding.OnBoardingActivity;
import o0.a.a.e.f;
import p0.q;
import p0.z.c.i;
import u0.l.b.e;
import u0.o.p;

public final class h<T> implements p<Boolean> {
    public final /* synthetic */ c a;

    public h(c cVar) {
        this.a = cVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // u0.o.p
    public void a(Boolean bool) {
        Boolean bool2 = bool;
        i.b(bool2, "it");
        if (bool2.booleanValue()) {
            e e = this.a.e();
            if (e != null) {
                App.a().edit().clear().apply();
                Toast.makeText(e, "Sesi anda telah habis, silahkan login kembali", 0).show();
                f.g(e, OnBoardingActivity.class);
                e.finish();
                return;
            }
            throw new q("null cannot be cast to non-null type android.app.Activity");
        }
    }
}
