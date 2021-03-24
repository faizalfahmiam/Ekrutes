package o0.g.a.a;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.app.AlertController;
import com.github.dhaval2404.imagepicker.ImagePickerActivity;
import com.karumi.dexter.R;
import o0.g.a.a.d.a;
import p0.z.c.i;
import u0.b.c.g;

public final class b {
    public a a;
    public String[] b;
    public boolean c;
    public int d;
    public int e;
    public long f;
    public String g;
    public final Activity h;

    public b(Activity activity) {
        if (activity != null) {
            this.h = activity;
            this.a = a.BOTH;
            this.b = new String[0];
            return;
        }
        i.f("activity");
        throw null;
    }

    public final void a(int i) {
        if (this.a == a.BOTH) {
            Activity activity = this.h;
            a aVar = new a(this, i);
            if (activity != null) {
                View inflate = LayoutInflater.from(activity).inflate(R.layout.dialog_choose_app, (ViewGroup) null);
                g.a aVar2 = new g.a(activity);
                AlertController.b bVar = aVar2.a;
                bVar.d = bVar.a.getText(R.string.title_choose_image_provider);
                AlertController.b bVar2 = aVar2.a;
                bVar2.l = inflate;
                bVar2.h = new o0.g.a.a.g.a(aVar);
                o0.g.a.a.g.b bVar3 = new o0.g.a.a.g.b(aVar);
                bVar2.f = bVar2.a.getText(R.string.action_cancel);
                aVar2.a.g = bVar3;
                g a2 = aVar2.a();
                a2.show();
                i.b(inflate, "customView");
                ((LinearLayout) inflate.findViewById(R.id.lytCameraPick)).setOnClickListener(new k(0, aVar, a2));
                ((LinearLayout) inflate.findViewById(R.id.lytGalleryPick)).setOnClickListener(new k(1, aVar, a2));
                return;
            }
            i.f("context");
            throw null;
        }
        b(i);
    }

    public final void b(int i) {
        Intent intent = new Intent(this.h, ImagePickerActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("extra.image_provider", this.a);
        bundle.putStringArray("extra.mime_types", this.b);
        bundle.putBoolean("extra.crop", this.c);
        bundle.putFloat("extra.crop_x", 0.0f);
        bundle.putFloat("extra.crop_y", 0.0f);
        bundle.putInt("extra.max_width", this.d);
        bundle.putInt("extra.max_height", this.e);
        bundle.putLong("extra.image_max_size", this.f);
        bundle.putString("extra.save_directory", this.g);
        intent.putExtras(bundle);
        this.h.startActivityForResult(intent, i);
    }
}
