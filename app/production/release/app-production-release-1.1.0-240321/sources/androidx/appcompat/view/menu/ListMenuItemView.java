package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import com.karumi.dexter.BuildConfig;
import com.karumi.dexter.R;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import u0.b.b;
import u0.b.g.i.i;
import u0.b.g.i.n;
import u0.b.h.v0;
import u0.h.j.l;

public class ListMenuItemView extends LinearLayout implements n.a, AbsListView.SelectionBoundsAdjuster {
    public i f;
    public ImageView g;
    public RadioButton h;
    public TextView i;
    public CheckBox j;
    public TextView k;
    public ImageView l;
    public ImageView m;
    public LinearLayout n;
    public Drawable o;
    public int p;
    public Context q;
    public boolean r;
    public Drawable s;
    public boolean t;
    public LayoutInflater u;
    public boolean v;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        v0 q2 = v0.q(getContext(), attributeSet, b.r, R.attr.listMenuViewStyle, 0);
        this.o = q2.g(5);
        this.p = q2.l(1, -1);
        this.r = q2.a(7, false);
        this.q = context;
        this.s = q2.g(8);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{16843049}, R.attr.dropDownListViewStyle, 0);
        this.t = obtainStyledAttributes.hasValue(0);
        q2.b.recycle();
        obtainStyledAttributes.recycle();
    }

    private LayoutInflater getInflater() {
        if (this.u == null) {
            this.u = LayoutInflater.from(getContext());
        }
        return this.u;
    }

    private void setSubMenuArrowVisible(boolean z) {
        ImageView imageView = this.l;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    public final void a() {
        CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
        this.j = checkBox;
        LinearLayout linearLayout = this.n;
        if (linearLayout != null) {
            linearLayout.addView(checkBox, -1);
        } else {
            addView(checkBox, -1);
        }
    }

    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.m;
        if (imageView != null && imageView.getVisibility() == 0) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.m.getLayoutParams();
            rect.top = this.m.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
        }
    }

    public final void b() {
        RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
        this.h = radioButton;
        LinearLayout linearLayout = this.n;
        if (linearLayout != null) {
            linearLayout.addView(radioButton, -1);
        } else {
            addView(radioButton, -1);
        }
    }

    public void c(boolean z) {
        String str;
        int i2;
        int i3 = (!z || !this.f.m()) ? 8 : 0;
        if (i3 == 0) {
            TextView textView = this.k;
            i iVar = this.f;
            char e = iVar.e();
            if (e == 0) {
                str = BuildConfig.FLAVOR;
            } else {
                Resources resources = iVar.n.a.getResources();
                StringBuilder sb = new StringBuilder();
                if (ViewConfiguration.get(iVar.n.a).hasPermanentMenuKey()) {
                    sb.append(resources.getString(R.string.abc_prepend_shortcut_label));
                }
                int i4 = iVar.n.n() ? iVar.k : iVar.i;
                i.c(sb, i4, 65536, resources.getString(R.string.abc_menu_meta_shortcut_label));
                i.c(sb, i4, 4096, resources.getString(R.string.abc_menu_ctrl_shortcut_label));
                i.c(sb, i4, 2, resources.getString(R.string.abc_menu_alt_shortcut_label));
                i.c(sb, i4, 1, resources.getString(R.string.abc_menu_shift_shortcut_label));
                i.c(sb, i4, 4, resources.getString(R.string.abc_menu_sym_shortcut_label));
                i.c(sb, i4, 8, resources.getString(R.string.abc_menu_function_shortcut_label));
                if (e == '\b') {
                    i2 = R.string.abc_menu_delete_shortcut_label;
                } else if (e == '\n') {
                    i2 = R.string.abc_menu_enter_shortcut_label;
                } else if (e != ' ') {
                    sb.append(e);
                    str = sb.toString();
                } else {
                    i2 = R.string.abc_menu_space_shortcut_label;
                }
                sb.append(resources.getString(i2));
                str = sb.toString();
            }
            textView.setText(str);
        }
        if (this.k.getVisibility() != i3) {
            this.k.setVisibility(i3);
        }
    }

    @Override // u0.b.g.i.n.a
    public void d(i iVar, int i2) {
        this.f = iVar;
        setVisibility(iVar.isVisible() ? 0 : 8);
        setTitle(iVar.e);
        setCheckable(iVar.isCheckable());
        boolean m2 = iVar.m();
        iVar.e();
        c(m2);
        setIcon(iVar.getIcon());
        setEnabled(iVar.isEnabled());
        setSubMenuArrowVisible(iVar.hasSubMenu());
        setContentDescription(iVar.q);
    }

    @Override // u0.b.g.i.n.a
    public i getItemData() {
        return this.f;
    }

    public void onFinishInflate() {
        super.onFinishInflate();
        Drawable drawable = this.o;
        AtomicInteger atomicInteger = l.a;
        setBackground(drawable);
        TextView textView = (TextView) findViewById(R.id.title);
        this.i = textView;
        int i2 = this.p;
        if (i2 != -1) {
            textView.setTextAppearance(this.q, i2);
        }
        this.k = (TextView) findViewById(R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(R.id.submenuarrow);
        this.l = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.s);
        }
        this.m = (ImageView) findViewById(R.id.group_divider);
        this.n = (LinearLayout) findViewById(R.id.content);
    }

    public void onMeasure(int i2, int i3) {
        if (this.g != null && this.r) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.g.getLayoutParams();
            int i4 = layoutParams.height;
            if (i4 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i4;
            }
        }
        super.onMeasure(i2, i3);
    }

    public void setCheckable(boolean z) {
        CompoundButton compoundButton;
        CompoundButton compoundButton2;
        if (z || this.h != null || this.j != null) {
            if (this.f.h()) {
                if (this.h == null) {
                    b();
                }
                compoundButton2 = this.h;
                compoundButton = this.j;
            } else {
                if (this.j == null) {
                    a();
                }
                compoundButton2 = this.j;
                compoundButton = this.h;
            }
            if (z) {
                compoundButton2.setChecked(this.f.isChecked());
                if (compoundButton2.getVisibility() != 0) {
                    compoundButton2.setVisibility(0);
                }
                if (compoundButton != null && compoundButton.getVisibility() != 8) {
                    compoundButton.setVisibility(8);
                    return;
                }
                return;
            }
            CheckBox checkBox = this.j;
            if (checkBox != null) {
                checkBox.setVisibility(8);
            }
            RadioButton radioButton = this.h;
            if (radioButton != null) {
                radioButton.setVisibility(8);
            }
        }
    }

    public void setChecked(boolean z) {
        CompoundButton compoundButton;
        if (this.f.h()) {
            if (this.h == null) {
                b();
            }
            compoundButton = this.h;
        } else {
            if (this.j == null) {
                a();
            }
            compoundButton = this.j;
        }
        compoundButton.setChecked(z);
    }

    public void setForceShowIcon(boolean z) {
        this.v = z;
        this.r = z;
    }

    public void setGroupDividerEnabled(boolean z) {
        ImageView imageView = this.m;
        if (imageView != null) {
            imageView.setVisibility((this.t || !z) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        Objects.requireNonNull(this.f.n);
        boolean z = this.v;
        if (z || this.r) {
            ImageView imageView = this.g;
            if (imageView != null || drawable != null || this.r) {
                if (imageView == null) {
                    ImageView imageView2 = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
                    this.g = imageView2;
                    LinearLayout linearLayout = this.n;
                    if (linearLayout != null) {
                        linearLayout.addView(imageView2, 0);
                    } else {
                        addView(imageView2, 0);
                    }
                }
                if (drawable != null || this.r) {
                    ImageView imageView3 = this.g;
                    if (!z) {
                        drawable = null;
                    }
                    imageView3.setImageDrawable(drawable);
                    if (this.g.getVisibility() != 0) {
                        this.g.setVisibility(0);
                        return;
                    }
                    return;
                }
                this.g.setVisibility(8);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        TextView textView;
        int i2;
        if (charSequence != null) {
            this.i.setText(charSequence);
            if (this.i.getVisibility() != 0) {
                textView = this.i;
                i2 = 0;
            } else {
                return;
            }
        } else {
            i2 = 8;
            if (this.i.getVisibility() != 8) {
                textView = this.i;
            } else {
                return;
            }
        }
        textView.setVisibility(i2);
    }
}
