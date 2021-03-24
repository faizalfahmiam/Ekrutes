package o0.c;

import android.annotation.SuppressLint;
import android.content.Context;
import android.hardware.Camera;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.csdev.ekrutes.industriui.webviewtes.WebviewTesActivity;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

@SuppressLint({"ViewConstructor"})
public class d extends SurfaceView implements SurfaceHolder.Callback {
    public a f;
    public SurfaceHolder g;
    public Camera h;
    public b i;
    public volatile boolean j = false;

    public d(Context context, a aVar) {
        super(context);
        this.f = aVar;
        SurfaceHolder holder = getHolder();
        this.g = holder;
        holder.addCallback(this);
        this.g.setType(3);
    }

    public void a() {
        this.j = false;
        Camera camera = this.h;
        if (camera != null) {
            camera.stopPreview();
            this.h.release();
            this.h = null;
        }
    }

    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
    }

    public void surfaceChanged(SurfaceHolder surfaceHolder, int i2, int i3, int i4) {
        int i5;
        if (this.h == null || surfaceHolder.getSurface() == null) {
            ((WebviewTesActivity) this.f).A(1122);
            return;
        }
        try {
            this.h.stopPreview();
        } catch (Exception unused) {
        }
        Camera.Parameters parameters = this.h.getParameters();
        List<Camera.Size> supportedPictureSizes = this.h.getParameters().getSupportedPictureSizes();
        Collections.sort(supportedPictureSizes, new f());
        int i6 = this.i.b;
        if (i6 == 2006) {
            i5 = 0;
        } else if (i6 == 7821) {
            i5 = supportedPictureSizes.size() - 1;
        } else if (i6 == 7895) {
            i5 = supportedPictureSizes.size() / 2;
        } else {
            throw new RuntimeException("Invalid camera resolution.");
        }
        Camera.Size size = supportedPictureSizes.get(i5);
        parameters.setPictureSize(size.width, size.height);
        requestLayout();
        this.h.setParameters(parameters);
        try {
            this.h.setDisplayOrientation(90);
            this.h.setPreviewDisplay(surfaceHolder);
            this.h.startPreview();
            this.j = true;
        } catch (IOException | NullPointerException unused2) {
            ((WebviewTesActivity) this.f).A(1122);
        }
    }

    public void surfaceCreated(SurfaceHolder surfaceHolder) {
    }

    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        Camera camera = this.h;
        if (camera != null) {
            camera.stopPreview();
        }
    }
}
