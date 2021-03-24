package u0.b.g.i;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.view.menu.ExpandedMenuView;
import com.karumi.dexter.R;
import java.util.ArrayList;
import java.util.Objects;
import u0.b.c.g;
import u0.b.g.i.m;
import u0.b.g.i.n;

public class e implements m, AdapterView.OnItemClickListener {
    public Context f;
    public LayoutInflater g;
    public g h;
    public ExpandedMenuView i;
    public m.a j;
    public a k;

    public class a extends BaseAdapter {
        public int f = -1;

        public a() {
            a();
        }

        public void a() {
            g gVar = e.this.h;
            i iVar = gVar.v;
            if (iVar != null) {
                gVar.i();
                ArrayList<i> arrayList = gVar.j;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    if (arrayList.get(i) == iVar) {
                        this.f = i;
                        return;
                    }
                }
            }
            this.f = -1;
        }

        /* renamed from: b */
        public i getItem(int i) {
            g gVar = e.this.h;
            gVar.i();
            ArrayList<i> arrayList = gVar.j;
            Objects.requireNonNull(e.this);
            int i2 = i + 0;
            int i3 = this.f;
            if (i3 >= 0 && i2 >= i3) {
                i2++;
            }
            return arrayList.get(i2);
        }

        public int getCount() {
            g gVar = e.this.h;
            gVar.i();
            int size = gVar.j.size();
            Objects.requireNonNull(e.this);
            int i = size + 0;
            return this.f < 0 ? i : i - 1;
        }

        public long getItemId(int i) {
            return (long) i;
        }

        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = e.this.g.inflate(R.layout.abc_list_menu_item_layout, viewGroup, false);
            }
            ((n.a) view).d(getItem(i), 0);
            return view;
        }

        public void notifyDataSetChanged() {
            a();
            super.notifyDataSetChanged();
        }
    }

    public e(Context context, int i2) {
        this.f = context;
        this.g = LayoutInflater.from(context);
    }

    public ListAdapter a() {
        if (this.k == null) {
            this.k = new a();
        }
        return this.k;
    }

    @Override // u0.b.g.i.m
    public void b(g gVar, boolean z) {
        m.a aVar = this.j;
        if (aVar != null) {
            aVar.b(gVar, z);
        }
    }

    @Override // u0.b.g.i.m
    public void d(Context context, g gVar) {
        if (this.f != null) {
            this.f = context;
            if (this.g == null) {
                this.g = LayoutInflater.from(context);
            }
        }
        this.h = gVar;
        a aVar = this.k;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // u0.b.g.i.m
    public boolean e(r rVar) {
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        h hVar = new h(rVar);
        g.a aVar = new g.a(rVar.a);
        e eVar = new e(aVar.a.a, R.layout.abc_list_menu_item_layout);
        hVar.h = eVar;
        eVar.j = hVar;
        g gVar = hVar.f;
        gVar.b(eVar, gVar.a);
        ListAdapter a2 = hVar.h.a();
        AlertController.b bVar = aVar.a;
        bVar.j = a2;
        bVar.k = hVar;
        View view = rVar.o;
        if (view != null) {
            bVar.e = view;
        } else {
            bVar.c = rVar.n;
            bVar.d = rVar.m;
        }
        bVar.i = hVar;
        g a3 = aVar.a();
        hVar.g = a3;
        a3.setOnDismissListener(hVar);
        WindowManager.LayoutParams attributes = hVar.g.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        hVar.g.show();
        m.a aVar2 = this.j;
        if (aVar2 == null) {
            return true;
        }
        aVar2.c(rVar);
        return true;
    }

    @Override // u0.b.g.i.m
    public void f(boolean z) {
        a aVar = this.k;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // u0.b.g.i.m
    public boolean h() {
        return false;
    }

    @Override // u0.b.g.i.m
    public boolean i(g gVar, i iVar) {
        return false;
    }

    @Override // u0.b.g.i.m
    public boolean j(g gVar, i iVar) {
        return false;
    }

    @Override // u0.b.g.i.m
    public void k(m.a aVar) {
        this.j = aVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        this.h.s(this.k.getItem(i2), this, 0);
    }
}
