package defpackage;

import android.app.Dialog;
import android.transition.AutoTransition;
import android.transition.TransitionManager;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.csdev.ekrutes.App;
import com.csdev.ekrutes.generalui.onboarding.OnBoardingActivity;
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentActivity;
import com.csdev.ekrutes.industriui.mainindustri.MainIndustriActivity;
import com.csdev.ekrutes.industriui.webviewtes.WebviewTesActivity;
import com.karumi.dexter.R;
import java.util.Objects;
import o0.a.a.d.n.e;
import o0.a.a.e.f;
import p0.q;
import p0.z.c.i;

/* renamed from: f0  reason: default package */
/* compiled from: java-style lambda group */
public final class f0 implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public f0(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    public final void onClick(View view) {
        switch (this.f) {
            case 0:
                ConstraintLayout constraintLayout = (ConstraintLayout) ((MainIndustriActivity) this.g).y(R.id.cl_menu_talent);
                i.b(constraintLayout, "cl_menu_talent");
                if (constraintLayout.getVisibility() == 0) {
                    TransitionManager.beginDelayedTransition((ConstraintLayout) ((MainIndustriActivity) this.g).y(R.id.cl_menu_talent), new AutoTransition());
                    TransitionManager.beginDelayedTransition((LinearLayout) ((MainIndustriActivity) this.g).y(R.id.ll_transparant), new AutoTransition());
                    LinearLayout linearLayout = (LinearLayout) ((MainIndustriActivity) this.g).y(R.id.ll_transparant);
                    i.b(linearLayout, "ll_transparant");
                    linearLayout.setVisibility(8);
                    ConstraintLayout constraintLayout2 = (ConstraintLayout) ((MainIndustriActivity) this.g).y(R.id.cl_menu_talent);
                    i.b(constraintLayout2, "cl_menu_talent");
                    constraintLayout2.setVisibility(8);
                    return;
                }
                return;
            case 1:
                f.g((MainIndustriActivity) this.g, EditProfileTalentActivity.class);
                return;
            case 2:
                Toast.makeText((MainIndustriActivity) this.g, "Coming Soon", 0).show();
                return;
            case 3:
                Toast.makeText((MainIndustriActivity) this.g, "Coming Soon", 0).show();
                return;
            case 4:
                Toast.makeText((MainIndustriActivity) this.g, "Coming Soon", 0).show();
                return;
            case 5:
                Toast.makeText((MainIndustriActivity) this.g, "Coming Soon", 0).show();
                return;
            case 6:
                MainIndustriActivity mainIndustriActivity = (MainIndustriActivity) this.g;
                int i = MainIndustriActivity.x;
                Objects.requireNonNull(mainIndustriActivity);
                Dialog dialog = new Dialog(mainIndustriActivity, 16973834);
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
                        webView.loadUrl("https://ekrutes.id/user/terms.html?device=mobile");
                        webView.addJavascriptInterface(new WebviewTesActivity.b(mainIndustriActivity), "WebviewInterface");
                        textView.setOnClickListener(new e(dialog));
                        dialog.show();
                        return;
                    }
                    throw new q("null cannot be cast to non-null type android.webkit.WebView");
                }
                throw new q("null cannot be cast to non-null type android.widget.TextView");
            case 7:
                MainIndustriActivity mainIndustriActivity2 = (MainIndustriActivity) this.g;
                if (mainIndustriActivity2 != null) {
                    App.a().edit().clear().apply();
                    Toast.makeText(mainIndustriActivity2, "Sesi anda telah habis, silahkan login kembali", 0).show();
                    f.g(mainIndustriActivity2, OnBoardingActivity.class);
                    mainIndustriActivity2.finish();
                    return;
                }
                i.f("activity");
                throw null;
            default:
                throw null;
        }
    }
}
