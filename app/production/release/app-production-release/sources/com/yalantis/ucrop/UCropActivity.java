package com.yalantis.ucrop;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.yalantis.ucrop.view.GestureCropImageView;
import com.yalantis.ucrop.view.OverlayView;
import com.yalantis.ucrop.view.UCropView;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import m0.k.a.j.d;
import m0.k.a.m.c;
import s0.b.c.h;

public class UCropActivity extends h {
    public static final Bitmap.CompressFormat X = Bitmap.CompressFormat.JPEG;
    public int A;
    public int B;
    public int C;
    public boolean D;
    public boolean E = true;
    public UCropView F;
    public GestureCropImageView G;
    public OverlayView H;
    public ViewGroup I;
    public ViewGroup J;
    public ViewGroup K;
    public ViewGroup L;
    public ViewGroup M;
    public ViewGroup N;
    public List<ViewGroup> O = new ArrayList();
    public TextView P;
    public TextView Q;
    public View R;
    public Bitmap.CompressFormat S = X;
    public int T = 90;
    public int[] U = {1, 2, 3};
    public c.a V = new a();
    public final View.OnClickListener W = new b();
    public String u;
    public int v;
    public int w;
    public int x;
    public int y;
    public int z;

    public class a implements c.a {
        public a() {
        }

        public void a(float f) {
            TextView textView = UCropActivity.this.P;
            if (textView != null) {
                textView.setText(String.format(Locale.getDefault(), "%.1f°", Float.valueOf(f)));
            }
        }

        public void b(float f) {
            TextView textView = UCropActivity.this.Q;
            if (textView != null) {
                textView.setText(String.format(Locale.getDefault(), "%d%%", Integer.valueOf((int) (f * 100.0f))));
            }
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        public void onClick(View view) {
            if (!view.isSelected()) {
                UCropActivity uCropActivity = UCropActivity.this;
                int id = view.getId();
                Bitmap.CompressFormat compressFormat = UCropActivity.X;
                uCropActivity.z(id);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:64:0x04dd  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x04f0  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x04f7  */
    @Override // androidx.activity.ComponentActivity, s0.h.b.f, s0.b.c.h, s0.l.b.e
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onCreate(android.os.Bundle r27) {
        /*
        // Method dump skipped, instructions count: 1315
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yalantis.ucrop.UCropActivity.onCreate(android.os.Bundle):void");
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(2131623936, menu);
        MenuItem findItem = menu.findItem(2131362257);
        Drawable icon = findItem.getIcon();
        if (icon != null) {
            try {
                icon.mutate();
                icon.setColorFilter(this.y, PorterDuff.Mode.SRC_ATOP);
                findItem.setIcon(icon);
            } catch (IllegalStateException e) {
                Log.i("UCropActivity", String.format("%s - %s", e.getMessage(), getString(2131886364)));
            }
            ((Animatable) findItem.getIcon()).start();
        }
        MenuItem findItem2 = menu.findItem(2131362256);
        int i = this.B;
        Object obj = s0.h.c.a.a;
        Drawable drawable = getDrawable(i);
        if (drawable != null) {
            drawable.mutate();
            drawable.setColorFilter(this.y, PorterDuff.Mode.SRC_ATOP);
            findItem2.setIcon(drawable);
        }
        return true;
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 2131362256) {
            this.R.setClickable(true);
            this.E = true;
            q();
            GestureCropImageView gestureCropImageView = this.G;
            Bitmap.CompressFormat compressFormat = this.S;
            int i = this.T;
            m0.k.a.h hVar = new m0.k.a.h(this);
            gestureCropImageView.i();
            gestureCropImageView.setImageToWrapCropBounds(false);
            new m0.k.a.k.a(gestureCropImageView.getContext(), gestureCropImageView.getViewBitmap(), new d(gestureCropImageView.u, m0.k.a.a.b3(gestureCropImageView.f), gestureCropImageView.getCurrentScale(), gestureCropImageView.getCurrentAngle()), new m0.k.a.j.b(gestureCropImageView.D, gestureCropImageView.E, compressFormat, i, gestureCropImageView.getImageInputPath(), gestureCropImageView.getImageOutputPath(), gestureCropImageView.getExifInfo()), hVar).execute(new Void[0]);
        } else if (menuItem.getItemId() == 16908332) {
            onBackPressed();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    public boolean onPrepareOptionsMenu(Menu menu) {
        menu.findItem(2131362256).setVisible(!this.E);
        menu.findItem(2131362257).setVisible(this.E);
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // s0.b.c.h, s0.l.b.e
    public void onStop() {
        super.onStop();
        GestureCropImageView gestureCropImageView = this.G;
        if (gestureCropImageView != null) {
            gestureCropImageView.i();
        }
    }

    public final void x(int i) {
        GestureCropImageView gestureCropImageView = this.G;
        int[] iArr = this.U;
        boolean z2 = false;
        gestureCropImageView.setScaleEnabled(iArr[i] == 3 || iArr[i] == 1);
        GestureCropImageView gestureCropImageView2 = this.G;
        int[] iArr2 = this.U;
        if (iArr2[i] == 3 || iArr2[i] == 2) {
            z2 = true;
        }
        gestureCropImageView2.setRotateEnabled(z2);
    }

    public void y(Throwable th) {
        setResult(96, new Intent().putExtra("com.yalantis.ucrop.Error", th));
    }

    public final void z(int i) {
        if (this.D) {
            this.I.setSelected(i == 2131362419);
            this.J.setSelected(i == 2131362420);
            this.K.setSelected(i == 2131362421);
            int i2 = 8;
            this.L.setVisibility(i == 2131362419 ? 0 : 8);
            this.M.setVisibility(i == 2131362420 ? 0 : 8);
            ViewGroup viewGroup = this.N;
            if (i == 2131362421) {
                i2 = 0;
            }
            viewGroup.setVisibility(i2);
            if (i == 2131362421) {
                x(0);
            } else if (i == 2131362420) {
                x(1);
            } else {
                x(2);
            }
        }
    }
}
