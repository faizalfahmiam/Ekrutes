package o0.i.a;

import a1.a0;
import a1.d;
import a1.f;
import android.content.Context;
import android.os.StatFs;
import java.io.File;

public final class s implements j {
    public final f.a a;

    public s(Context context) {
        long j;
        StringBuilder sb = e0.a;
        File file = new File(context.getApplicationContext().getCacheDir(), "picasso-cache");
        if (!file.exists()) {
            file.mkdirs();
        }
        try {
            StatFs statFs = new StatFs(file.getAbsolutePath());
            j = (statFs.getBlockCountLong() * statFs.getBlockSizeLong()) / 50;
        } catch (IllegalArgumentException unused) {
            j = 5242880;
        }
        long max = Math.max(Math.min(j, 52428800L), 5242880L);
        a0.a aVar = new a0.a();
        aVar.k = new d(file, max);
        this.a = new a0(aVar);
    }
}
