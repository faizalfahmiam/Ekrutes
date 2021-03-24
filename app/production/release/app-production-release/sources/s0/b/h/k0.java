package s0.b.h;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.lang.reflect.Method;
import s0.b.g.i.f;
import s0.b.g.i.g;
import s0.b.g.i.i;

public class k0 extends i0 implements j0 {
    public static Method J;
    public j0 I;

    public static class a extends d0 {
        public final int s;
        public final int t;
        public j0 u;
        public MenuItem v;

        public a(Context context, boolean z) {
            super(context, z);
            if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
                this.s = 21;
                this.t = 22;
                return;
            }
            this.s = 22;
            this.t = 21;
        }

        @Override // s0.b.h.d0
        public boolean onHoverEvent(MotionEvent motionEvent) {
            int i;
            int pointToPosition;
            int i2;
            if (this.u != null) {
                ListAdapter adapter = getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    i = headerViewListAdapter.getHeadersCount();
                    adapter = headerViewListAdapter.getWrappedAdapter();
                } else {
                    i = 0;
                }
                f fVar = (f) adapter;
                i iVar = null;
                if (motionEvent.getAction() != 10 && (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) != -1 && (i2 = pointToPosition - i) >= 0 && i2 < fVar.getCount()) {
                    iVar = fVar.getItem(i2);
                }
                MenuItem menuItem = this.v;
                if (menuItem != iVar) {
                    g gVar = fVar.f;
                    if (menuItem != null) {
                        this.u.e(gVar, menuItem);
                    }
                    this.v = iVar;
                    if (iVar != null) {
                        this.u.d(gVar, iVar);
                    }
                }
            }
            return super.onHoverEvent(motionEvent);
        }

        public boolean onKeyDown(int i, KeyEvent keyEvent) {
            ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
            if (listMenuItemView != null && i == this.s) {
                if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                    performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                }
                return true;
            } else if (listMenuItemView == null || i != this.t) {
                return super.onKeyDown(i, keyEvent);
            } else {
                setSelection(-1);
                ((f) getAdapter()).f.c(false);
                return true;
            }
        }

        public void setHoverListener(j0 j0Var) {
            this.u = j0Var;
        }

        @Override // s0.b.h.d0, android.widget.AbsListView
        public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
            super.setSelector(drawable);
        }
    }

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                J = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    public k0(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, null, i, i2);
    }

    @Override // s0.b.h.j0
    public void d(g gVar, MenuItem menuItem) {
        j0 j0Var = this.I;
        if (j0Var != null) {
            j0Var.d(gVar, menuItem);
        }
    }

    @Override // s0.b.h.j0
    public void e(g gVar, MenuItem menuItem) {
        j0 j0Var = this.I;
        if (j0Var != null) {
            j0Var.e(gVar, menuItem);
        }
    }

    @Override // s0.b.h.i0
    public d0 q(Context context, boolean z) {
        a aVar = new a(context, z);
        aVar.setHoverListener(this);
        return aVar;
    }
}
