package o0.g.a.a.f;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import com.karumi.dexter.R;
import java.io.File;
import java.util.ArrayList;
import o0.g.a.a.g.d;
import u0.h.c.a;

public final class b extends a {
    public static final String[] e = {"android.permission.WRITE_EXTERNAL_STORAGE"};
    public static final String[] f = {"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA"};
    public File b;
    public final boolean c;
    public File d;

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x004a  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x005a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public b(com.github.dhaval2404.imagepicker.ImagePickerActivity r8) {
        /*
            r7 = this;
            r7.<init>(r8)
            android.content.pm.PackageManager r0 = r7.getPackageManager()
            java.lang.String r1 = r7.getPackageName()
            r2 = 4096(0x1000, float:5.74E-42)
            android.content.pm.PackageInfo r0 = r0.getPackageInfo(r1, r2)
            java.lang.String[] r0 = r0.requestedPermissions
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0022
            int r3 = r0.length
            if (r3 != 0) goto L_0x001c
            r3 = 1
            goto L_0x001d
        L_0x001c:
            r3 = 0
        L_0x001d:
            if (r3 == 0) goto L_0x0020
            goto L_0x0022
        L_0x0020:
            r3 = 0
            goto L_0x0023
        L_0x0022:
            r3 = 1
        L_0x0023:
            if (r3 == 0) goto L_0x0026
            goto L_0x0038
        L_0x0026:
            int r3 = r0.length
            r4 = 0
        L_0x0028:
            if (r4 >= r3) goto L_0x0038
            r5 = r0[r4]
            java.lang.String r6 = "android.permission.CAMERA"
            boolean r5 = p0.z.c.i.a(r5, r6)
            if (r5 == 0) goto L_0x0035
            goto L_0x0039
        L_0x0035:
            int r4 = r4 + 1
            goto L_0x0028
        L_0x0038:
            r1 = 0
        L_0x0039:
            r7.c = r1
            android.content.Intent r8 = r8.getIntent()
            java.lang.String r0 = "activity.intent"
            p0.z.c.i.b(r8, r0)
            android.os.Bundle r8 = r8.getExtras()
            if (r8 == 0) goto L_0x005a
            java.lang.String r0 = "extra.save_directory"
            java.lang.String r8 = r8.getString(r0)
            if (r8 == 0) goto L_0x0059
            java.io.File r0 = new java.io.File
            r0.<init>(r8)
            r7.d = r0
        L_0x0059:
            return
        L_0x005a:
            p0.z.c.i.e()
            r8 = 0
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.g.a.a.f.b.<init>(com.github.dhaval2404.imagepicker.ImagePickerActivity):void");
    }

    @Override // o0.g.a.a.f.a
    public void a() {
        File file = this.b;
        if (file != null) {
            file.delete();
        }
    }

    public final boolean e(Context context) {
        if (this.c) {
            String[] strArr = f;
            ArrayList arrayList = new ArrayList();
            for (String str : strArr) {
                if (a.a(context, str) == 0) {
                    arrayList.add(str);
                }
            }
            if (arrayList.size() == strArr.length) {
                return true;
            }
        }
        if (!this.c) {
            String[] strArr2 = e;
            ArrayList arrayList2 = new ArrayList();
            for (String str2 : strArr2) {
                if (a.a(context, str2) == 0) {
                    arrayList2.add(str2);
                }
            }
            if (arrayList2.size() == strArr2.length) {
                return true;
            }
        }
        return false;
    }

    public final void f() {
        Uri uri;
        File b2 = d.b(d.a, this.d, null, 2);
        this.b = b2;
        if (b2 == null || !b2.exists()) {
            b(R.string.error_failed_to_create_camera_image_file);
            return;
        }
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        if (Build.VERSION.SDK_INT >= 24) {
            uri = u0.h.c.b.a(this, getPackageName() + getString(R.string.image_picker_provider_authority_suffix)).b(b2);
        } else {
            uri = Uri.fromFile(b2);
        }
        intent.putExtra("output", uri);
        this.a.startActivityForResult(intent, 4281);
    }
}
