package defpackage;

import android.app.Dialog;
import android.util.Patterns;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import com.csdev.ekrutes.industriui.registertalent.RegisterTalentActivity;
import com.csdev.ekrutes.industriui.registertalent.RegisterTalentViewModel;
import com.csdev.ekrutes.industriui.webviewtes.WebviewTesActivity;
import com.google.android.material.button.MaterialButton;
import com.karumi.dexter.R;
import java.util.Objects;
import o0.a.a.b.c.a;
import o0.a.a.d.q.d;
import o0.a.a.d.q.e;
import o0.a.a.e.f;
import p0.d0.g;
import p0.z.c.i;

/* renamed from: q  reason: default package */
/* compiled from: java-style lambda group */
public final class q implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public q(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    public final void onClick(View view) {
        String str;
        int i = this.f;
        boolean z = true;
        if (i == 0) {
            RegisterTalentActivity registerTalentActivity = (RegisterTalentActivity) this.g;
            int i2 = RegisterTalentActivity.x;
            EditText editText = (EditText) registerTalentActivity.y(R.id.et_namadepan);
            i.b(editText, "et_namadepan");
            String obj = editText.getText().toString();
            if (obj != null) {
                String obj2 = g.J(obj).toString();
                EditText editText2 = (EditText) registerTalentActivity.y(R.id.et_namabelakang);
                i.b(editText2, "et_namabelakang");
                String obj3 = editText2.getText().toString();
                if (obj3 != null) {
                    String obj4 = g.J(obj3).toString();
                    EditText editText3 = (EditText) registerTalentActivity.y(R.id.et_nohp);
                    i.b(editText3, "et_nohp");
                    String obj5 = editText3.getText().toString();
                    if (obj5 != null) {
                        String obj6 = g.J(obj5).toString();
                        EditText editText4 = (EditText) registerTalentActivity.y(R.id.et_email);
                        i.b(editText4, "et_email");
                        String obj7 = editText4.getText().toString();
                        if (obj7 != null) {
                            String obj8 = g.J(obj7).toString();
                            EditText editText5 = (EditText) registerTalentActivity.y(R.id.et_password);
                            i.b(editText5, "et_password");
                            String obj9 = editText5.getText().toString();
                            if (obj9 != null) {
                                String obj10 = g.J(obj9).toString();
                                if (obj2.length() == 0) {
                                    str = "Nama depan tidak boleh kosong";
                                } else {
                                    if (obj4.length() == 0) {
                                        str = "Nama belakang tidak boleh kosong";
                                    } else {
                                        if (obj6.length() == 0) {
                                            str = "No telepon tidak boleh kosong";
                                        } else {
                                            if (obj8.length() == 0) {
                                                str = "Email tidak boleh kosong";
                                            } else if (!Patterns.EMAIL_ADDRESS.matcher(obj8).matches()) {
                                                str = "Format email salah";
                                            } else {
                                                if (obj10.length() != 0) {
                                                    z = false;
                                                }
                                                if (z) {
                                                    str = "Password tidak boleh kosong";
                                                } else if (obj10.length() < 6) {
                                                    str = "Password tidak boleh kurang dari 6 karakter";
                                                } else {
                                                    RegisterTalentViewModel z2 = registerTalentActivity.z();
                                                    z2.d.i(a.f);
                                                    f.e(z2.i(), z2.f.a.a.x(obj2, obj4, obj6, obj8, obj10), new e(z2), null, new o0.a.a.d.q.f(z2), 4);
                                                    return;
                                                }
                                            }
                                        }
                                    }
                                }
                                Toast.makeText(registerTalentActivity, str, 0).show();
                                return;
                            }
                            throw new p0.q("null cannot be cast to non-null type kotlin.CharSequence");
                        }
                        throw new p0.q("null cannot be cast to non-null type kotlin.CharSequence");
                    }
                    throw new p0.q("null cannot be cast to non-null type kotlin.CharSequence");
                }
                throw new p0.q("null cannot be cast to non-null type kotlin.CharSequence");
            }
            throw new p0.q("null cannot be cast to non-null type kotlin.CharSequence");
        } else if (i == 1) {
            MaterialButton materialButton = (MaterialButton) ((RegisterTalentActivity) this.g).y(R.id.btn_buatakun);
            i.b(materialButton, "btn_buatakun");
            CheckBox checkBox = (CheckBox) ((RegisterTalentActivity) this.g).y(R.id.cb_privasi);
            i.b(checkBox, "cb_privasi");
            materialButton.setEnabled(checkBox.isChecked());
        } else if (i == 2) {
            RegisterTalentActivity registerTalentActivity2 = (RegisterTalentActivity) this.g;
            int i3 = RegisterTalentActivity.x;
            Objects.requireNonNull(registerTalentActivity2);
            Dialog dialog = new Dialog(registerTalentActivity2, 16973834);
            dialog.requestWindowFeature(1);
            dialog.setCancelable(false);
            dialog.setContentView(R.layout.custom_layout_privacy);
            View findViewById = dialog.findViewById(R.id.tv_ok);
            if (findViewById != null) {
                TextView textView = (TextView) findViewById;
                View findViewById2 = dialog.findViewById(R.id.wv_privacy);
                if (findViewById2 != null) {
                    WebView webView = (WebView) findViewById2;
                    WebSettings settings = webView.getSettings();
                    i.b(settings, "wv_privacy.settings");
                    settings.setLoadsImagesAutomatically(true);
                    WebSettings settings2 = webView.getSettings();
                    i.b(settings2, "wv_privacy.settings");
                    settings2.setDomStorageEnabled(true);
                    webView.getSettings().setSupportZoom(true);
                    webView.setInitialScale(1);
                    WebSettings settings3 = webView.getSettings();
                    i.b(settings3, "wv_privacy.settings");
                    settings3.setLoadWithOverviewMode(true);
                    WebSettings settings4 = webView.getSettings();
                    i.b(settings4, "wv_privacy.settings");
                    settings4.setUseWideViewPort(true);
                    WebSettings settings5 = webView.getSettings();
                    i.b(settings5, "wv_privacy.settings");
                    settings5.setBuiltInZoomControls(true);
                    WebSettings settings6 = webView.getSettings();
                    i.b(settings6, "wv_privacy.settings");
                    settings6.setDisplayZoomControls(false);
                    webView.setScrollBarStyle(0);
                    WebSettings settings7 = webView.getSettings();
                    i.b(settings7, "wv_privacy.settings");
                    settings7.setJavaScriptEnabled(true);
                    WebSettings settings8 = webView.getSettings();
                    i.b(settings8, "wv_privacy.settings");
                    settings8.setJavaScriptCanOpenWindowsAutomatically(true);
                    webView.loadUrl("https://ekrutes.id/user/privacy.html?device=mobile");
                    webView.addJavascriptInterface(new WebviewTesActivity.b(registerTalentActivity2), "WebviewInterface");
                    textView.setOnClickListener(new d(dialog));
                    dialog.show();
                    return;
                }
                throw new p0.q("null cannot be cast to non-null type android.webkit.WebView");
            }
            throw new p0.q("null cannot be cast to non-null type android.widget.TextView");
        } else {
            throw null;
        }
    }
}
