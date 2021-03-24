package com.whiteelephant.monthpicker;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.karumi.dexter.R;
import java.util.HashMap;
import o0.j.a.m;

public class YearPickerView extends ListView {
    public final b f;
    public final int g;
    public final int h;
    public a i;
    public HashMap<String, Integer> j;

    public interface a {
    }

    public class b extends BaseAdapter {
        public final int f = R.layout.year_label_text_view;
        public final LayoutInflater g;
        public int h;
        public int i;
        public int j;
        public int k;

        public b(Context context) {
            this.g = LayoutInflater.from(context);
        }

        public boolean areAllItemsEnabled() {
            return true;
        }

        public int getCount() {
            return this.k;
        }

        public Object getItem(int i2) {
            return Integer.valueOf(this.i + i2);
        }

        public long getItemId(int i2) {
            return (long) (this.i + i2);
        }

        public int getItemViewType(int i2) {
            return 0;
        }

        public View getView(int i2, View view, ViewGroup viewGroup) {
            float f2;
            boolean z = true;
            boolean z2 = view == null;
            if (z2) {
                view = this.g.inflate(this.f, viewGroup, false);
            }
            TextView textView = (TextView) view;
            int i3 = this.i + i2;
            if (this.h != i3) {
                z = false;
            }
            if (z2 || textView.getTag() != null || textView.getTag().equals(Boolean.valueOf(z))) {
                HashMap<String, Integer> hashMap = YearPickerView.this.j;
                if (z) {
                    if (hashMap.containsKey("monthBgSelectedColor")) {
                        textView.setTextColor(YearPickerView.this.j.get("monthBgSelectedColor").intValue());
                    }
                    f2 = 25.0f;
                } else {
                    if (hashMap.containsKey("monthFontColorNormal")) {
                        textView.setTextColor(YearPickerView.this.j.get("monthFontColorNormal").intValue());
                    }
                    f2 = 20.0f;
                }
                textView.setTextSize(f2);
                textView.setTag(Boolean.valueOf(z));
            }
            textView.setText(Integer.toString(i3));
            return textView;
        }

        public int getViewTypeCount() {
            return 1;
        }

        public boolean hasStableIds() {
            return true;
        }

        public boolean isEmpty() {
            return false;
        }

        public boolean isEnabled(int i2) {
            return true;
        }
    }

    public YearPickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.style.AppTheme);
        setLayoutParams(new AbsListView.LayoutParams(-1, -2));
        Resources resources = context.getResources();
        this.g = resources.getDimensionPixelOffset(R.dimen.datepicker_view_animator_height);
        this.h = resources.getDimensionPixelOffset(R.dimen.datepicker_year_label_height);
        setOnItemClickListener(new m(this));
        b bVar = new b(getContext());
        this.f = bVar;
        setAdapter((ListAdapter) bVar);
        super.setSelector(17170445);
    }
}
