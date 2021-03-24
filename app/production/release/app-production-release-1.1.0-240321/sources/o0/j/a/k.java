package o0.j.a;

import android.content.Context;
import android.graphics.Paint;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ListView;
import com.karumi.dexter.R;
import com.whiteelephant.monthpicker.MonthPickerView;
import java.text.DateFormatSymbols;
import java.util.Locale;
import java.util.Objects;
import o0.j.a.d;
import o0.j.a.l;

public class k extends ListView {
    public a A;
    public int f = 4;
    public int g = 4;
    public int h = 3;
    public int i = 40;
    public int j;
    public int k = 100;
    public Paint l;
    public Paint m;
    public Paint n;
    public String[] o = new DateFormatSymbols(Locale.getDefault()).getShortMonths();
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public int v;
    public int w;
    public int x;
    public int y;
    public int z = -1;

    public interface a {
    }

    public k(Context context) {
        super(context, null, R.style.MonthPickerDialogStyle);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        this.p = (int) TypedValue.applyDimension(2, 16.0f, displayMetrics);
        this.q = (int) TypedValue.applyDimension(1, 16.0f, displayMetrics);
        int i2 = getResources().getConfiguration().orientation;
        this.r = (int) TypedValue.applyDimension(1, 43.0f, displayMetrics);
        int applyDimension = (int) TypedValue.applyDimension(1, 250.0f, displayMetrics);
        this.y = applyDimension;
        this.k = (applyDimension - this.q) / 3;
        this.i = (int) TypedValue.applyDimension(1, 16.0f, displayMetrics);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x003f, code lost:
        if (r6 != 0) goto L_0x0046;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0044, code lost:
        if (r6 != 0) goto L_0x0046;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onDraw(android.graphics.Canvas r11) {
        /*
        // Method dump skipped, instructions count: 112
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.j.a.k.onDraw(android.graphics.Canvas):void");
    }

    public void onMeasure(int i2, int i3) {
        setMeasuredDimension(View.MeasureSpec.getSize(i2), (this.q * 2) + (this.k * this.h));
    }

    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        this.j = i2;
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (motionEvent.getAction() == 1) {
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            int i2 = this.i;
            float f2 = (float) i2;
            int i3 = -1;
            if (x2 >= f2) {
                int i4 = this.j - i2;
                if (x2 <= ((float) i4)) {
                    int i5 = ((int) (y2 - ((float) this.q))) / this.k;
                    float f3 = x2 - f2;
                    int i6 = this.f;
                    int i7 = (i5 * i6) + ((int) ((f3 * ((float) i6)) / ((float) (i4 - i2)))) + 1;
                    if (i7 >= 0 && i7 <= this.g) {
                        i3 = -1 + i7;
                    }
                }
            }
            if (i3 >= 0 && (aVar = this.A) != null) {
                l.a aVar2 = (l.a) aVar;
                o0.b.a.a.a.B("onDayClick ", i3, "MonthViewAdapter");
                l lVar = l.this;
                if (i3 >= lVar.f && i3 <= lVar.g) {
                    o0.b.a.a.a.B("day not null && Calender in range ", i3, "MonthViewAdapter");
                    l lVar2 = l.this;
                    Objects.requireNonNull(lVar2);
                    Log.d("MonthViewAdapter", "setSelectedMonth : " + i3);
                    lVar2.h = i3;
                    lVar2.notifyDataSetChanged();
                    l.b bVar = l.this.k;
                    if (bVar != null) {
                        g gVar = (g) bVar;
                        o0.b.a.a.a.B("MonthPickerDialogStyle selected month = ", i3, "----------------");
                        MonthPickerView monthPickerView = gVar.a;
                        monthPickerView.o = i3;
                        monthPickerView.i.setText(monthPickerView.u[i3]);
                        MonthPickerView monthPickerView2 = gVar.a;
                        if (!monthPickerView2.n) {
                            monthPickerView2.g.setVisibility(8);
                            gVar.a.f.setVisibility(0);
                            MonthPickerView monthPickerView3 = gVar.a;
                            monthPickerView3.i.setTextColor(monthPickerView3.m);
                            MonthPickerView monthPickerView4 = gVar.a;
                            monthPickerView4.j.setTextColor(monthPickerView4.l);
                        }
                        d.AbstractC0119d dVar = gVar.a.r;
                        if (dVar != null) {
                            dVar.a(i3);
                        }
                    }
                }
            }
        }
        return true;
    }
}
