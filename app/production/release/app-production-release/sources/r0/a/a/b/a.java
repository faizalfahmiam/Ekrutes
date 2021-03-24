package r0.a.a.b;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.Objects;
import r0.a.a.b.b;

public interface a extends IInterface {

    /* renamed from: r0.a.a.b.a$a  reason: collision with other inner class name */
    public static abstract class AbstractBinderC0196a extends Binder implements a {
        public static final /* synthetic */ int a = 0;

        /* renamed from: r0.a.a.b.a$a$a  reason: collision with other inner class name */
        public static class C0197a implements a {
            public IBinder a;

            public C0197a(IBinder iBinder) {
                this.a = iBinder;
            }

            public IBinder asBinder() {
                return this.a;
            }
        }

        public AbstractBinderC0196a() {
            attachInterface(this, "android.support.v4.os.IResultReceiver");
        }

        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1) {
                parcel.enforceInterface("android.support.v4.os.IResultReceiver");
                int readInt = parcel.readInt();
                Bundle bundle = parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null;
                b.BinderC0198b bVar = (b.BinderC0198b) this;
                Objects.requireNonNull(b.this);
                b.this.a(readInt, bundle);
                return true;
            } else if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                parcel2.writeString("android.support.v4.os.IResultReceiver");
                return true;
            }
        }
    }
}
