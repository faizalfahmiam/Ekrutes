package m0.h.a.b.d;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

public final class c implements DynamiteModule.b {
    @Override // com.google.android.gms.dynamite.DynamiteModule.b
    public final DynamiteModule.b.C0010b a(Context context, String str, DynamiteModule.b.a aVar) {
        DynamiteModule.b.C0010b bVar = new DynamiteModule.b.C0010b();
        int a = aVar.a(context, str);
        bVar.a = a;
        bVar.b = a != 0 ? aVar.b(context, str, false) : aVar.b(context, str, true);
        int i = bVar.a;
        if (i == 0 && bVar.b == 0) {
            bVar.c = 0;
        } else if (i >= bVar.b) {
            bVar.c = -1;
        } else {
            bVar.c = 1;
        }
        return bVar;
    }
}
