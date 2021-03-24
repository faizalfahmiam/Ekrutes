package x0.a.a.a;

import android.content.Context;
import android.graphics.Point;
import android.hardware.Camera;
import android.os.Handler;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import java.util.List;
import n0.a.a.a.u0.m.o1.c;

public class d extends SurfaceView implements SurfaceHolder.Callback {
    public static final /* synthetic */ int p = 0;
    public e f;
    public Handler g;
    public boolean h = true;
    public boolean i = true;
    public boolean j = false;
    public boolean k = true;
    public Camera.PreviewCallback l;
    public float m = 0.1f;
    public Runnable n = new a();
    public Camera.AutoFocusCallback o = new b();

    public class a implements Runnable {
        public a() {
        }

        public void run() {
            d dVar = d.this;
            if (dVar.f != null && dVar.h && dVar.i && dVar.j) {
                dVar.a();
            }
        }
    }

    public class b implements Camera.AutoFocusCallback {
        public b() {
        }

        public void onAutoFocus(boolean z, Camera camera) {
            d dVar = d.this;
            int i = d.p;
            dVar.b();
        }
    }

    public d(Context context, e eVar, Camera.PreviewCallback previewCallback) {
        super(context);
        this.f = eVar;
        this.l = previewCallback;
        this.g = new Handler();
        getHolder().addCallback(this);
        getHolder().setType(3);
    }

    private Camera.Size getOptimalPreviewSize() {
        e eVar = this.f;
        Camera.Size size = null;
        if (eVar == null) {
            return null;
        }
        List<Camera.Size> supportedPreviewSizes = eVar.a.getParameters().getSupportedPreviewSizes();
        int width = getWidth();
        int height = getHeight();
        if (c.I(getContext()) == 1) {
            height = width;
            width = height;
        }
        double d = ((double) width) / ((double) height);
        if (supportedPreviewSizes == null) {
            return null;
        }
        double d2 = Double.MAX_VALUE;
        double d3 = Double.MAX_VALUE;
        for (Camera.Size size2 : supportedPreviewSizes) {
            if (Math.abs((((double) size2.width) / ((double) size2.height)) - d) <= ((double) this.m) && ((double) Math.abs(size2.height - height)) < d3) {
                d3 = (double) Math.abs(size2.height - height);
                size = size2;
            }
        }
        if (size == null) {
            for (Camera.Size size3 : supportedPreviewSizes) {
                if (((double) Math.abs(size3.height - height)) < d2) {
                    size = size3;
                    d2 = (double) Math.abs(size3.height - height);
                }
            }
        }
        return size;
    }

    public void a() {
        try {
            this.f.a.autoFocus(this.o);
        } catch (RuntimeException unused) {
            b();
        }
    }

    public final void b() {
        this.g.postDelayed(this.n, 1000);
    }

    public final void c(int i2, int i3) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (getDisplayOrientation() % 180 != 0) {
            i3 = i2;
            i2 = i3;
        }
        if (this.k) {
            float f2 = (float) i2;
            float width = ((float) ((View) getParent()).getWidth()) / f2;
            float f3 = (float) i3;
            float height = ((float) ((View) getParent()).getHeight()) / f3;
            if (width <= height) {
                width = height;
            }
            i2 = Math.round(f2 * width);
            i3 = Math.round(f3 * width);
        }
        layoutParams.width = i2;
        layoutParams.height = i3;
        setLayoutParams(layoutParams);
    }

    public void d() {
        Camera.Size optimalPreviewSize = getOptimalPreviewSize();
        Camera.Parameters parameters = this.f.a.getParameters();
        parameters.setPreviewSize(optimalPreviewSize.width, optimalPreviewSize.height);
        this.f.a.setParameters(parameters);
        Point point = new Point(getWidth(), getHeight());
        if (getDisplayOrientation() % 180 != 0) {
            point = new Point(point.y, point.x);
        }
        float f2 = ((float) optimalPreviewSize.width) / ((float) optimalPreviewSize.height);
        int i2 = point.x;
        float f3 = (float) i2;
        int i3 = point.y;
        float f4 = (float) i3;
        if (f3 / f4 > f2) {
            i2 = (int) (f4 * f2);
        } else {
            i3 = (int) (f3 / f2);
        }
        c(i2, i3);
    }

    public void e() {
        if (this.f != null) {
            try {
                getHolder().addCallback(this);
                this.h = true;
                d();
                this.f.a.setPreviewDisplay(getHolder());
                this.f.a.setDisplayOrientation(getDisplayOrientation());
                this.f.a.setOneShotPreviewCallback(this.l);
                this.f.a.startPreview();
                if (!this.i) {
                    return;
                }
                if (this.j) {
                    a();
                } else {
                    b();
                }
            } catch (Exception e) {
                Log.e("CameraPreview", e.toString(), e);
            }
        }
    }

    public void f() {
        if (this.f != null) {
            try {
                this.h = false;
                getHolder().removeCallback(this);
                this.f.a.cancelAutoFocus();
                this.f.a.setOneShotPreviewCallback(null);
                this.f.a.stopPreview();
            } catch (Exception e) {
                Log.e("CameraPreview", e.toString(), e);
            }
        }
    }

    public int getDisplayOrientation() {
        int i2 = 0;
        if (this.f == null) {
            return 0;
        }
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        int i3 = this.f.b;
        if (i3 == -1) {
            Camera.getCameraInfo(0, cameraInfo);
        } else {
            Camera.getCameraInfo(i3, cameraInfo);
        }
        int rotation = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getRotation();
        if (rotation != 0) {
            if (rotation == 1) {
                i2 = 90;
            } else if (rotation == 2) {
                i2 = 180;
            } else if (rotation == 3) {
                i2 = 270;
            }
        }
        int i4 = cameraInfo.facing;
        int i5 = cameraInfo.orientation;
        return (i4 == 1 ? 360 - ((i5 + i2) % 360) : (i5 - i2) + 360) % 360;
    }

    public void setAspectTolerance(float f2) {
        this.m = f2;
    }

    public void setAutoFocus(boolean z) {
        if (this.f != null && this.h && z != this.i) {
            this.i = z;
            if (!z) {
                Log.v("CameraPreview", "Cancelling autofocus");
                this.f.a.cancelAutoFocus();
            } else if (this.j) {
                Log.v("CameraPreview", "Starting autofocus");
                a();
            } else {
                b();
            }
        }
    }

    public void setShouldScaleToFill(boolean z) {
        this.k = z;
    }

    public void surfaceChanged(SurfaceHolder surfaceHolder, int i2, int i3, int i4) {
        if (surfaceHolder.getSurface() != null) {
            f();
            e();
        }
    }

    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.j = true;
    }

    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.j = false;
        f();
    }
}
