package o0.h.a.c.m;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import o0.h.a.c.m.a;

public class e implements a.c {
    public static final Parcelable.Creator<e> CREATOR = new a();
    public final long f;

    public static class a implements Parcelable.Creator<e> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public e createFromParcel(Parcel parcel) {
            return new e(parcel.readLong(), null);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public e[] newArray(int i) {
            return new e[i];
        }
    }

    public e(long j) {
        this.f = j;
    }

    public e(long j, a aVar) {
        this.f = j;
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && this.f == ((e) obj).f;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f)});
    }

    @Override // o0.h.a.c.m.a.c
    public boolean m(long j) {
        return j >= this.f;
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f);
    }
}
