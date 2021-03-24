package u0.h.b;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import u0.h.c.a;

public final class p implements Iterable<Intent> {
    public final ArrayList<Intent> f = new ArrayList<>();
    public final Context g;

    public p(Context context) {
        this.g = context;
    }

    public p f(Intent intent) {
        ComponentName component = intent.getComponent();
        if (component == null) {
            component = intent.resolveActivity(this.g.getPackageManager());
        }
        if (component != null) {
            g(component);
        }
        this.f.add(intent);
        return this;
    }

    public p g(ComponentName componentName) {
        int size = this.f.size();
        try {
            Context context = this.g;
            while (true) {
                Intent B = c.B(context, componentName);
                if (B == null) {
                    return this;
                }
                this.f.add(size, B);
                context = this.g;
                componentName = B.getComponent();
            }
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
            throw new IllegalArgumentException(e);
        }
    }

    public void h() {
        if (!this.f.isEmpty()) {
            ArrayList<Intent> arrayList = this.f;
            Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[arrayList.size()]);
            intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
            Context context = this.g;
            Object obj = a.a;
            context.startActivities(intentArr, null);
            return;
        }
        throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
    }

    @Override // java.lang.Iterable
    @Deprecated
    public Iterator<Intent> iterator() {
        return this.f.iterator();
    }
}
