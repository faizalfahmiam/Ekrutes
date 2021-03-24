package s0.i.a;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

public abstract class c extends a {
    public int n;
    public int o;
    public LayoutInflater p;

    @Deprecated
    public c(Context context, int i, Cursor cursor, boolean z) {
        super(context, null, z);
        this.o = i;
        this.n = i;
        this.p = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // s0.i.a.a
    public View d(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.p.inflate(this.n, viewGroup, false);
    }
}
