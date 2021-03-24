package m0.g.a.a.f;

import android.content.ContextWrapper;
import com.github.dhaval2404.imagepicker.ImagePickerActivity;
import n0.z.c.i;

public abstract class a extends ContextWrapper {
    public final ImagePickerActivity a;

    public a(ImagePickerActivity imagePickerActivity) {
        super(imagePickerActivity);
        this.a = imagePickerActivity;
    }

    public void a() {
    }

    public final void b(int i) {
        String string = getString(i);
        i.b(string, "getString(errorRes)");
        c(string);
    }

    public final void c(String str) {
        a();
        this.a.x(str);
    }

    public final void d() {
        a();
        this.a.A();
    }
}
