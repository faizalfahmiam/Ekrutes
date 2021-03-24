package com.google.android.gms.common.stats;

import android.text.TextUtils;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.karumi.dexter.BuildConfig;
import java.util.List;
import o0.h.a.b.b.m.m.a;

public abstract class StatsEvent extends a implements ReflectedParcelable {
    public String toString() {
        WakeLockEvent wakeLockEvent = (WakeLockEvent) this;
        long j = wakeLockEvent.g;
        int i = wakeLockEvent.h;
        String str = wakeLockEvent.i;
        int i2 = wakeLockEvent.l;
        List<String> list = wakeLockEvent.m;
        String str2 = BuildConfig.FLAVOR;
        String join = list == null ? str2 : TextUtils.join(",", list);
        int i3 = wakeLockEvent.p;
        String str3 = wakeLockEvent.j;
        if (str3 == null) {
            str3 = str2;
        }
        String str4 = wakeLockEvent.q;
        if (str4 == null) {
            str4 = str2;
        }
        float f = wakeLockEvent.r;
        String str5 = wakeLockEvent.k;
        if (str5 != null) {
            str2 = str5;
        }
        boolean z = wakeLockEvent.t;
        StringBuilder sb = new StringBuilder(str2.length() + str4.length() + str3.length() + String.valueOf(join).length() + String.valueOf(str).length() + 51);
        sb.append("\t");
        sb.append(str);
        sb.append("\t");
        sb.append(i2);
        sb.append("\t");
        sb.append(join);
        sb.append("\t");
        sb.append(i3);
        sb.append("\t");
        sb.append(str3);
        sb.append("\t");
        sb.append(str4);
        sb.append("\t");
        sb.append(f);
        sb.append("\t");
        sb.append(str2);
        sb.append("\t");
        sb.append(z);
        String sb2 = sb.toString();
        StringBuilder sb3 = new StringBuilder(String.valueOf(sb2).length() + 53);
        sb3.append(j);
        sb3.append("\t");
        sb3.append(i);
        sb3.append("\t");
        sb3.append(-1L);
        sb3.append(sb2);
        return sb3.toString();
    }
}
