package u0.b.h;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import com.karumi.dexter.R;
import u0.b.h.l0;

public final class j {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    public static j c;
    public l0 a;

    public class a implements l0.e {
        public final int[] a = {R.drawable.abc_textfield_search_default_mtrl_alpha, R.drawable.abc_textfield_default_mtrl_alpha, R.drawable.abc_ab_share_pack_mtrl_alpha};
        public final int[] b = {R.drawable.abc_ic_commit_search_api_mtrl_alpha, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};
        public final int[] c = {R.drawable.abc_textfield_activated_mtrl_alpha, R.drawable.abc_textfield_search_activated_mtrl_alpha, R.drawable.abc_cab_background_top_mtrl_alpha, R.drawable.abc_text_cursor_material, R.drawable.abc_text_select_handle_left_mtrl_dark, R.drawable.abc_text_select_handle_middle_mtrl_dark, R.drawable.abc_text_select_handle_right_mtrl_dark, R.drawable.abc_text_select_handle_left_mtrl_light, R.drawable.abc_text_select_handle_middle_mtrl_light, R.drawable.abc_text_select_handle_right_mtrl_light};
        public final int[] d = {R.drawable.abc_popup_background_mtrl_mult, R.drawable.abc_cab_background_internal_bg, R.drawable.abc_menu_hardkey_panel_mtrl_mult};
        public final int[] e = {R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};
        public final int[] f = {R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};

        public final boolean a(int[] iArr, int i) {
            for (int i2 : iArr) {
                if (i2 == i) {
                    return true;
                }
            }
            return false;
        }

        public final ColorStateList b(Context context, int i) {
            int c2 = q0.c(context, R.attr.colorControlHighlight);
            int b2 = q0.b(context, R.attr.colorButtonNormal);
            return new ColorStateList(new int[][]{q0.b, q0.d, q0.c, q0.f}, new int[]{b2, u0.h.d.a.a(c2, i), u0.h.d.a.a(c2, i), i});
        }

        public ColorStateList c(Context context, int i) {
            if (i == R.drawable.abc_edit_text_material) {
                return u0.b.d.a.a.a(context, R.color.abc_tint_edittext);
            }
            if (i == R.drawable.abc_switch_track_mtrl_alpha) {
                return u0.b.d.a.a.a(context, R.color.abc_tint_switch_track);
            }
            if (i == R.drawable.abc_switch_thumb_material) {
                int[][] iArr = new int[3][];
                int[] iArr2 = new int[3];
                ColorStateList d2 = q0.d(context, R.attr.colorSwitchThumbNormal);
                if (d2 == null || !d2.isStateful()) {
                    iArr[0] = q0.b;
                    iArr2[0] = q0.b(context, R.attr.colorSwitchThumbNormal);
                    iArr[1] = q0.e;
                    iArr2[1] = q0.c(context, R.attr.colorControlActivated);
                    iArr[2] = q0.f;
                    iArr2[2] = q0.c(context, R.attr.colorSwitchThumbNormal);
                } else {
                    iArr[0] = q0.b;
                    iArr2[0] = d2.getColorForState(iArr[0], 0);
                    iArr[1] = q0.e;
                    iArr2[1] = q0.c(context, R.attr.colorControlActivated);
                    iArr[2] = q0.f;
                    iArr2[2] = d2.getDefaultColor();
                }
                return new ColorStateList(iArr, iArr2);
            } else if (i == R.drawable.abc_btn_default_mtrl_shape) {
                return b(context, q0.c(context, R.attr.colorButtonNormal));
            } else {
                if (i == R.drawable.abc_btn_borderless_material) {
                    return b(context, 0);
                }
                if (i == R.drawable.abc_btn_colored_material) {
                    return b(context, q0.c(context, R.attr.colorAccent));
                }
                if (i == R.drawable.abc_spinner_mtrl_am_alpha || i == R.drawable.abc_spinner_textfield_background_material) {
                    return u0.b.d.a.a.a(context, R.color.abc_tint_spinner);
                }
                if (a(this.b, i)) {
                    return q0.d(context, R.attr.colorControlNormal);
                }
                if (a(this.e, i)) {
                    return u0.b.d.a.a.a(context, R.color.abc_tint_default);
                }
                if (a(this.f, i)) {
                    return u0.b.d.a.a.a(context, R.color.abc_tint_btn_checkable);
                }
                if (i == R.drawable.abc_seekbar_thumb_material) {
                    return u0.b.d.a.a.a(context, R.color.abc_tint_seek_thumb);
                }
                return null;
            }
        }

        public final void d(Drawable drawable, int i, PorterDuff.Mode mode) {
            if (c0.a(drawable)) {
                drawable = drawable.mutate();
            }
            if (mode == null) {
                mode = j.b;
            }
            drawable.setColorFilter(j.c(i, mode));
        }
    }

    public static synchronized j a() {
        j jVar;
        synchronized (j.class) {
            if (c == null) {
                e();
            }
            jVar = c;
        }
        return jVar;
    }

    public static synchronized PorterDuffColorFilter c(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter h;
        synchronized (j.class) {
            h = l0.h(i, mode);
        }
        return h;
    }

    public static synchronized void e() {
        synchronized (j.class) {
            if (c == null) {
                j jVar = new j();
                c = jVar;
                jVar.a = l0.d();
                l0 l0Var = c.a;
                a aVar = new a();
                synchronized (l0Var) {
                    l0Var.g = aVar;
                }
            }
        }
    }

    public static void f(Drawable drawable, t0 t0Var, int[] iArr) {
        PorterDuff.Mode mode = l0.h;
        if (!c0.a(drawable) || drawable.mutate() == drawable) {
            boolean z = t0Var.d;
            if (z || t0Var.c) {
                PorterDuffColorFilter porterDuffColorFilter = null;
                ColorStateList colorStateList = z ? t0Var.a : null;
                PorterDuff.Mode mode2 = t0Var.c ? t0Var.b : l0.h;
                if (!(colorStateList == null || mode2 == null)) {
                    porterDuffColorFilter = l0.h(colorStateList.getColorForState(iArr, 0), mode2);
                }
                drawable.setColorFilter(porterDuffColorFilter);
            } else {
                drawable.clearColorFilter();
            }
            if (Build.VERSION.SDK_INT <= 23) {
                drawable.invalidateSelf();
                return;
            }
            return;
        }
        Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
    }

    public synchronized Drawable b(Context context, int i) {
        return this.a.f(context, i);
    }

    public synchronized ColorStateList d(Context context, int i) {
        return this.a.i(context, i);
    }
}
