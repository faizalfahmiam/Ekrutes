package o0.g.b.a.d;

import android.os.Parcel;
import android.os.ParcelFormatException;
import android.os.Parcelable;

public class c extends a implements Parcelable {
    public static final Parcelable.Creator<c> CREATOR = new a();
    public float h = 0.0f;

    public static class a implements Parcelable.Creator<c> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public c createFromParcel(Parcel parcel) {
            return new c(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public c[] newArray(int i) {
            return new c[i];
        }
    }

    public c(Parcel parcel) {
        this.h = parcel.readFloat();
        this.f = parcel.readFloat();
        if (parcel.readInt() == 1) {
            this.g = parcel.readParcelable(Object.class.getClassLoader());
        }
    }

    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder s = o0.b.a.a.a.s("Entry, x: ");
        s.append(this.h);
        s.append(" y: ");
        s.append(this.f);
        return s.toString();
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.h);
        parcel.writeFloat(this.f);
        Object obj = this.g;
        if (obj == null) {
            parcel.writeInt(0);
        } else if (obj instanceof Parcelable) {
            parcel.writeInt(1);
            parcel.writeParcelable((Parcelable) this.g, i);
        } else {
            throw new ParcelFormatException("Cannot parcel an Entry with non-parcelable data");
        }
    }
}
