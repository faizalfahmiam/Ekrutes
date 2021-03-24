package m0.g.b.a.i;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import com.karumi.dexter.R;
import m0.g.b.a.a.a;
import m0.g.b.a.f.b;
import m0.g.b.a.j.e;
import m0.g.b.a.j.f;

public abstract class c extends i {
    public a b;
    public Paint c;
    public Paint d;
    public Paint e;

    public c(a aVar, f fVar) {
        super(fVar);
        this.b = aVar;
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setStyle(Paint.Style.FILL);
        new Paint(4);
        Paint paint2 = new Paint(1);
        this.e = paint2;
        paint2.setColor(Color.rgb(63, 63, 63));
        this.e.setTextAlign(Paint.Align.CENTER);
        this.e.setTextSize(e.d(9.0f));
        Paint paint3 = new Paint(1);
        this.d = paint3;
        paint3.setStyle(Paint.Style.STROKE);
        this.d.setStrokeWidth(2.0f);
        this.d.setColor(Color.rgb(255, 187, (int) R.styleable.AppCompatTheme_windowActionBar));
    }

    public abstract void a(Canvas canvas);

    public abstract void b(Canvas canvas);

    public abstract void c(Canvas canvas, b[] bVarArr);

    public void d(Canvas canvas, m0.g.b.a.e.c cVar, float f, m0.g.b.a.d.c cVar2, int i, float f2, float f3, int i2) {
        this.e.setColor(i2);
        canvas.drawText(((m0.g.b.a.e.b) cVar).a.format((double) f), f2, f3, this.e);
    }

    public abstract void e(Canvas canvas);
}
