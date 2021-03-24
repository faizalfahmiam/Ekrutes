package o0.h.a.b.d;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

public final class d implements DynamiteModule.b {
    @Override // com.google.android.gms.dynamite.DynamiteModule.b
    public final DynamiteModule.b.C0018b a(Context context, String str, DynamiteModule.b.a aVar) {
        int i;
        DynamiteModule.b.C0018b bVar = new DynamiteModule.b.C0018b();
        bVar.a = aVar.a(context, str);
        int b = aVar.b(context, str, true);
        bVar.b = b;
        int i2 = bVar.a;
        if (i2 == 0 && b == 0) {
            i = 0;
        } else if (b >= i2) {
            bVar.c = 1;
            return bVar;
        } else {
            i = -1;
        }
        bVar.c = i;
        return bVar;
    }
}
