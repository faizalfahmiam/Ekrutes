package o0.g.a.a.f;

import android.content.Intent;
import android.os.Bundle;
import com.github.dhaval2404.imagepicker.ImagePickerActivity;
import p0.z.c.i;

public final class f extends a {
    public static final String[] c = {"android.permission.WRITE_EXTERNAL_STORAGE"};
    public final String[] b;

    public f(ImagePickerActivity imagePickerActivity) {
        super(imagePickerActivity);
        Intent intent = imagePickerActivity.getIntent();
        i.b(intent, "activity.intent");
        Bundle extras = intent.getExtras();
        if (extras != null) {
            String[] stringArray = extras.getStringArray("extra.mime_types");
            this.b = stringArray == null ? new String[0] : stringArray;
            return;
        }
        i.e();
        throw null;
    }

    public final void e() {
        ImagePickerActivity imagePickerActivity = this.a;
        String[] strArr = this.b;
        if (imagePickerActivity == null) {
            i.f("context");
            throw null;
        } else if (strArr != null) {
            Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
            intent.setType("image/*");
            boolean z = false;
            if (!(strArr.length == 0)) {
                intent.putExtra("android.intent.extra.MIME_TYPES", strArr);
            }
            intent.addCategory("android.intent.category.OPENABLE");
            if (intent.resolveActivity(imagePickerActivity.getPackageManager()) == null) {
                intent = new Intent("android.intent.action.PICK");
                intent.setType("image/*");
                if (strArr.length == 0) {
                    z = true;
                }
                if (!z) {
                    intent.putExtra("android.intent.extra.MIME_TYPES", strArr);
                }
            }
            this.a.startActivityForResult(intent, 4261);
        } else {
            i.f("mimeTypes");
            throw null;
        }
    }
}
