package s0.b.g.i;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import s0.e.h;
import s0.h.e.a.b;

public abstract class c {
    public final Context a;
    public h<b, MenuItem> b;
    public h<s0.h.e.a.c, SubMenu> c;

    public c(Context context) {
        this.a = context;
    }

    public final MenuItem c(MenuItem menuItem) {
        if (!(menuItem instanceof b)) {
            return menuItem;
        }
        b bVar = (b) menuItem;
        if (this.b == null) {
            this.b = new h<>();
        }
        MenuItem orDefault = this.b.getOrDefault(menuItem, null);
        if (orDefault != null) {
            return orDefault;
        }
        j jVar = new j(this.a, bVar);
        this.b.put(bVar, jVar);
        return jVar;
    }

    public final SubMenu d(SubMenu subMenu) {
        if (!(subMenu instanceof s0.h.e.a.c)) {
            return subMenu;
        }
        s0.h.e.a.c cVar = (s0.h.e.a.c) subMenu;
        if (this.c == null) {
            this.c = new h<>();
        }
        SubMenu subMenu2 = this.c.get(cVar);
        if (subMenu2 != null) {
            return subMenu2;
        }
        s sVar = new s(this.a, cVar);
        this.c.put(cVar, sVar);
        return sVar;
    }
}
