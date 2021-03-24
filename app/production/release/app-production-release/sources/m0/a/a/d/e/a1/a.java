package m0.a.a.d.e.a1;

import android.widget.CompoundButton;
import android.widget.EditText;
import com.csdev.ekrutes.industriui.editprofiletalent.pengalaman.KelolaPengalamanActivity;
import com.karumi.dexter.BuildConfig;
import n0.z.c.i;

public final class a implements CompoundButton.OnCheckedChangeListener {
    public final /* synthetic */ KelolaPengalamanActivity a;

    public a(KelolaPengalamanActivity kelolaPengalamanActivity) {
        this.a = kelolaPengalamanActivity;
    }

    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        EditText editText = (EditText) this.a.y(2131362107);
        i.b(editText, "et_tanggalberhenti");
        editText.setEnabled(!z);
        if (z) {
            ((EditText) this.a.y(2131362107)).setText(BuildConfig.FLAVOR);
        }
    }
}
