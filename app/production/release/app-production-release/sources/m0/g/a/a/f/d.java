package m0.g.a.a.f;

import android.content.Intent;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import com.github.dhaval2404.imagepicker.ImagePickerActivity;
import java.io.File;
import n0.z.c.i;

public final class d extends a {
    public final int b;
    public final int c;
    public final long d;
    public File e;

    public d(ImagePickerActivity imagePickerActivity) {
        super(imagePickerActivity);
        Intent intent = imagePickerActivity.getIntent();
        i.b(intent, "activity.intent");
        Bundle extras = intent.getExtras();
        if (extras != null) {
            this.b = extras.getInt("extra.max_width", 0);
            this.c = extras.getInt("extra.max_height", 0);
            this.d = extras.getLong("extra.image_max_size", 0);
            String string = extras.getString("extra.save_directory");
            if (string != null) {
                this.e = new File(string);
                return;
            }
            return;
        }
        i.e();
        throw null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:33:0x010d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.io.File e(java.io.File r9, int r10) {
        /*
        // Method dump skipped, instructions count: 404
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.g.a.a.f.d.e(java.io.File, int):java.io.File");
    }

    public final void f(File file) {
        new c(this).execute(file);
    }

    public final boolean g(File file) {
        boolean z = ((this.d > 0 ? 1 : (this.d == 0 ? 0 : -1)) > 0) && file.length() - this.d > 0;
        if (z || this.b <= 0 || this.c <= 0) {
            return z;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(file.getAbsolutePath(), options);
        int[] iArr = {options.outWidth, options.outHeight};
        if (iArr[0] > this.b || iArr[1] > this.c) {
            return true;
        }
        return false;
    }
}
