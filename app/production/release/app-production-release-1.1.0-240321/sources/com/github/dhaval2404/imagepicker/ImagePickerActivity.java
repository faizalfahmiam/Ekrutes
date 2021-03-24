package com.github.dhaval2404.imagepicker;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import com.karumi.dexter.R;
import com.yalantis.ucrop.UCropActivity;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import o0.g.a.a.d.a;
import o0.g.a.a.f.b;
import o0.g.a.a.f.d;
import o0.g.a.a.f.e;
import o0.g.a.a.f.f;
import p0.z.c.i;
import u0.b.c.h;

public final class ImagePickerActivity extends h {
    public f u;
    public b v;
    public e w;
    public d x;
    public File y;
    public File z;

    public final void A() {
        Intent intent = new Intent();
        intent.putExtra("extra.error", getString(R.string.error_task_cancelled));
        setResult(0, intent);
        finish();
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(8:140|141|(4:143|144|145|146)(1:150)|(2:152|153)|154|155|(1:(1:185)(2:186|187))|188) */
    /* JADX WARNING: Code restructure failed: missing block: B:156:0x02e2, code lost:
        r1 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:158:0x02e4, code lost:
        r13 = th;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:154:0x02de */
    /* JADX WARNING: Removed duplicated region for block: B:119:0x0253 A[SYNTHETIC, Splitter:B:119:0x0253] */
    /* JADX WARNING: Removed duplicated region for block: B:158:0x02e4 A[ExcHandler: all (th java.lang.Throwable), Splitter:B:121:0x025f] */
    /* JADX WARNING: Removed duplicated region for block: B:163:0x02ec A[SYNTHETIC, Splitter:B:163:0x02ec] */
    /* JADX WARNING: Removed duplicated region for block: B:167:0x02f3 A[SYNTHETIC, Splitter:B:167:0x02f3] */
    /* JADX WARNING: Removed duplicated region for block: B:176:0x02fc A[SYNTHETIC, Splitter:B:176:0x02fc] */
    /* JADX WARNING: Removed duplicated region for block: B:180:0x0303  */
    /* JADX WARNING: Removed duplicated region for block: B:184:0x0309  */
    /* JADX WARNING: Removed duplicated region for block: B:191:0x0317  */
    /* JADX WARNING: Removed duplicated region for block: B:196:0x0323  */
    /* JADX WARNING: Removed duplicated region for block: B:207:0x034a  */
    /* JADX WARNING: Removed duplicated region for block: B:233:0x0394  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x0145  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x0164  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0187  */
    @Override // u0.l.b.e
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onActivityResult(int r13, int r14, android.content.Intent r15) {
        /*
        // Method dump skipped, instructions count: 922
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.dhaval2404.imagepicker.ImagePickerActivity.onActivityResult(int, int, android.content.Intent):void");
    }

    @Override // androidx.activity.ComponentActivity
    public void onBackPressed() {
        A();
    }

    @Override // androidx.activity.ComponentActivity, u0.h.b.f, u0.b.c.h, u0.l.b.e
    public void onCreate(Bundle bundle) {
        b bVar;
        super.onCreate(bundle);
        if (bundle != null) {
            this.y = (File) bundle.getSerializable("state.image_file");
        }
        e eVar = new e(this);
        this.w = eVar;
        Serializable serializable = null;
        eVar.g = (File) (bundle != null ? bundle.getSerializable("state.crop_file") : null);
        this.x = new d(this);
        Intent intent = getIntent();
        a aVar = (a) (intent != null ? intent.getSerializableExtra("extra.image_provider") : null);
        if (aVar != null) {
            int ordinal = aVar.ordinal();
            boolean z2 = true;
            if (ordinal == 0) {
                f fVar = new f(this);
                this.u = fVar;
                if (bundle == null) {
                    String[] strArr = f.c;
                    ArrayList arrayList = new ArrayList();
                    for (String str : strArr) {
                        if (u0.h.c.a.a(fVar, str) == 0) {
                            arrayList.add(str);
                        }
                    }
                    if (arrayList.size() != strArr.length) {
                        z2 = false;
                    }
                    if (!z2) {
                        u0.h.b.a.c(fVar.a, strArr, 4262);
                        return;
                    } else {
                        fVar.e();
                        return;
                    }
                } else {
                    return;
                }
            } else if (ordinal == 1) {
                b bVar2 = new b(this);
                this.v = bVar2;
                if (bundle != null) {
                    serializable = bundle.getSerializable("state.camera_file");
                }
                bVar2.b = (File) serializable;
                if (bundle != null || (bVar = this.v) == null) {
                    return;
                }
                if (bVar.e(bVar)) {
                    bVar.f();
                    return;
                } else if (bVar.c) {
                    u0.h.b.a.c(bVar.a, b.f, 4282);
                    return;
                } else {
                    u0.h.b.a.c(bVar.a, b.e, 4282);
                    return;
                }
            }
        }
        Log.e("image_picker", "Image provider can not be null");
        String string = getString(R.string.error_task_cancelled);
        i.b(string, "getString(R.string.error_task_cancelled)");
        x(string);
    }

    @Override // u0.h.b.a.b, u0.l.b.e
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (strArr == null) {
            i.f("permissions");
            throw null;
        } else if (iArr != null) {
            super.onRequestPermissionsResult(i, strArr, iArr);
            b bVar = this.v;
            if (bVar != null && i == 4282) {
                if (bVar.e(bVar)) {
                    bVar.f();
                } else {
                    String string = bVar.getString(bVar.c ? R.string.permission_camera_extended_denied : R.string.permission_camera_denied);
                    i.b(string, "getString(errorRes)");
                    bVar.c(string);
                }
            }
            f fVar = this.u;
            if (fVar != null && i == 4262) {
                String[] strArr2 = f.c;
                ArrayList arrayList = new ArrayList();
                int length = strArr2.length;
                boolean z2 = false;
                int i2 = 0;
                while (true) {
                    boolean z3 = true;
                    if (i2 >= length) {
                        break;
                    }
                    String str = strArr2[i2];
                    if (u0.h.c.a.a(fVar, str) != 0) {
                        z3 = false;
                    }
                    if (z3) {
                        arrayList.add(str);
                    }
                    i2++;
                }
                if (arrayList.size() == strArr2.length) {
                    z2 = true;
                }
                if (z2) {
                    fVar.e();
                    return;
                }
                String string2 = fVar.getString(R.string.permission_gallery_denied);
                i.b(string2, "getString(R.string.permission_gallery_denied)");
                fVar.c(string2);
            }
        } else {
            i.f("grantResults");
            throw null;
        }
    }

    @Override // androidx.activity.ComponentActivity, u0.h.b.f, u0.b.c.h, u0.l.b.e
    public void onSaveInstanceState(Bundle bundle) {
        if (bundle != null) {
            bundle.putSerializable("state.image_file", this.y);
            b bVar = this.v;
            if (bVar != null) {
                bundle.putSerializable("state.camera_file", bVar.b);
            }
            e eVar = this.w;
            if (eVar != null) {
                bundle.putSerializable("state.crop_file", eVar.g);
                super.onSaveInstanceState(bundle);
                return;
            }
            i.g("mCropProvider");
            throw null;
        }
        i.f("outState");
        throw null;
    }

    public final void x(String str) {
        Intent intent = new Intent();
        intent.putExtra("extra.error", str);
        setResult(64, intent);
        finish();
    }

    public final void y(File file) {
        int i;
        if (file != null) {
            this.y = file;
            e eVar = this.w;
            if (eVar == null) {
                i.g("mCropProvider");
                throw null;
            } else if (!eVar.d) {
                d dVar = this.x;
                if (dVar == null) {
                    i.g("mCompressionProvider");
                    throw null;
                } else if (dVar.g(file)) {
                    d dVar2 = this.x;
                    if (dVar2 != null) {
                        dVar2.f(file);
                    } else {
                        i.g("mCompressionProvider");
                        throw null;
                    }
                } else {
                    z(file);
                }
            } else if (eVar != null) {
                File b = o0.g.a.a.g.d.b(o0.g.a.a.g.d.a, eVar.h, null, 2);
                eVar.g = b;
                if (b == null || !b.exists()) {
                    Log.e(e.i, "Failed to create crop image file");
                    eVar.b(R.string.error_failed_to_crop_image);
                    return;
                }
                Bundle bundle = new Bundle();
                Parcelable fromFile = Uri.fromFile(file);
                Parcelable fromFile2 = Uri.fromFile(eVar.g);
                Intent intent = new Intent();
                Bundle bundle2 = new Bundle();
                bundle2.putParcelable("com.yalantis.ucrop.InputUri", fromFile);
                bundle2.putParcelable("com.yalantis.ucrop.OutputUri", fromFile2);
                bundle2.putAll(bundle);
                float f = eVar.e;
                float f2 = (float) 0;
                if (f > f2) {
                    float f3 = eVar.f;
                    if (f3 > f2) {
                        bundle2.putFloat("com.yalantis.ucrop.AspectRatioX", f);
                        bundle2.putFloat("com.yalantis.ucrop.AspectRatioY", f3);
                    }
                }
                int i2 = eVar.b;
                if (i2 > 0 && (i = eVar.c) > 0) {
                    if (i2 < 10) {
                        i2 = 10;
                    }
                    if (i < 10) {
                        i = 10;
                    }
                    bundle2.putInt("com.yalantis.ucrop.MaxSizeX", i2);
                    bundle2.putInt("com.yalantis.ucrop.MaxSizeY", i);
                }
                try {
                    ImagePickerActivity imagePickerActivity = eVar.a;
                    intent.setClass(imagePickerActivity, UCropActivity.class);
                    intent.putExtras(bundle2);
                    imagePickerActivity.startActivityForResult(intent, 69);
                } catch (ActivityNotFoundException e) {
                    eVar.c("uCrop not specified in manifest file.Add UCropActivity in Manifest<activity\n    android:name=\"com.yalantis.ucrop.UCropActivity\"\n    android:screenOrientation=\"portrait\"\n    android:theme=\"@style/Theme.AppCompat.Light.NoActionBar\"/>");
                    e.printStackTrace();
                }
            } else {
                i.g("mCropProvider");
                throw null;
            }
        } else {
            i.f("file");
            throw null;
        }
    }

    public final void z(File file) {
        Intent intent = new Intent();
        intent.setData(Uri.fromFile(file));
        intent.putExtra("extra.file_path", file.getAbsolutePath());
        setResult(-1, intent);
        finish();
    }
}
