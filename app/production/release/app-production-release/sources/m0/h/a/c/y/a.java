package m0.h.a.c.y;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import s0.e.h;

public class a extends s0.j.a.a {
    public static final Parcelable.Creator<a> CREATOR = new C0069a();
    public final h<String, Bundle> h;

    /* renamed from: m0.h.a.c.y.a$a  reason: collision with other inner class name */
    public static class C0069a implements Parcelable.ClassLoaderCreator<a> {
        @Override // android.os.Parcelable.Creator
        public Object createFromParcel(Parcel parcel) {
            return new a(parcel, null, null);
        }

        @Override // android.os.Parcelable.Creator
        public Object[] newArray(int i) {
            return new a[i];
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.ClassLoaderCreator
        public a createFromParcel(Parcel parcel, ClassLoader classLoader) {
            return new a(parcel, classLoader, null);
        }
    }

    public a(Parcel parcel, ClassLoader classLoader, C0069a aVar) {
        super(parcel, classLoader);
        int readInt = parcel.readInt();
        String[] strArr = new String[readInt];
        parcel.readStringArray(strArr);
        Bundle[] bundleArr = new Bundle[readInt];
        parcel.readTypedArray(bundleArr, Bundle.CREATOR);
        this.h = new h<>(readInt);
        for (int i = 0; i < readInt; i++) {
            this.h.put(strArr[i], bundleArr[i]);
        }
    }

    public String toString() {
        StringBuilder s = m0.b.a.a.a.s("ExtendableSavedState{");
        s.append(Integer.toHexString(System.identityHashCode(this)));
        s.append(" states=");
        s.append(this.h);
        s.append("}");
        return s.toString();
    }

    @Override // s0.j.a.a
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f, i);
        int i2 = this.h.h;
        parcel.writeInt(i2);
        String[] strArr = new String[i2];
        Bundle[] bundleArr = new Bundle[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            strArr[i3] = this.h.h(i3);
            bundleArr[i3] = this.h.m(i3);
        }
        parcel.writeStringArray(strArr);
        parcel.writeTypedArray(bundleArr, 0);
    }
}
