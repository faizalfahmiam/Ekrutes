package o0.h.a.a.j.s.i;

import android.database.Cursor;
import android.util.Base64;
import java.util.ArrayList;
import o0.h.a.a.b;
import o0.h.a.a.j.b;
import o0.h.a.a.j.i;
import o0.h.a.a.j.s.i.t;
import o0.h.a.a.j.v.a;

public final /* synthetic */ class p implements t.b {
    public static final p a = new p();

    @Override // o0.h.a.a.j.s.i.t.b
    public Object a(Object obj) {
        byte[] bArr;
        Cursor cursor = (Cursor) obj;
        b bVar = t.j;
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            i.a a2 = i.a();
            a2.b(cursor.getString(1));
            a2.c(a.b(cursor.getInt(2)));
            String string = cursor.getString(3);
            if (string == null) {
                bArr = null;
            } else {
                bArr = Base64.decode(string, 0);
            }
            b.C0068b bVar2 = (b.C0068b) a2;
            bVar2.b = bArr;
            arrayList.add(bVar2.a());
        }
        return arrayList;
    }
}
