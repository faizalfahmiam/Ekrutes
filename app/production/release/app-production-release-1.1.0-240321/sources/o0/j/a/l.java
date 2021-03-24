package o0.j.a;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import com.karumi.dexter.R;
import java.util.HashMap;
import o0.j.a.k;

public class l extends BaseAdapter {
    public int f;
    public int g;
    public int h;
    public Context i;
    public HashMap<String, Integer> j;
    public b k;
    public final k.a l = new a();

    public class a implements k.a {
        public a() {
        }
    }

    public interface b {
    }

    public l(Context context) {
        this.i = context;
        this.f = 0;
        this.g = 11;
        this.h = 7;
        notifyDataSetInvalidated();
    }

    public int getCount() {
        return 1;
    }

    public Object getItem(int i2) {
        return null;
    }

    public long getItemId(int i2) {
        return (long) i2;
    }

    public View getView(int i2, View view, ViewGroup viewGroup) {
        k kVar;
        if (view != null) {
            kVar = (k) view;
        } else {
            kVar = new k(this.i);
            HashMap<String, Integer> hashMap = this.j;
            if (hashMap.containsKey("monthBgSelectedColor")) {
                kVar.s = hashMap.get("monthBgSelectedColor").intValue();
            }
            if (hashMap.containsKey("monthFontColorNormal")) {
                kVar.t = hashMap.get("monthFontColorNormal").intValue();
            }
            if (hashMap.containsKey("monthFontColorSelected")) {
                kVar.u = hashMap.get("monthFontColorSelected").intValue();
            }
            if (hashMap.containsKey("monthFontColorDisabled")) {
                kVar.v = hashMap.get("monthFontColorDisabled").intValue();
            }
            Paint paint = new Paint();
            kVar.n = paint;
            paint.setAntiAlias(true);
            int i3 = kVar.s;
            if (i3 != 0) {
                kVar.n.setColor(i3);
            }
            kVar.n.setTextAlign(Paint.Align.CENTER);
            kVar.n.setStyle(Paint.Style.FILL);
            kVar.n.setFakeBoldText(true);
            Paint paint2 = new Paint();
            kVar.l = paint2;
            paint2.setAntiAlias(true);
            int i4 = kVar.t;
            if (i4 != 0) {
                kVar.l.setColor(i4);
            }
            kVar.l.setTextSize((float) kVar.p);
            kVar.l.setTextAlign(Paint.Align.CENTER);
            kVar.l.setStyle(Paint.Style.FILL);
            kVar.l.setFakeBoldText(false);
            Paint paint3 = new Paint();
            kVar.m = paint3;
            paint3.setAntiAlias(true);
            int i5 = kVar.v;
            if (i5 != 0) {
                kVar.m.setColor(i5);
            }
            kVar.m.setTextSize((float) kVar.p);
            kVar.m.setTextAlign(Paint.Align.CENTER);
            kVar.m.setStyle(Paint.Style.FILL);
            kVar.m.setFakeBoldText(false);
            kVar.setLayoutParams(new AbsListView.LayoutParams(-1, -1));
            kVar.setClickable(true);
            kVar.A = this.l;
        }
        kVar.setBackgroundDrawable(this.i.getDrawable(R.drawable.month_ripplr));
        int i6 = this.h;
        int i7 = this.f;
        int i8 = this.g;
        kVar.z = i6;
        kVar.x = i7;
        kVar.w = i8;
        kVar.g = 12;
        kVar.h = 3;
        kVar.invalidate();
        return kVar;
    }
}
