package u0.b.g.i;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;
import u0.b.g.i.n;

public class f extends BaseAdapter {
    public g f;
    public int g = -1;
    public boolean h;
    public final boolean i;
    public final LayoutInflater j;
    public final int k;

    public f(g gVar, LayoutInflater layoutInflater, boolean z, int i2) {
        this.i = z;
        this.j = layoutInflater;
        this.f = gVar;
        this.k = i2;
        a();
    }

    public void a() {
        g gVar = this.f;
        i iVar = gVar.v;
        if (iVar != null) {
            gVar.i();
            ArrayList<i> arrayList = gVar.j;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (arrayList.get(i2) == iVar) {
                    this.g = i2;
                    return;
                }
            }
        }
        this.g = -1;
    }

    /* renamed from: b */
    public i getItem(int i2) {
        ArrayList<i> arrayList;
        if (this.i) {
            g gVar = this.f;
            gVar.i();
            arrayList = gVar.j;
        } else {
            arrayList = this.f.l();
        }
        int i3 = this.g;
        if (i3 >= 0 && i2 >= i3) {
            i2++;
        }
        return arrayList.get(i2);
    }

    public int getCount() {
        ArrayList<i> arrayList;
        if (this.i) {
            g gVar = this.f;
            gVar.i();
            arrayList = gVar.j;
        } else {
            arrayList = this.f.l();
        }
        int i2 = this.g;
        int size = arrayList.size();
        return i2 < 0 ? size : size - 1;
    }

    public long getItemId(int i2) {
        return (long) i2;
    }

    public View getView(int i2, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.j.inflate(this.k, viewGroup, false);
        }
        int i3 = getItem(i2).b;
        int i4 = i2 - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.f.m() && i3 != (i4 >= 0 ? getItem(i4).b : i3));
        n.a aVar = (n.a) view;
        if (this.h) {
            listMenuItemView.setForceShowIcon(true);
        }
        aVar.d(getItem(i2), 0);
        return view;
    }

    public void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
