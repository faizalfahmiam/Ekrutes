package m0.g.b.a.i;

import android.graphics.Paint;
import m0.g.b.a.j.f;

public abstract class a extends i {
    public m0.g.b.a.c.a b;
    public Paint c;
    public Paint d;
    public Paint e;
    public Paint f;

    public a(f fVar, m0.g.b.a.c.a aVar) {
        super(fVar);
        this.b = aVar;
        if (fVar != null) {
            this.d = new Paint(1);
            Paint paint = new Paint();
            this.c = paint;
            paint.setColor(-7829368);
            this.c.setStrokeWidth(1.0f);
            this.c.setStyle(Paint.Style.STROKE);
            this.c.setAlpha(90);
            Paint paint2 = new Paint();
            this.e = paint2;
            paint2.setColor(-16777216);
            this.e.setStrokeWidth(1.0f);
            this.e.setStyle(Paint.Style.STROKE);
            Paint paint3 = new Paint(1);
            this.f = paint3;
            paint3.setStyle(Paint.Style.STROKE);
        }
    }
}
