package u0.l.b;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import androidx.fragment.app.Fragment;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import u0.h.b.c;

public abstract class n<E> extends k {
    public final Activity f;
    public final Context g;
    public final Handler h;
    public final q i = new s();

    public n(e eVar) {
        Handler handler = new Handler();
        this.f = eVar;
        c.f(eVar, "context == null");
        this.g = eVar;
        c.f(handler, "handler == null");
        this.h = handler;
    }

    public abstract void f(Fragment fragment);

    public abstract void g(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    public abstract E h();

    public abstract LayoutInflater j();

    public abstract boolean k(Fragment fragment);

    public abstract void l(Fragment fragment, @SuppressLint({"UnknownNullness"}) Intent intent, int i2, Bundle bundle);

    public abstract void m();
}
