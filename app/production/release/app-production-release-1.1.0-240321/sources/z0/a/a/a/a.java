package z0.a.a.a;

import android.content.Context;
import android.graphics.Rect;
import android.hardware.Camera;
import android.os.Handler;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.karumi.dexter.R;
import java.util.Objects;
import p0.a.a.a.u0.m.o1.c;

public abstract class a extends FrameLayout implements Camera.PreviewCallback {
    public e f;
    public d g;
    public f h;
    public Rect i;
    public c j;
    public Boolean k;
    public boolean l = true;
    public boolean m = true;
    public boolean n = true;
    public int o = getResources().getColor(R.color.viewfinder_laser);
    public int p = getResources().getColor(R.color.viewfinder_border);
    public int q = getResources().getColor(R.color.viewfinder_mask);
    public int r = getResources().getInteger(R.integer.viewfinder_border_width);
    public int s = getResources().getInteger(R.integer.viewfinder_border_length);
    public boolean t = false;
    public int u = 0;
    public boolean v = false;
    public float w = 1.0f;
    public float x = 0.1f;

    public a(Context context) {
        super(context);
        g gVar = new g(getContext());
        gVar.setBorderColor(this.p);
        gVar.setLaserColor(this.o);
        gVar.setLaserEnabled(this.n);
        gVar.setBorderStrokeWidth(this.r);
        gVar.setBorderLineLength(this.s);
        gVar.setMaskColor(this.q);
        gVar.setBorderCornerRounded(this.t);
        gVar.setBorderCornerRadius(this.u);
        gVar.setSquareViewFinder(this.v);
        gVar.setViewFinderOffset(0);
        this.h = gVar;
    }

    public void a() {
        int numberOfCameras = Camera.getNumberOfCameras();
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        int i2 = 0;
        int i3 = -1;
        while (true) {
            if (i2 >= numberOfCameras) {
                i2 = i3;
                break;
            }
            Camera.getCameraInfo(i2, cameraInfo);
            if (cameraInfo.facing == 0) {
                break;
            }
            i3 = i2;
            i2++;
        }
        if (this.j == null) {
            this.j = new c(this);
        }
        c cVar = this.j;
        Objects.requireNonNull(cVar);
        new Handler(cVar.getLooper()).post(new b(cVar, i2));
    }

    public boolean getFlash() {
        e eVar = this.f;
        return eVar != null && c.Q(eVar.a) && this.f.a.getParameters().getFlashMode().equals("torch");
    }

    public int getRotationCount() {
        return this.g.getDisplayOrientation() / 90;
    }

    public void setAspectTolerance(float f2) {
        this.x = f2;
    }

    public void setAutoFocus(boolean z) {
        this.l = z;
        d dVar = this.g;
        if (dVar != null) {
            dVar.setAutoFocus(z);
        }
    }

    public void setBorderAlpha(float f2) {
        this.w = f2;
        this.h.setBorderAlpha(f2);
        g gVar = (g) this.h;
        gVar.a();
        gVar.invalidate();
    }

    public void setBorderColor(int i2) {
        this.p = i2;
        this.h.setBorderColor(i2);
        g gVar = (g) this.h;
        gVar.a();
        gVar.invalidate();
    }

    public void setBorderCornerRadius(int i2) {
        this.u = i2;
        this.h.setBorderCornerRadius(i2);
        g gVar = (g) this.h;
        gVar.a();
        gVar.invalidate();
    }

    public void setBorderLineLength(int i2) {
        this.s = i2;
        this.h.setBorderLineLength(i2);
        g gVar = (g) this.h;
        gVar.a();
        gVar.invalidate();
    }

    public void setBorderStrokeWidth(int i2) {
        this.r = i2;
        this.h.setBorderStrokeWidth(i2);
        g gVar = (g) this.h;
        gVar.a();
        gVar.invalidate();
    }

    public void setFlash(boolean z) {
        String str;
        this.k = Boolean.valueOf(z);
        e eVar = this.f;
        if (eVar != null && c.Q(eVar.a)) {
            Camera.Parameters parameters = this.f.a.getParameters();
            if (z) {
                str = "torch";
                if (parameters.getFlashMode().equals(str)) {
                    return;
                }
            } else {
                str = "off";
                if (parameters.getFlashMode().equals(str)) {
                    return;
                }
            }
            parameters.setFlashMode(str);
            this.f.a.setParameters(parameters);
        }
    }

    public void setIsBorderCornerRounded(boolean z) {
        this.t = z;
        this.h.setBorderCornerRounded(z);
        g gVar = (g) this.h;
        gVar.a();
        gVar.invalidate();
    }

    public void setLaserColor(int i2) {
        this.o = i2;
        this.h.setLaserColor(i2);
        g gVar = (g) this.h;
        gVar.a();
        gVar.invalidate();
    }

    public void setLaserEnabled(boolean z) {
        this.n = z;
        this.h.setLaserEnabled(z);
        g gVar = (g) this.h;
        gVar.a();
        gVar.invalidate();
    }

    public void setMaskColor(int i2) {
        this.q = i2;
        this.h.setMaskColor(i2);
        g gVar = (g) this.h;
        gVar.a();
        gVar.invalidate();
    }

    public void setShouldScaleToFill(boolean z) {
        this.m = z;
    }

    public void setSquareViewFinder(boolean z) {
        this.v = z;
        this.h.setSquareViewFinder(z);
        g gVar = (g) this.h;
        gVar.a();
        gVar.invalidate();
    }

    public void setupCameraPreview(e eVar) {
        this.f = eVar;
        if (eVar != null) {
            setupLayout(eVar);
            g gVar = (g) this.h;
            gVar.a();
            gVar.invalidate();
            Boolean bool = this.k;
            if (bool != null) {
                setFlash(bool.booleanValue());
            }
            setAutoFocus(this.l);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v9, resolved type: android.widget.RelativeLayout */
    /* JADX WARN: Multi-variable type inference failed */
    public final void setupLayout(e eVar) {
        d dVar;
        removeAllViews();
        d dVar2 = new d(getContext(), eVar, this);
        this.g = dVar2;
        dVar2.setAspectTolerance(this.x);
        this.g.setShouldScaleToFill(this.m);
        if (!this.m) {
            RelativeLayout relativeLayout = new RelativeLayout(getContext());
            relativeLayout.setGravity(17);
            relativeLayout.setBackgroundColor(-16777216);
            relativeLayout.addView(this.g);
            dVar = relativeLayout;
        } else {
            dVar = this.g;
        }
        addView(dVar);
        f fVar = this.h;
        if (fVar instanceof View) {
            addView((View) fVar);
            return;
        }
        throw new IllegalArgumentException("IViewFinder object returned by 'createViewFinderView()' should be instance of android.view.View");
    }
}
