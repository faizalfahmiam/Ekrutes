package m0.h.a.b.b.m;

import android.accounts.Account;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import m0.h.a.b.e.c.b;
import m0.h.a.b.e.c.c;

public interface h extends IInterface {

    public static abstract class a extends b implements h {

        /* renamed from: m0.h.a.b.b.m.h$a$a  reason: collision with other inner class name */
        public static class C0062a extends m0.h.a.b.e.c.a implements h {
            public C0062a(IBinder iBinder) {
                super(iBinder, "com.google.android.gms.common.internal.IAccountAccessor");
            }

            @Override // m0.h.a.b.b.m.h
            public final Account j() {
                Parcel G = G(2, F());
                Account account = (Account) c.a(G, Account.CREATOR);
                G.recycle();
                return account;
            }
        }

        public static h G(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            return queryLocalInterface instanceof h ? (h) queryLocalInterface : new C0062a(iBinder);
        }
    }

    Account j();
}
