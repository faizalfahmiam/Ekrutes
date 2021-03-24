package o0.c;

import android.hardware.Camera;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.csdev.ekrutes.industriui.webviewtes.WebviewTesActivity;
import java.io.IOException;
import u0.b.c.h;
import u0.h.c.a;

public abstract class e extends h implements a {
    public d u;
    public b v;

    @Override // androidx.activity.ComponentActivity, u0.l.b.e, u0.h.b.f, u0.b.c.h
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        d dVar = new d(this, this);
        dVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        View childAt = ((ViewGroup) getWindow().getDecorView().getRootView()).getChildAt(0);
        if (childAt instanceof LinearLayout) {
            ((LinearLayout) childAt).addView(dVar, new LinearLayout.LayoutParams(1, 1));
        } else if (childAt instanceof RelativeLayout) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(1, 1);
            layoutParams.addRule(9, -1);
            layoutParams.addRule(12, -1);
            ((RelativeLayout) childAt).addView(dVar, layoutParams);
        } else if (childAt instanceof FrameLayout) {
            ((FrameLayout) childAt).addView(dVar, new FrameLayout.LayoutParams(1, 1));
        } else {
            throw new RuntimeException("Root view of the activity/fragment cannot be other than Linear/Relative/Frame layout");
        }
        this.u = dVar;
    }

    @Override // u0.l.b.e, u0.b.c.h
    public void onDestroy() {
        super.onDestroy();
        this.v = null;
        d dVar = this.u;
        if (dVar != null) {
            dVar.a();
        }
    }

    @Override // u0.l.b.e
    public void onPause() {
        super.onPause();
        d dVar = this.u;
        if (dVar != null) {
            dVar.a();
        }
    }

    @Override // u0.l.b.e
    public void onResume() {
        super.onResume();
        b bVar = this.v;
        if (bVar != null) {
            x(bVar);
        }
    }

    public void x(b bVar) {
        int i;
        if (a.a(this, "android.permission.CAMERA") != 0) {
            i = 5472;
        } else {
            boolean z = false;
            if (bVar.c == 1) {
                if (!(Camera.getNumberOfCameras() > 0 && getPackageManager().hasSystemFeature("android.hardware.camera.front"))) {
                    i = 8722;
                }
            }
            this.v = bVar;
            d dVar = this.u;
            dVar.i = bVar;
            int i2 = bVar.c;
            try {
                dVar.a();
                Camera open = Camera.open(i2);
                dVar.h = open;
                if (open != null) {
                    z = true;
                }
            } catch (Exception e) {
                Log.e("CameraPreview", "failed to open Camera");
                e.printStackTrace();
            }
            if (z) {
                if (dVar.h != null) {
                    dVar.requestLayout();
                    try {
                        dVar.h.setPreviewDisplay(dVar.g);
                        dVar.h.startPreview();
                        return;
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                } else {
                    return;
                }
            }
            ((WebviewTesActivity) dVar.f).A(1122);
            return;
        }
        ((WebviewTesActivity) this).A(i);
    }
}
