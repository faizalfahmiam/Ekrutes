package defpackage;

import android.util.Patterns;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import com.csdev.ekrutes.generalui.onboarding.OnBoardingViewModel;
import com.csdev.ekrutes.industriui.lupapassword.LupaPasswordActivity;
import com.karumi.dexter.R;
import o0.a.a.b.c.a;
import o0.a.a.c.b.m;
import o0.a.a.c.b.n;
import o0.a.a.e.f;
import p0.d0.g;
import p0.q;
import p0.z.c.i;

/* renamed from: x  reason: default package */
/* compiled from: java-style lambda group */
public final class x implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public x(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    public final void onClick(View view) {
        LupaPasswordActivity lupaPasswordActivity;
        String str;
        int i = this.f;
        boolean z = true;
        if (i == 0) {
            EditText editText = (EditText) ((LupaPasswordActivity) this.g).y(R.id.et_email);
            i.b(editText, "et_email");
            String obj = editText.getText().toString();
            if (obj != null) {
                String obj2 = g.J(obj).toString();
                if (obj2.length() != 0) {
                    z = false;
                }
                if (z) {
                    lupaPasswordActivity = (LupaPasswordActivity) this.g;
                    str = "Email tidak boleh kosong";
                } else if (!Patterns.EMAIL_ADDRESS.matcher(obj2).matches()) {
                    lupaPasswordActivity = (LupaPasswordActivity) this.g;
                    str = "Format email salah";
                } else {
                    OnBoardingViewModel z2 = ((LupaPasswordActivity) this.g).z();
                    z2.d.i(a.f);
                    f.e(z2.i(), z2.j.a.a.Q(obj2), new m(z2), null, new n(z2), 4);
                    return;
                }
                Toast.makeText(lupaPasswordActivity, str, 0).show();
                return;
            }
            throw new q("null cannot be cast to non-null type kotlin.CharSequence");
        } else if (i == 1) {
            ((LupaPasswordActivity) this.g).finish();
        } else {
            throw null;
        }
    }
}
