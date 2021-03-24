package s0.b.g.i;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import s0.b.c.g;
import s0.b.g.i.e;
import s0.b.g.i.m;

public class h implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, m.a {
    public g f;
    public g g;
    public e h;

    public h(g gVar) {
        this.f = gVar;
    }

    @Override // s0.b.g.i.m.a
    public void b(g gVar, boolean z) {
        g gVar2;
        if ((z || gVar == this.f) && (gVar2 = this.g) != null) {
            gVar2.dismiss();
        }
    }

    @Override // s0.b.g.i.m.a
    public boolean c(g gVar) {
        return false;
    }

    public void onClick(DialogInterface dialogInterface, int i) {
        this.f.r(((e.a) this.h.a()).getItem(i), 0);
    }

    public void onDismiss(DialogInterface dialogInterface) {
        e eVar = this.h;
        g gVar = this.f;
        m.a aVar = eVar.j;
        if (aVar != null) {
            aVar.b(gVar, true);
        }
    }

    public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.g.getWindow();
                if (!(window2 == null || (decorView2 = window2.getDecorView()) == null || (keyDispatcherState2 = decorView2.getKeyDispatcherState()) == null)) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.g.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.f.c(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.f.performShortcut(i, keyEvent, 0);
    }
}
