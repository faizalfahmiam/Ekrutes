package m0.h.a.b.b;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import m0.g.a.a.c;
import m0.h.a.b.b.m.l;
import m0.h.a.b.b.m.m.a;

public final class b extends a {
    public static final Parcelable.Creator<b> CREATOR = new r();
    public static final b j = new b(0);
    public final int f;
    public final int g;
    public final PendingIntent h;
    public final String i;

    public b(int i2) {
        this.f = 1;
        this.g = i2;
        this.h = null;
        this.i = null;
    }

    public b(int i2, int i3, PendingIntent pendingIntent, String str) {
        this.f = i2;
        this.g = i3;
        this.h = pendingIntent;
        this.i = str;
    }

    public static String h(int i2) {
        if (i2 == 99) {
            return "UNFINISHED";
        }
        if (i2 == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i2) {
            case -1:
                return "UNKNOWN";
            case 0:
                return "SUCCESS";
            case 1:
                return "SERVICE_MISSING";
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return "NETWORK_ERROR";
            case 8:
                return "INTERNAL_ERROR";
            case 9:
                return "SERVICE_INVALID";
            case 10:
                return "DEVELOPER_ERROR";
            case 11:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i2) {
                    case 13:
                        return "CANCELED";
                    case 14:
                        return "TIMEOUT";
                    case 15:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case 17:
                        return "SIGN_IN_FAILED";
                    case 18:
                        return "SERVICE_UPDATING";
                    case 19:
                        return "SERVICE_MISSING_PERMISSION";
                    case 20:
                        return "RESTRICTED_PROFILE";
                    case 21:
                        return "API_VERSION_UPDATE_REQUIRED";
                    default:
                        StringBuilder sb = new StringBuilder(31);
                        sb.append("UNKNOWN_ERROR_CODE(");
                        sb.append(i2);
                        sb.append(")");
                        return sb.toString();
                }
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.g == bVar.g && c.u(this.h, bVar.h) && c.u(this.i, bVar.i);
    }

    public final boolean g() {
        return this.g == 0;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.g), this.h, this.i});
    }

    public final String toString() {
        l lVar = new l(this, null);
        lVar.a("statusCode", h(this.g));
        lVar.a("resolution", this.h);
        lVar.a("message", this.i);
        return lVar.toString();
    }

    public final void writeToParcel(Parcel parcel, int i2) {
        int L = c.L(parcel, 20293);
        int i3 = this.f;
        c.R(parcel, 1, 4);
        parcel.writeInt(i3);
        int i4 = this.g;
        c.R(parcel, 2, 4);
        parcel.writeInt(i4);
        c.I(parcel, 3, this.h, i2, false);
        c.J(parcel, 4, this.i, false);
        c.Q(parcel, L);
    }

    public b(int i2, PendingIntent pendingIntent) {
        this.f = 1;
        this.g = i2;
        this.h = pendingIntent;
        this.i = null;
    }
}
