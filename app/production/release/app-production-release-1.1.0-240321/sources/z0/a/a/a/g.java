package z0.a.a.a;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import com.karumi.dexter.R;
import p0.a.a.a.u0.m.o1.c;

public class g extends View implements f {
    public static final int[] t = {0, 64, 128, 192, 255, 192, 128, 64};
    public Rect f;
    public int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final int l;
    public Paint m;
    public Paint n;
    public Paint o;
    public int p;
    public boolean q;
    public boolean r;
    public int s = 0;

    public g(Context context) {
        super(context);
        int color = getResources().getColor(R.color.viewfinder_laser);
        this.h = color;
        int color2 = getResources().getColor(R.color.viewfinder_mask);
        this.i = color2;
        int color3 = getResources().getColor(R.color.viewfinder_border);
        this.j = color3;
        int integer = getResources().getInteger(R.integer.viewfinder_border_width);
        this.k = integer;
        int integer2 = getResources().getInteger(R.integer.viewfinder_border_length);
        this.l = integer2;
        Paint paint = new Paint();
        this.m = paint;
        paint.setColor(color);
        this.m.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.n = paint2;
        paint2.setColor(color2);
        Paint paint3 = new Paint();
        this.o = paint3;
        paint3.setColor(color3);
        this.o.setStyle(Paint.Style.STROKE);
        this.o.setStrokeWidth((float) integer);
        this.o.setAntiAlias(true);
        this.p = integer2;
    }

    public synchronized void a() {
        int i2;
        int i3;
        Point point = new Point(getWidth(), getHeight());
        int I = c.I(getContext());
        if (this.q) {
            i3 = (int) (((float) (I != 1 ? getHeight() : getWidth())) * 0.625f);
            i2 = i3;
        } else if (I != 1) {
            int height = (int) (((float) getHeight()) * 0.625f);
            i2 = height;
            i3 = (int) (((float) height) * 1.4f);
        } else {
            i3 = (int) (((float) getWidth()) * 0.75f);
            i2 = (int) (((float) i3) * 0.75f);
        }
        if (i3 > getWidth()) {
            i3 = getWidth() - 50;
        }
        if (i2 > getHeight()) {
            i2 = getHeight() - 50;
        }
        int i4 = (point.x - i3) / 2;
        int i5 = (point.y - i2) / 2;
        int i6 = this.s;
        this.f = new Rect(i4 + i6, i5 + i6, (i4 + i3) - i6, (i5 + i2) - i6);
    }

    @Override // z0.a.a.a.f
    public Rect getFramingRect() {
        return this.f;
    }

    public void onDraw(Canvas canvas) {
        if (getFramingRect() != null) {
            int width = canvas.getWidth();
            int height = canvas.getHeight();
            Rect framingRect = getFramingRect();
            float f2 = (float) width;
            canvas.drawRect(0.0f, 0.0f, f2, (float) framingRect.top, this.n);
            canvas.drawRect(0.0f, (float) framingRect.top, (float) framingRect.left, (float) (framingRect.bottom + 1), this.n);
            canvas.drawRect((float) (framingRect.right + 1), (float) framingRect.top, f2, (float) (framingRect.bottom + 1), this.n);
            canvas.drawRect(0.0f, (float) (framingRect.bottom + 1), f2, (float) height, this.n);
            Rect framingRect2 = getFramingRect();
            Path path = new Path();
            path.moveTo((float) framingRect2.left, (float) (framingRect2.top + this.p));
            path.lineTo((float) framingRect2.left, (float) framingRect2.top);
            path.lineTo((float) (framingRect2.left + this.p), (float) framingRect2.top);
            canvas.drawPath(path, this.o);
            path.moveTo((float) framingRect2.right, (float) (framingRect2.top + this.p));
            path.lineTo((float) framingRect2.right, (float) framingRect2.top);
            path.lineTo((float) (framingRect2.right - this.p), (float) framingRect2.top);
            canvas.drawPath(path, this.o);
            path.moveTo((float) framingRect2.right, (float) (framingRect2.bottom - this.p));
            path.lineTo((float) framingRect2.right, (float) framingRect2.bottom);
            path.lineTo((float) (framingRect2.right - this.p), (float) framingRect2.bottom);
            canvas.drawPath(path, this.o);
            path.moveTo((float) framingRect2.left, (float) (framingRect2.bottom - this.p));
            path.lineTo((float) framingRect2.left, (float) framingRect2.bottom);
            path.lineTo((float) (framingRect2.left + this.p), (float) framingRect2.bottom);
            canvas.drawPath(path, this.o);
            if (this.r) {
                Rect framingRect3 = getFramingRect();
                Paint paint = this.m;
                int[] iArr = t;
                paint.setAlpha(iArr[this.g]);
                this.g = (this.g + 1) % iArr.length;
                int height2 = (framingRect3.height() / 2) + framingRect3.top;
                canvas.drawRect((float) (framingRect3.left + 2), (float) (height2 - 1), (float) (framingRect3.right - 1), (float) (height2 + 2), this.m);
                postInvalidateDelayed(80, framingRect3.left - 10, framingRect3.top - 10, framingRect3.right + 10, framingRect3.bottom + 10);
            }
        }
    }

    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        a();
    }

    @Override // z0.a.a.a.f
    public void setBorderAlpha(float f2) {
        this.o.setAlpha((int) (f2 * 255.0f));
    }

    @Override // z0.a.a.a.f
    public void setBorderColor(int i2) {
        this.o.setColor(i2);
    }

    @Override // z0.a.a.a.f
    public void setBorderCornerRadius(int i2) {
        this.o.setPathEffect(new CornerPathEffect((float) i2));
    }

    @Override // z0.a.a.a.f
    public void setBorderCornerRounded(boolean z) {
        Paint paint;
        Paint.Join join;
        if (z) {
            paint = this.o;
            join = Paint.Join.ROUND;
        } else {
            paint = this.o;
            join = Paint.Join.BEVEL;
        }
        paint.setStrokeJoin(join);
    }

    @Override // z0.a.a.a.f
    public void setBorderLineLength(int i2) {
        this.p = i2;
    }

    @Override // z0.a.a.a.f
    public void setBorderStrokeWidth(int i2) {
        this.o.setStrokeWidth((float) i2);
    }

    @Override // z0.a.a.a.f
    public void setLaserColor(int i2) {
        this.m.setColor(i2);
    }

    @Override // z0.a.a.a.f
    public void setLaserEnabled(boolean z) {
        this.r = z;
    }

    @Override // z0.a.a.a.f
    public void setMaskColor(int i2) {
        this.n.setColor(i2);
    }

    @Override // z0.a.a.a.f
    public void setSquareViewFinder(boolean z) {
        this.q = z;
    }

    public void setViewFinderOffset(int i2) {
        this.s = i2;
    }
}
