package com.whiteelephant.monthpicker;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.karumi.dexter.R;
import com.whiteelephant.monthpicker.YearPickerView;
import java.text.DateFormatSymbols;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import o0.j.a.c;
import o0.j.a.d;
import o0.j.a.e;
import o0.j.a.f;
import o0.j.a.g;
import o0.j.a.h;
import o0.j.a.i;
import o0.j.a.j;
import o0.j.a.l;
import o0.j.a.n;

public class MonthPickerView extends FrameLayout {
    public static int w = 1900;
    public static int x = Calendar.getInstance().get(1);
    public YearPickerView f;
    public ListView g;
    public l h;
    public TextView i;
    public TextView j;
    public TextView k;
    public int l;
    public int m;
    public boolean n;
    public int o;
    public int p;
    public d.e q;
    public d.AbstractC0119d r;
    public b s;
    public a t;
    public String[] u = new DateFormatSymbols(Locale.getDefault()).getShortMonths();
    public d.b v;

    public interface a {
    }

    public interface b {
    }

    public MonthPickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.month_picker_view, this);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, o0.f.a.a.a.a, 0, 0);
        int color = obtainStyledAttributes.getColor(1, 0);
        this.m = obtainStyledAttributes.getColor(2, 0);
        this.l = obtainStyledAttributes.getColor(3, 0);
        int color2 = obtainStyledAttributes.getColor(5, 0);
        int color3 = obtainStyledAttributes.getColor(6, 0);
        int color4 = obtainStyledAttributes.getColor(8, 0);
        int color5 = obtainStyledAttributes.getColor(9, 0);
        int color6 = obtainStyledAttributes.getColor(7, 0);
        int color7 = obtainStyledAttributes.getColor(4, 0);
        int color8 = obtainStyledAttributes.getColor(0, 0);
        color4 = color4 == 0 ? getResources().getColor(R.color.fontBlackEnable) : color4;
        color5 = color5 == 0 ? getResources().getColor(R.color.fontWhiteEnable) : color5;
        color6 = color6 == 0 ? getResources().getColor(R.color.fontBlackDisable) : color6;
        if (this.m == 0) {
            this.m = getResources().getColor(R.color.fontWhiteDisable);
        }
        if (this.l == 0) {
            this.l = getResources().getColor(R.color.fontWhiteEnable);
        }
        color7 = color7 == 0 ? getResources().getColor(R.color.fontWhiteEnable) : color7;
        color2 = color2 == 0 ? getResources().getColor(R.color.fontWhiteEnable) : color2;
        if (color == 0) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(16843829, typedValue, true);
            color = typedValue.data;
        }
        if (color3 == 0) {
            TypedValue typedValue2 = new TypedValue();
            context.getTheme().resolveAttribute(16843829, typedValue2, true);
            color3 = typedValue2.data;
        }
        HashMap<String, Integer> hashMap = new HashMap<>();
        if (color2 != 0) {
            hashMap.put("monthBgColor", Integer.valueOf(color2));
        }
        if (color3 != 0) {
            hashMap.put("monthBgSelectedColor", Integer.valueOf(color3));
        }
        if (color4 != 0) {
            hashMap.put("monthFontColorNormal", Integer.valueOf(color4));
        }
        if (color5 != 0) {
            hashMap.put("monthFontColorSelected", Integer.valueOf(color5));
        }
        if (color6 != 0) {
            hashMap.put("monthFontColorDisabled", Integer.valueOf(color6));
        }
        obtainStyledAttributes.recycle();
        this.g = (ListView) findViewById(R.id.listview);
        this.f = (YearPickerView) findViewById(R.id.yearView);
        this.i = (TextView) findViewById(R.id.month);
        this.j = (TextView) findViewById(R.id.year);
        this.k = (TextView) findViewById(R.id.title);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.picker_view);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.header);
        RelativeLayout relativeLayout2 = (RelativeLayout) findViewById(R.id.action_btn_lay);
        TextView textView = (TextView) findViewById(R.id.ok_action);
        TextView textView2 = (TextView) findViewById(R.id.cancel_action);
        if (color8 != 0) {
            textView.setTextColor(color8);
            textView2.setTextColor(color8);
        } else {
            textView.setTextColor(color);
            textView2.setTextColor(color);
        }
        int i2 = this.l;
        if (i2 != 0) {
            this.i.setTextColor(i2);
        }
        int i3 = this.m;
        if (i3 != 0) {
            this.j.setTextColor(i3);
        }
        if (color7 != 0) {
            this.k.setTextColor(color7);
        }
        if (color != 0) {
            linearLayout.setBackgroundColor(color);
        }
        if (color2 != 0) {
            relativeLayout.setBackgroundColor(color2);
        }
        if (color2 != 0) {
            relativeLayout2.setBackgroundColor(color2);
        }
        textView.setOnClickListener(new e(this));
        textView2.setOnClickListener(new f(this));
        l lVar = new l(context);
        this.h = lVar;
        lVar.j = hashMap;
        lVar.k = new g(this);
        this.g.setAdapter((ListAdapter) lVar);
        YearPickerView yearPickerView = this.f;
        int i4 = w;
        int i5 = x;
        YearPickerView.b bVar = yearPickerView.f;
        int i6 = (i5 - i4) + 1;
        if (!(bVar.i == i4 && bVar.j == i5 && bVar.k == i6)) {
            bVar.i = i4;
            bVar.j = i5;
            bVar.k = i6;
            bVar.notifyDataSetInvalidated();
        }
        YearPickerView yearPickerView2 = this.f;
        yearPickerView2.j = hashMap;
        int i7 = Calendar.getInstance().get(1);
        YearPickerView.b bVar2 = yearPickerView2.f;
        if (bVar2.h != i7) {
            bVar2.h = i7;
            bVar2.notifyDataSetChanged();
        }
        yearPickerView2.post(new n(yearPickerView2, i7));
        this.f.i = new h(this);
        this.i.setOnClickListener(new i(this));
        this.j.setOnClickListener(new j(this));
    }

    public void onConfigurationChanged(Configuration configuration) {
        ((c) this.v).a.dismiss();
        super.onConfigurationChanged(configuration);
    }
}
