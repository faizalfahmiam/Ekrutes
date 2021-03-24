package s0.f.c;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import s0.f.b.h.d;

public class i extends View {
    public int f;
    public View g;
    public int h;

    public void a() {
        if (this.g != null) {
            ConstraintLayout.a aVar = (ConstraintLayout.a) getLayoutParams();
            ConstraintLayout.a aVar2 = (ConstraintLayout.a) this.g.getLayoutParams();
            aVar2.l0.c0 = 0;
            d.a m = aVar.l0.m();
            d.a aVar3 = d.a.FIXED;
            if (m != aVar3) {
                aVar.l0.M(aVar2.l0.r());
            }
            if (aVar.l0.q() != aVar3) {
                aVar.l0.H(aVar2.l0.l());
            }
            aVar2.l0.c0 = 8;
        }
    }

    public View getContent() {
        return this.g;
    }

    public int getEmptyVisibility() {
        return this.h;
    }

    public void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            canvas.drawRGB(223, 223, 223);
            Paint paint = new Paint();
            paint.setARGB(255, 210, 210, 210);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
            Rect rect = new Rect();
            canvas.getClipBounds(rect);
            paint.setTextSize((float) rect.height());
            int height = rect.height();
            int width = rect.width();
            paint.setTextAlign(Paint.Align.LEFT);
            paint.getTextBounds("?", 0, 1, rect);
            canvas.drawText("?", ((((float) width) / 2.0f) - (((float) rect.width()) / 2.0f)) - ((float) rect.left), ((((float) rect.height()) / 2.0f) + (((float) height) / 2.0f)) - ((float) rect.bottom), paint);
        }
    }

    public void setContentId(int i) {
        View findViewById;
        if (this.f != i) {
            View view = this.g;
            if (view != null) {
                view.setVisibility(0);
                ((ConstraintLayout.a) this.g.getLayoutParams()).a0 = false;
                this.g = null;
            }
            this.f = i;
            if (i != -1 && (findViewById = ((View) getParent()).findViewById(i)) != null) {
                findViewById.setVisibility(8);
            }
        }
    }

    public void setEmptyVisibility(int i) {
        this.h = i;
    }
}
