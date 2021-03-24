package o0.g.a.a.f;

import android.content.Intent;
import android.os.Bundle;
import com.github.dhaval2404.imagepicker.ImagePickerActivity;
import java.io.File;
import p0.z.c.i;

public final class e extends a {
    public static final String i = e.class.getSimpleName();
    public final int b;
    public final int c;
    public final boolean d;
    public final float e;
    public final float f;
    public File g;
    public File h;

    public e(ImagePickerActivity imagePickerActivity) {
        super(imagePickerActivity);
        Intent intent = imagePickerActivity.getIntent();
        i.b(intent, "activity.intent");
        Bundle extras = intent.getExtras();
        if (extras != null) {
            this.b = extras.getInt("extra.max_width", 0);
            this.c = extras.getInt("extra.max_height", 0);
            this.d = extras.getBoolean("extra.crop", false);
            this.e = extras.getFloat("extra.crop_x", 0.0f);
            this.f = extras.getFloat("extra.crop_y", 0.0f);
            String string = extras.getString("extra.save_directory");
            if (string != null) {
                this.h = new File(string);
                return;
            }
            return;
        }
        i.e();
        throw null;
    }

    @Override // o0.g.a.a.f.a
    public void a() {
        File file = this.g;
        if (file != null) {
            file.delete();
        }
    }
}
