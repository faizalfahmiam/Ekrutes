package o0.h.a.b.d;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

public final class b implements DynamiteModule.b {
    @Override // com.google.android.gms.dynamite.DynamiteModule.b
    public final DynamiteModule.b.C0018b a(Context context, String str, DynamiteModule.b.a aVar) {
        DynamiteModule.b.C0018b bVar = new DynamiteModule.b.C0018b();
        int a = aVar.a(context, str);
        bVar.a = a;
        if (a != 0) {
            bVar.c = -1;
        } else {
            int b = aVar.b(context, str, true);
            bVar.b = b;
            if (b != 0) {
                bVar.c = 1;
            }
        }
        return bVar;
    }
}
