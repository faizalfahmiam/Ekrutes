package m0.a.a.d.k;

import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import com.csdev.ekrutes.industriui.mainindustri.MainIndustriActivity;
import m0.b.a.a.a;

public final class d implements DialogInterface.OnClickListener {
    public final /* synthetic */ MainIndustriActivity f;

    public d(MainIndustriActivity mainIndustriActivity) {
        this.f = mainIndustriActivity;
    }

    public final void onClick(DialogInterface dialogInterface, int i) {
        try {
            MainIndustriActivity mainIndustriActivity = this.f;
            mainIndustriActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + this.f.getPackageName())));
        } catch (ActivityNotFoundException unused) {
            MainIndustriActivity mainIndustriActivity2 = this.f;
            StringBuilder s = a.s("https://play.google.com/store/apps/details?id=");
            s.append(this.f.getPackageName());
            mainIndustriActivity2.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(s.toString())));
        }
    }
}
