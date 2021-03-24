package m0.k.a.j;

import android.os.Parcel;
import android.os.Parcelable;

public class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new C0106a();
    public final String f;
    public final float g;
    public final float h;

    /* renamed from: m0.k.a.j.a$a  reason: collision with other inner class name */
    public static class C0106a implements Parcelable.Creator<a> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public a[] newArray(int i) {
            return new a[i];
        }
    }

    public a(Parcel parcel) {
        this.f = parcel.readString();
        this.g = parcel.readFloat();
        this.h = parcel.readFloat();
    }

    public a(String str, float f2, float f3) {
        this.f = str;
        this.g = f2;
        this.h = f3;
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f);
        parcel.writeFloat(this.g);
        parcel.writeFloat(this.h);
    }
}
