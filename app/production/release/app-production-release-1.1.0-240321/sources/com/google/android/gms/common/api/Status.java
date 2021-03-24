package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.Arrays;
import o0.g.a.a.c;
import o0.h.a.b.b.l.e;
import o0.h.a.b.b.m.l;
import o0.h.a.b.b.m.m.a;

public final class Status extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<Status> CREATOR = new e();
    public static final Status j = new Status(0, null);
    public static final Status k = new Status(15, null);
    public static final Status l = new Status(16, null);
    public final int f;
    public final int g;
    public final String h;
    public final PendingIntent i;

    public Status(int i2, int i3, String str, PendingIntent pendingIntent) {
        this.f = i2;
        this.g = i3;
        this.h = str;
        this.i = pendingIntent;
    }

    public Status(int i2, String str) {
        this.f = 1;
        this.g = i2;
        this.h = str;
        this.i = null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.f == status.f && this.g == status.g && c.u(this.h, status.h) && c.u(this.i, status.i);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f), Integer.valueOf(this.g), this.h, this.i});
    }

    public final String toString() {
        l lVar = new l(this, null);
        String str = this.h;
        if (str == null) {
            int i2 = this.g;
            switch (i2) {
                case -1:
                    str = "SUCCESS_CACHE";
                    break;
                case 0:
                    str = "SUCCESS";
                    break;
                case 1:
                case 9:
                case 11:
                case 12:
                default:
                    str = o0.b.a.a.a.G(32, "unknown status code: ", i2);
                    break;
                case 2:
                    str = "SERVICE_VERSION_UPDATE_REQUIRED";
                    break;
                case 3:
                    str = "SERVICE_DISABLED";
                    break;
                case 4:
                    str = "SIGN_IN_REQUIRED";
                    break;
                case 5:
                    str = "INVALID_ACCOUNT";
                    break;
                case 6:
                    str = "RESOLUTION_REQUIRED";
                    break;
                case 7:
                    str = "NETWORK_ERROR";
                    break;
                case 8:
                    str = "INTERNAL_ERROR";
                    break;
                case 10:
                    str = "DEVELOPER_ERROR";
                    break;
                case 13:
                    str = "ERROR";
                    break;
                case 14:
                    str = "INTERRUPTED";
                    break;
                case 15:
                    str = "TIMEOUT";
                    break;
                case 16:
                    str = "CANCELED";
                    break;
                case 17:
                    str = "API_NOT_CONNECTED";
                    break;
                case 18:
                    str = "DEAD_CLIENT";
                    break;
            }
        }
        lVar.a("statusCode", str);
        lVar.a("resolution", this.i);
        return lVar.toString();
    }

    public final void writeToParcel(Parcel parcel, int i2) {
        int L = c.L(parcel, 20293);
        int i3 = this.g;
        c.R(parcel, 1, 4);
        parcel.writeInt(i3);
        c.J(parcel, 2, this.h, false);
        c.I(parcel, 3, this.i, i2, false);
        int i4 = this.f;
        c.R(parcel, 1000, 4);
        parcel.writeInt(i4);
        c.Q(parcel, L);
    }
}
