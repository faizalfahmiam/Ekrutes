package o0.h.a.b.c;

import android.os.IBinder;
import android.os.IInterface;
import o0.h.a.b.e.c.b;

public interface a extends IInterface {

    /* renamed from: o0.h.a.b.c.a$a  reason: collision with other inner class name */
    public static abstract class AbstractBinderC0077a extends b implements a {

        /* renamed from: o0.h.a.b.c.a$a$a  reason: collision with other inner class name */
        public static class C0078a extends o0.h.a.b.e.c.a implements a {
            public C0078a(IBinder iBinder) {
                super(iBinder, "com.google.android.gms.dynamic.IObjectWrapper");
            }
        }

        public AbstractBinderC0077a() {
            super("com.google.android.gms.dynamic.IObjectWrapper");
        }

        public static a G(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
            return queryLocalInterface instanceof a ? (a) queryLocalInterface : new C0078a(iBinder);
        }
    }
}
