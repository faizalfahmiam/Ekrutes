package u0.b.c;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController;
import androidx.core.widget.NestedScrollView;
import com.karumi.dexter.R;
import java.util.Objects;

public class g extends p implements DialogInterface {
    public final AlertController h = new AlertController(getContext(), this, getWindow());

    public static class a {
        public final AlertController.b a;
        public final int b;

        public a(Context context) {
            int c = g.c(context, 0);
            this.a = new AlertController.b(new ContextThemeWrapper(context, g.c(context, c)));
            this.b = c;
        }

        public g a() {
            g gVar = new g(this.a.a, this.b);
            AlertController.b bVar = this.a;
            AlertController alertController = gVar.h;
            View view = bVar.e;
            if (view != null) {
                alertController.G = view;
            } else {
                CharSequence charSequence = bVar.d;
                if (charSequence != null) {
                    alertController.e = charSequence;
                    TextView textView = alertController.E;
                    if (textView != null) {
                        textView.setText(charSequence);
                    }
                }
                Drawable drawable = bVar.c;
                if (drawable != null) {
                    alertController.C = drawable;
                    alertController.B = 0;
                    ImageView imageView = alertController.D;
                    if (imageView != null) {
                        imageView.setVisibility(0);
                        alertController.D.setImageDrawable(drawable);
                    }
                }
            }
            CharSequence charSequence2 = bVar.f;
            if (charSequence2 != null) {
                alertController.e(-2, charSequence2, bVar.g, null, null);
            }
            if (bVar.j != null) {
                AlertController.RecycleListView recycleListView = (AlertController.RecycleListView) bVar.b.inflate(alertController.L, (ViewGroup) null);
                int i = bVar.m ? alertController.N : alertController.O;
                ListAdapter listAdapter = bVar.j;
                if (listAdapter == null) {
                    listAdapter = new AlertController.d(bVar.a, i, 16908308, null);
                }
                alertController.H = listAdapter;
                alertController.I = bVar.n;
                if (bVar.k != null) {
                    recycleListView.setOnItemClickListener(new f(bVar, alertController));
                }
                if (bVar.m) {
                    recycleListView.setChoiceMode(1);
                }
                alertController.g = recycleListView;
            }
            View view2 = bVar.l;
            if (view2 != null) {
                alertController.h = view2;
                alertController.i = 0;
                alertController.n = false;
            }
            Objects.requireNonNull(this.a);
            gVar.setCancelable(true);
            Objects.requireNonNull(this.a);
            gVar.setCanceledOnTouchOutside(true);
            gVar.setOnCancelListener(this.a.h);
            Objects.requireNonNull(this.a);
            gVar.setOnDismissListener(null);
            DialogInterface.OnKeyListener onKeyListener = this.a.i;
            if (onKeyListener != null) {
                gVar.setOnKeyListener(onKeyListener);
            }
            return gVar;
        }
    }

    public g(Context context, int i) {
        super(context, c(context, i));
    }

    public static int c(Context context, int i) {
        if (((i >>> 24) & 255) >= 1) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:120:0x02e4, code lost:
        if (r3 != null) goto L_0x02f0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:122:0x02ee, code lost:
        if (r3 != null) goto L_0x02f0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:152:0x0353, code lost:
        if (r7 != null) goto L_0x03a7;
     */
    @Override // u0.b.c.p
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onCreate(android.os.Bundle r17) {
        /*
        // Method dump skipped, instructions count: 962
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.b.c.g.onCreate(android.os.Bundle):void");
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.h.A;
        if (nestedScrollView != null && nestedScrollView.l(keyEvent)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.h.A;
        if (nestedScrollView != null && nestedScrollView.l(keyEvent)) {
            return true;
        }
        return super.onKeyUp(i, keyEvent);
    }

    @Override // u0.b.c.p, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        AlertController alertController = this.h;
        alertController.e = charSequence;
        TextView textView = alertController.E;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
