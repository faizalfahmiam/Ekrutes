package m0.a.a.c.b;

import android.widget.Toast;
import com.csdev.ekrutes.generalui.onboarding.OnBoardingActivity;
import n0.z.c.i;
import s0.o.p;

public final class c<T> implements p<String> {
    public final /* synthetic */ OnBoardingActivity a;

    public c(OnBoardingActivity onBoardingActivity) {
        this.a = onBoardingActivity;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // s0.o.p
    public void a(String str) {
        String str2 = str;
        i.b(str2, "it");
        if (str2.length() > 0) {
            Toast.makeText(this.a, str2, 0).show();
        }
    }
}
