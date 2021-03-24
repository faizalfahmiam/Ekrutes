package o0.a.a.d.m;

import android.widget.EditText;
import com.csdev.ekrutes.industriui.lupapassword.LupaPasswordActivity;
import com.karumi.dexter.BuildConfig;
import com.karumi.dexter.R;
import o0.a.a.b.c.a;
import o0.a.a.e.f;
import p0.z.c.i;
import u0.o.p;

public final class b<T> implements p<a> {
    public final /* synthetic */ LupaPasswordActivity a;

    public b(LupaPasswordActivity lupaPasswordActivity) {
        this.a = lupaPasswordActivity;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // u0.o.p
    public void a(a aVar) {
        a aVar2 = aVar;
        if (aVar2 != null) {
            int ordinal = aVar2.ordinal();
            if (ordinal == 0) {
                LupaPasswordActivity lupaPasswordActivity = this.a;
                String string = lupaPasswordActivity.getString(R.string.str_menuunggu);
                i.b(string, "getString(R.string.str_menuunggu)");
                f.f(lupaPasswordActivity, string);
            } else if (ordinal == 1) {
                f.c();
                this.a.finish();
            } else if (ordinal == 2 || ordinal == 4) {
                f.c();
                ((EditText) this.a.y(R.id.et_email)).setText(BuildConfig.FLAVOR);
            }
        }
    }
}
