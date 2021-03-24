package o0.g.b.a.j;

import android.graphics.Paint;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.Log;
import o0.g.b.a.e.b;

public abstract class e {
    public static DisplayMetrics a;
    public static final float b = Float.intBitsToFloat(1);
    public static Rect c = new Rect();
    public static Paint.FontMetrics d = new Paint.FontMetrics();
    public static Rect e = new Rect();
    public static Rect f = new Rect();
    public static Rect g = new Rect();
    public static Paint.FontMetrics h = new Paint.FontMetrics();

    static {
        Double.longBitsToDouble(1);
        new b(1);
    }

    public static int a(Paint paint, String str) {
        Rect rect = c;
        rect.set(0, 0, 0, 0);
        paint.getTextBounds(str, 0, str.length(), rect);
        return rect.height();
    }

    public static b b(Paint paint, String str) {
        b b2 = b.b(0.0f, 0.0f);
        Rect rect = e;
        rect.set(0, 0, 0, 0);
        paint.getTextBounds(str, 0, str.length(), rect);
        b2.b = (float) rect.width();
        b2.c = (float) rect.height();
        return b2;
    }

    public static int c(Paint paint, String str) {
        return (int) paint.measureText(str);
    }

    public static float d(float f2) {
        DisplayMetrics displayMetrics = a;
        if (displayMetrics != null) {
            return f2 * displayMetrics.density;
        }
        Log.e("MPChartLib-Utils", "Utils NOT INITIALIZED. You need to call Utils.init(...) at least once before calling Utils.convertDpToPixel(...). Otherwise conversion does not take place.");
        return f2;
    }

    public static float e(float f2) {
        while (f2 < 0.0f) {
            f2 += 360.0f;
        }
        return f2 % 360.0f;
    }

    public static void f(c cVar, float f2, float f3, c cVar2) {
        double d2 = (double) f2;
        double d3 = (double) f3;
        cVar2.b = (float) ((Math.cos(Math.toRadians(d3)) * d2) + ((double) cVar.b));
        cVar2.c = (float) ((Math.sin(Math.toRadians(d3)) * d2) + ((double) cVar.c));
    }

    public static b g(float f2, float f3, float f4) {
        double d2 = (double) (f4 * 0.017453292f);
        return b.b(Math.abs(((float) Math.sin(d2)) * f3) + Math.abs(((float) Math.cos(d2)) * f2), Math.abs(f3 * ((float) Math.cos(d2))) + Math.abs(f2 * ((float) Math.sin(d2))));
    }

    public static double h(double d2) {
        if (d2 == Double.POSITIVE_INFINITY) {
            return d2;
        }
        double d3 = d2 + 0.0d;
        return Double.longBitsToDouble(Double.doubleToRawLongBits(d3) + (d3 >= 0.0d ? 1 : -1));
    }

    public static float i(double d2) {
        if (Double.isInfinite(d2) || Double.isNaN(d2) || d2 == 0.0d) {
            return 0.0f;
        }
        float pow = (float) Math.pow(10.0d, (double) (1 - ((int) ((float) Math.ceil((double) ((float) Math.log10(d2 < 0.0d ? -d2 : d2)))))));
        return ((float) Math.round(d2 * ((double) pow))) / pow;
    }
}
