package defpackage;

import android.content.Intent;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;
import com.csdev.ekrutes.generalui.onboarding.OnBoardingActivity;
import com.csdev.ekrutes.generalui.onboarding.OnBoardingViewModel;
import com.csdev.ekrutes.industriui.lupapassword.LupaPasswordActivity;
import com.csdev.ekrutes.industriui.registertalent.RegisterTalentActivity;
import com.karumi.dexter.R;
import o0.a.a.b.c.a;
import o0.a.a.c.b.k;
import o0.a.a.c.b.l;
import o0.a.a.e.i.f;
import p0.q;
import p0.z.c.i;

/* renamed from: m0  reason: default package */
/* compiled from: java-style lambda group */
public final class m0 implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public m0(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    public final void onClick(View view) {
        String str;
        switch (this.f) {
            case 0:
                f.a(((OnBoardingActivity) this.g).B(), OnBoardingActivity.z((OnBoardingActivity) this.g));
                LinearLayout linearLayout = (LinearLayout) ((OnBoardingActivity) this.g).y(R.id.ll_transparant);
                i.b(linearLayout, "ll_transparant");
                linearLayout.setVisibility(0);
                return;
            case 1:
                f.a(((OnBoardingActivity) this.g).B(), OnBoardingActivity.z((OnBoardingActivity) this.g));
                return;
            case 2:
                f.a(((OnBoardingActivity) this.g).B(), OnBoardingActivity.z((OnBoardingActivity) this.g));
                return;
            case 3:
                ((OnBoardingActivity) this.g).startActivity(new Intent((OnBoardingActivity) this.g, RegisterTalentActivity.class));
                return;
            case 4:
                OnBoardingActivity onBoardingActivity = (OnBoardingActivity) this.g;
                int i = OnBoardingActivity.A;
                EditText editText = (EditText) onBoardingActivity.y(R.id.et_email);
                i.b(editText, "et_email");
                String obj = editText.getText().toString();
                EditText editText2 = (EditText) onBoardingActivity.y(R.id.et_password);
                i.b(editText2, "et_password");
                String obj2 = editText2.getText().toString();
                boolean z = true;
                if (obj.length() == 0) {
                    str = "Email tidak boleh kosong";
                } else {
                    if (obj2.length() != 0) {
                        z = false;
                    }
                    if (z) {
                        str = "Password tidak boleh kosong";
                    } else if (onBoardingActivity.x != null) {
                        OnBoardingViewModel C = onBoardingActivity.C();
                        String str2 = onBoardingActivity.x;
                        if (str2 != null) {
                            C.d.i(a.f);
                            o0.a.a.e.f.e(C.i(), C.j.a.a.f(obj, obj2, str2), new k(C), null, new l(C), 4);
                            return;
                        }
                        throw new q("null cannot be cast to non-null type kotlin.String");
                    } else {
                        str = "Login gagal silahkan keluar dan masuk lagi kedalam aplikasi";
                    }
                }
                Toast.makeText(onBoardingActivity, str, 0).show();
                return;
            case 5:
                int i2 = OnBoardingActivity.A;
                ((OnBoardingActivity) this.g).A();
                return;
            case 6:
                f.b(((OnBoardingActivity) this.g).B());
                LinearLayout linearLayout2 = (LinearLayout) ((OnBoardingActivity) this.g).y(R.id.ll_transparant);
                i.b(linearLayout2, "ll_transparant");
                linearLayout2.setVisibility(8);
                ((OnBoardingActivity) this.g).startActivity(new Intent((OnBoardingActivity) this.g, LupaPasswordActivity.class));
                return;
            default:
                throw null;
        }
    }
}
