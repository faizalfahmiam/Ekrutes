package u0.i.a;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import u0.i.a.b;

public abstract class a extends BaseAdapter implements Filterable, b.a {
    public boolean f;
    public boolean g;
    public Cursor h;
    public Context i;
    public int j;
    public C0234a k;
    public DataSetObserver l;
    public b m;

    /* renamed from: u0.i.a.a$a  reason: collision with other inner class name */
    public class C0234a extends ContentObserver {
        public C0234a() {
            super(new Handler());
        }

        public boolean deliverSelfNotifications() {
            return true;
        }

        public void onChange(boolean z) {
            Cursor cursor;
            a aVar = a.this;
            if (aVar.g && (cursor = aVar.h) != null && !cursor.isClosed()) {
                aVar.f = aVar.h.requery();
            }
        }
    }

    public class b extends DataSetObserver {
        public b() {
        }

        public void onChanged() {
            a aVar = a.this;
            aVar.f = true;
            aVar.notifyDataSetChanged();
        }

        public void onInvalidated() {
            a aVar = a.this;
            aVar.f = false;
            aVar.notifyDataSetInvalidated();
        }
    }

    public a(Context context, Cursor cursor, boolean z) {
        b bVar;
        boolean z2 = true;
        int i2 = z ? 1 : 2;
        if ((i2 & 1) == 1) {
            i2 |= 2;
            this.g = true;
        } else {
            this.g = false;
        }
        z2 = cursor == null ? false : z2;
        this.h = cursor;
        this.f = z2;
        this.i = context;
        this.j = z2 ? cursor.getColumnIndexOrThrow("_id") : -1;
        if ((i2 & 2) == 2) {
            this.k = new C0234a();
            bVar = new b();
        } else {
            bVar = null;
            this.k = null;
        }
        this.l = bVar;
        if (z2) {
            C0234a aVar = this.k;
            if (aVar != null) {
                cursor.registerContentObserver(aVar);
            }
            DataSetObserver dataSetObserver = this.l;
            if (dataSetObserver != null) {
                cursor.registerDataSetObserver(dataSetObserver);
            }
        }
    }

    public abstract void a(View view, Context context, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.h;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                C0234a aVar = this.k;
                if (aVar != null) {
                    cursor2.unregisterContentObserver(aVar);
                }
                DataSetObserver dataSetObserver = this.l;
                if (dataSetObserver != null) {
                    cursor2.unregisterDataSetObserver(dataSetObserver);
                }
            }
            this.h = cursor;
            if (cursor != null) {
                C0234a aVar2 = this.k;
                if (aVar2 != null) {
                    cursor.registerContentObserver(aVar2);
                }
                DataSetObserver dataSetObserver2 = this.l;
                if (dataSetObserver2 != null) {
                    cursor.registerDataSetObserver(dataSetObserver2);
                }
                this.j = cursor.getColumnIndexOrThrow("_id");
                this.f = true;
                notifyDataSetChanged();
            } else {
                this.j = -1;
                this.f = false;
                notifyDataSetInvalidated();
            }
        }
        if (cursor2 != null) {
            cursor2.close();
        }
    }

    public abstract CharSequence c(Cursor cursor);

    public abstract View d(Context context, Cursor cursor, ViewGroup viewGroup);

    public int getCount() {
        Cursor cursor;
        if (!this.f || (cursor = this.h) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    public View getDropDownView(int i2, View view, ViewGroup viewGroup) {
        if (!this.f) {
            return null;
        }
        this.h.moveToPosition(i2);
        if (view == null) {
            c cVar = (c) this;
            view = cVar.p.inflate(cVar.o, viewGroup, false);
        }
        a(view, this.i, this.h);
        return view;
    }

    public Filter getFilter() {
        if (this.m == null) {
            this.m = new b(this);
        }
        return this.m;
    }

    public Object getItem(int i2) {
        Cursor cursor;
        if (!this.f || (cursor = this.h) == null) {
            return null;
        }
        cursor.moveToPosition(i2);
        return this.h;
    }

    public long getItemId(int i2) {
        Cursor cursor;
        if (!this.f || (cursor = this.h) == null || !cursor.moveToPosition(i2)) {
            return 0;
        }
        return this.h.getLong(this.j);
    }

    public View getView(int i2, View view, ViewGroup viewGroup) {
        if (!this.f) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        } else if (this.h.moveToPosition(i2)) {
            if (view == null) {
                view = d(this.i, this.h, viewGroup);
            }
            a(view, this.i, this.h);
            return view;
        } else {
            throw new IllegalStateException(o0.b.a.a.a.c("couldn't move cursor to position ", i2));
        }
    }
}
