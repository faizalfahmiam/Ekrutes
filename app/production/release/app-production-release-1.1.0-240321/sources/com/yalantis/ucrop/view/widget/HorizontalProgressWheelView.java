package com.yalantis.ucrop.view.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.karumi.dexter.R;

public class HorizontalProgressWheelView extends View {
    public final Rect f = new Rect();
    public a g;
    public float h;
    public Paint i;
    public int j = getContext().getResources().getDimensionPixelSize(R.dimen.ucrop_width_horizontal_wheel_progress_line);
    public int k = getContext().getResources().getDimensionPixelSize(R.dimen.ucrop_height_horizontal_wheel_progress_line);
    public int l = getContext().getResources().getDimensionPixelSize(R.dimen.ucrop_margin_horizontal_wheel_progress_line);
    public boolean m;
    public float n;
    public int o = u0.h.c.a.b(getContext(), R.color.ucrop_color_progress_wheel_line);

    public interface a {
        void a(float f, float f2);

        void b();

        void c();
    }

    public HorizontalProgressWheelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Paint paint = new Paint(1);
        this.i = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.i.setStrokeWidth((float) this.j);
    }

    public void onDraw(Canvas canvas) {
        Paint paint;
        float f2;
        super.onDraw(canvas);
        canvas.getClipBounds(this.f);
        int width = this.f.width();
        int i2 = this.j;
        int i3 = this.l;
        int i4 = width / (i2 + i3);
        float f3 = this.n % ((float) (i3 + i2));
        this.i.setColor(getResources().getColor(R.color.ucrop_color_progress_wheel_line));
        for (int i5 = 0; i5 < i4; i5++) {
            int i6 = i4 / 4;
            if (i5 < i6) {
                paint = this.i;
                f2 = (float) i5;
            } else if (i5 > (i4 * 3) / 4) {
                paint = this.i;
                f2 = (float) (i4 - i5);
            } else {
                this.i.setAlpha(255);
                float f4 = -f3;
                Rect rect = this.f;
                float f5 = ((float) rect.left) + f4 + ((float) ((this.j + this.l) * i5));
                float centerY = ((float) rect.centerY()) - (((float) this.k) / 4.0f);
                Rect rect2 = this.f;
                canvas.drawLine(f5, centerY, f4 + ((float) rect2.left) + ((float) ((this.j + this.l) * i5)), (((float) this.k) / 4.0f) + ((float) rect2.centerY()), this.i);
            }
            paint.setAlpha((int) ((f2 / ((float) i6)) * 255.0f));
            float f42 = -f3;
            Rect rect3 = this.f;
            float f52 = ((float) rect3.left) + f42 + ((float) ((this.j + this.l) * i5));
            float centerY2 = ((float) rect3.centerY()) - (((float) this.k) / 4.0f);
            Rect rect22 = this.f;
            canvas.drawLine(f52, centerY2, f42 + ((float) rect22.left) + ((float) ((this.j + this.l) * i5)), (((float) this.k) / 4.0f) + ((float) rect22.centerY()), this.i);
        }
        this.i.setColor(this.o);
        canvas.drawLine((float) this.f.centerX(), ((float) this.f.centerY()) - (((float) this.k) / 2.0f), (float) this.f.centerX(), (((float) this.k) / 2.0f) + ((float) this.f.centerY()), this.i);
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.h = motionEvent.getX();
        } else if (action == 1) {
            a aVar = this.g;
            if (aVar != null) {
                this.m = false;
                aVar.b();
            }
        } else if (action == 2) {
            float x = motionEvent.getX() - this.h;
            if (x != 0.0f) {
                if (!this.m) {
                    this.m = true;
                    a aVar2 = this.g;
                    if (aVar2 != null) {
                        aVar2.c();
                    }
                }
                this.n -= x;
                postInvalidate();
                this.h = motionEvent.getX();
                a aVar3 = this.g;
                if (aVar3 != null) {
                    aVar3.a(-x, this.n);
                }
            }
        }
        return true;
    }

    public void setMiddleLineColor(int i2) {
        this.o = i2;
        invalidate();
    }

    public void setScrollingListener(a aVar) {
        this.g = aVar;
    }
}
