package m0.a.a.d.j;

import android.widget.EditText;
import com.csdev.ekrutes.industriui.lupapassword.LupaPasswordActivity;
import com.karumi.dexter.BuildConfig;
import m0.a.a.b.c.a;
import m0.a.a.e.f;
import n0.z.c.i;
import s0.o.p;

public final class b<T> implements p<a> {
    public final /* synthetic */ LupaPasswordActivity a;

    public b(LupaPasswordActivity lupaPasswordActivity) {
        this.a = lupaPasswordActivity;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // s0.o.p
    public void a(a aVar) {
        a aVar2 = aVar;
        if (aVar2 != null) {
            int ordinal = aVar2.ordinal();
            if (ordinal == 0) {
                LupaPasswordActivity lupaPasswordActivity = this.a;
                String string = lupaPasswordActivity.getString(2131886296);
                i.b(string, "getString(R.string.str_menuunggu)");
                f.f(lupaPasswordActivity, string);
            } else if (ordinal == 1) {
                f.c();
                this.a.finish();
            } else if (ordinal == 2 || ordinal == 4) {
                f.c();
                ((EditText) this.a.y(2131362080)).setText(BuildConfig.FLAVOR);
            }
        }
    }
}
