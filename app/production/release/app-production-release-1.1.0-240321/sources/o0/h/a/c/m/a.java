package o0.h.a.c.m;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new C0081a();
    public final s f;
    public final s g;
    public final s h;
    public final c i;
    public final int j;
    public final int k;

    /* renamed from: o0.h.a.c.m.a$a  reason: collision with other inner class name */
    public static class C0081a implements Parcelable.Creator<a> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public a createFromParcel(Parcel parcel) {
            return new a((s) parcel.readParcelable(s.class.getClassLoader()), (s) parcel.readParcelable(s.class.getClassLoader()), (s) parcel.readParcelable(s.class.getClassLoader()), (c) parcel.readParcelable(c.class.getClassLoader()), null);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public a[] newArray(int i) {
            return new a[i];
        }
    }

    public static final class b {
        public static final long e = a0.a(s.w(1900, 0).l);
        public static final long f = a0.a(s.w(2100, 11).l);
        public long a = e;
        public long b = f;
        public Long c;
        public c d = new e(Long.MIN_VALUE);

        public b(a aVar) {
            this.a = aVar.f.l;
            this.b = aVar.g.l;
            this.c = Long.valueOf(aVar.h.l);
            this.d = aVar.i;
        }
    }

    public interface c extends Parcelable {
        boolean m(long j);
    }

    public a(s sVar, s sVar2, s sVar3, c cVar, C0081a aVar) {
        this.f = sVar;
        this.g = sVar2;
        this.h = sVar3;
        this.i = cVar;
        if (sVar.f.compareTo(sVar3.f) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        } else if (sVar3.f.compareTo(sVar2.f) <= 0) {
            this.k = sVar.C(sVar2) + 1;
            this.j = (sVar2.i - sVar.i) + 1;
        } else {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f.equals(aVar.f) && this.g.equals(aVar.g) && this.h.equals(aVar.h) && this.i.equals(aVar.i);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f, this.g, this.h, this.i});
    }

    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeParcelable(this.f, 0);
        parcel.writeParcelable(this.g, 0);
        parcel.writeParcelable(this.h, 0);
        parcel.writeParcelable(this.i, 0);
    }
}
