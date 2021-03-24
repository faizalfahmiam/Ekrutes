package o0.a.a.d.f.a1;

import android.widget.CompoundButton;
import android.widget.EditText;
import com.csdev.ekrutes.industriui.editprofiletalent.pengalaman.KelolaPengalamanActivity;
import com.karumi.dexter.BuildConfig;
import com.karumi.dexter.R;
import p0.z.c.i;

public final class a implements CompoundButton.OnCheckedChangeListener {
    public final /* synthetic */ KelolaPengalamanActivity a;

    public a(KelolaPengalamanActivity kelolaPengalamanActivity) {
        this.a = kelolaPengalamanActivity;
    }

    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        EditText editText = (EditText) this.a.y(R.id.et_tanggalberhenti);
        i.b(editText, "et_tanggalberhenti");
        editText.setEnabled(!z);
        if (z) {
            ((EditText) this.a.y(R.id.et_tanggalberhenti)).setText(BuildConfig.FLAVOR);
        }
    }
}
