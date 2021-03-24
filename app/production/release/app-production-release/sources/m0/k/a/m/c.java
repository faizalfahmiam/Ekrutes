package m0.k.a.m;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.WindowManager;
import android.view.animation.AccelerateInterpolator;
import android.widget.ImageView;
import com.yalantis.ucrop.UCropActivity;

public class c extends ImageView {
    public final float[] f;
    public final float[] g;
    public final float[] h;
    public Matrix i;
    public int j;
    public int k;
    public a l;
    public float[] m;
    public float[] n;
    public boolean o;
    public boolean p;
    public int q;
    public String r;
    public String s;
    public m0.k.a.j.c t;

    public interface a {
    }

    public c(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public c(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f = new float[8];
        this.g = new float[2];
        this.h = new float[9];
        this.i = new Matrix();
        this.o = false;
        this.p = false;
        this.q = 0;
        c();
    }

    public float a(Matrix matrix) {
        matrix.getValues(this.h);
        float[] fArr = this.h;
        matrix.getValues(fArr);
        return (float) (-(Math.atan2((double) fArr[1], (double) this.h[0]) * 57.29577951308232d));
    }

    public float b(Matrix matrix) {
        matrix.getValues(this.h);
        double pow = Math.pow((double) this.h[0], 2.0d);
        matrix.getValues(this.h);
        return (float) Math.sqrt(Math.pow((double) this.h[3], 2.0d) + pow);
    }

    public void c() {
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    public void d() {
        Drawable drawable = getDrawable();
        if (drawable != null) {
            float intrinsicWidth = (float) drawable.getIntrinsicWidth();
            float intrinsicHeight = (float) drawable.getIntrinsicHeight();
            Log.d("TransformImageView", String.format("Image size: [%d:%d]", Integer.valueOf((int) intrinsicWidth), Integer.valueOf((int) intrinsicHeight)));
            RectF rectF = new RectF(0.0f, 0.0f, intrinsicWidth, intrinsicHeight);
            this.m = m0.k.a.a.A0(rectF);
            this.n = m0.k.a.a.w0(rectF);
            this.p = true;
            a aVar = this.l;
            if (aVar != null) {
                UCropActivity.a aVar2 = (UCropActivity.a) aVar;
                UCropActivity.this.F.animate().alpha(1.0f).setDuration(300).setInterpolator(new AccelerateInterpolator());
                UCropActivity.this.R.setClickable(false);
                UCropActivity uCropActivity = UCropActivity.this;
                uCropActivity.E = false;
                uCropActivity.q();
            }
        }
    }

    public void e(float f2, float f3, float f4) {
        if (f2 != 0.0f) {
            this.i.postRotate(f2, f3, f4);
            setImageMatrix(this.i);
            a aVar = this.l;
            if (aVar != null) {
                ((UCropActivity.a) aVar).a(a(this.i));
            }
        }
    }

    public void f(float f2, float f3, float f4) {
        if (f2 != 0.0f) {
            this.i.postScale(f2, f2, f3, f4);
            setImageMatrix(this.i);
            a aVar = this.l;
            if (aVar != null) {
                ((UCropActivity.a) aVar).b(b(this.i));
            }
        }
    }

    public void g(float f2, float f3) {
        if (f2 != 0.0f || f3 != 0.0f) {
            this.i.postTranslate(f2, f3);
            setImageMatrix(this.i);
        }
    }

    public float getCurrentAngle() {
        return a(this.i);
    }

    public float getCurrentScale() {
        return b(this.i);
    }

    public m0.k.a.j.c getExifInfo() {
        return this.t;
    }

    public String getImageInputPath() {
        return this.r;
    }

    public String getImageOutputPath() {
        return this.s;
    }

    public int getMaxBitmapSize() {
        int i2;
        if (this.q <= 0) {
            WindowManager windowManager = (WindowManager) getContext().getSystemService("window");
            Point point = new Point();
            if (windowManager != null) {
                windowManager.getDefaultDisplay().getSize(point);
            }
            int i3 = point.x;
            int i4 = point.y;
            int sqrt = (int) Math.sqrt(Math.pow((double) i4, 2.0d) + Math.pow((double) i3, 2.0d));
            Canvas canvas = new Canvas();
            int min = Math.min(canvas.getMaximumBitmapWidth(), canvas.getMaximumBitmapHeight());
            if (min > 0) {
                sqrt = Math.min(sqrt, min);
            }
            try {
                i2 = m0.k.a.a.O0();
            } catch (Exception e) {
                Log.d("EglUtils", "getMaxTextureSize: ", e);
                i2 = 0;
            }
            if (i2 > 0) {
                sqrt = Math.min(sqrt, i2);
            }
            m0.b.a.a.a.B("maxBitmapSize: ", sqrt, "BitmapLoadUtils");
            this.q = sqrt;
        }
        return this.q;
    }

    public Bitmap getViewBitmap() {
        if (getDrawable() == null || !(getDrawable() instanceof m0.k.a.l.a)) {
            return null;
        }
        return ((m0.k.a.l.a) getDrawable()).b;
    }

    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        if (z || (this.o && !this.p)) {
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            this.j = (getWidth() - getPaddingRight()) - paddingLeft;
            this.k = (getHeight() - getPaddingBottom()) - paddingTop;
            d();
        }
    }

    public void setImageBitmap(Bitmap bitmap) {
        setImageDrawable(new m0.k.a.l.a(bitmap));
    }

    public void setImageMatrix(Matrix matrix) {
        super.setImageMatrix(matrix);
        this.i.set(matrix);
        this.i.mapPoints(this.f, this.m);
        this.i.mapPoints(this.g, this.n);
    }

    public void setMaxBitmapSize(int i2) {
        this.q = i2;
    }

    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType == ImageView.ScaleType.MATRIX) {
            super.setScaleType(scaleType);
        } else {
            Log.w("TransformImageView", "Invalid ScaleType. Only ScaleType.MATRIX can be used");
        }
    }

    public void setTransformImageListener(a aVar) {
        this.l = aVar;
    }
}
