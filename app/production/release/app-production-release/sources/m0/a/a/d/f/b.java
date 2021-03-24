package m0.a.a.d.f;

import android.widget.Toast;
import com.csdev.ekrutes.App;
import com.csdev.ekrutes.generalui.onboarding.OnBoardingActivity;
import m0.a.a.e.f;
import n0.q;
import n0.z.c.i;
import s0.l.b.e;
import s0.o.p;

public final class b<T> implements p<Boolean> {
    public final /* synthetic */ a a;

    public b(a aVar) {
        this.a = aVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // s0.o.p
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
