package com.google.android.gms.measurement;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.annotation.Keep;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import m0.h.a.b.b.p.c;
import m0.h.a.b.b.p.d;
import m0.h.a.b.e.e.f;
import m0.h.a.b.f.b.a;
import m0.h.a.b.f.b.a5;
import m0.h.a.b.f.b.d7;
import m0.h.a.b.f.b.f6;

@Deprecated
public class AppMeasurement {
    public static volatile AppMeasurement d;
    public final a5 a;
    public final d7 b;
    public final boolean c;

    public static class ConditionalUserProperty {
        @Keep
        public boolean mActive;
        @Keep
        public String mAppId;
        @Keep
        public long mCreationTimestamp;
        @Keep
        public String mExpiredEventName;
        @Keep
        public Bundle mExpiredEventParams;
        @Keep
        public String mName;
        @Keep
        public String mOrigin;
        @Keep
        public long mTimeToLive;
        @Keep
        public String mTimedOutEventName;
        @Keep
        public Bundle mTimedOutEventParams;
        @Keep
        public String mTriggerEventName;
        @Keep
        public long mTriggerTimeout;
        @Keep
        public String mTriggeredEventName;
        @Keep
        public Bundle mTriggeredEventParams;
        @Keep
        public long mTriggeredTimestamp;
        @Keep
        public Object mValue;

        public ConditionalUserProperty() {
        }

        public ConditionalUserProperty(Bundle bundle) {
            Objects.requireNonNull(bundle, "null reference");
            this.mAppId = (String) d.w(bundle, "app_id", String.class, null);
            this.mOrigin = (String) d.w(bundle, "origin", String.class, null);
            this.mName = (String) d.w(bundle, "name", String.class, null);
            this.mValue = d.w(bundle, "value", Object.class, null);
            this.mTriggerEventName = (String) d.w(bundle, "trigger_event_name", String.class, null);
            this.mTriggerTimeout = ((Long) d.w(bundle, "trigger_timeout", Long.class, 0L)).longValue();
            this.mTimedOutEventName = (String) d.w(bundle, "timed_out_event_name", String.class, null);
            this.mTimedOutEventParams = (Bundle) d.w(bundle, "timed_out_event_params", Bundle.class, null);
            this.mTriggeredEventName = (String) d.w(bundle, "triggered_event_name", String.class, null);
            this.mTriggeredEventParams = (Bundle) d.w(bundle, "triggered_event_params", Bundle.class, null);
            this.mTimeToLive = ((Long) d.w(bundle, "time_to_live", Long.class, 0L)).longValue();
            this.mExpiredEventName = (String) d.w(bundle, "expired_event_name", String.class, null);
            this.mExpiredEventParams = (Bundle) d.w(bundle, "expired_event_params", Bundle.class, null);
            this.mActive = ((Boolean) d.w(bundle, "active", Boolean.class, Boolean.FALSE)).booleanValue();
            this.mCreationTimestamp = ((Long) d.w(bundle, "creation_timestamp", Long.class, 0L)).longValue();
            this.mTriggeredTimestamp = ((Long) d.w(bundle, "triggered_timestamp", Long.class, 0L)).longValue();
        }

        public final Bundle a() {
            Bundle bundle = new Bundle();
            String str = this.mAppId;
            if (str != null) {
                bundle.putString("app_id", str);
            }
            String str2 = this.mOrigin;
            if (str2 != null) {
                bundle.putString("origin", str2);
            }
            String str3 = this.mName;
            if (str3 != null) {
                bundle.putString("name", str3);
            }
            Object obj = this.mValue;
            if (obj != null) {
                d.F(bundle, obj);
            }
            String str4 = this.mTriggerEventName;
            if (str4 != null) {
                bundle.putString("trigger_event_name", str4);
            }
            bundle.putLong("trigger_timeout", this.mTriggerTimeout);
            String str5 = this.mTimedOutEventName;
            if (str5 != null) {
                bundle.putString("timed_out_event_name", str5);
            }
            Bundle bundle2 = this.mTimedOutEventParams;
            if (bundle2 != null) {
                bundle.putBundle("timed_out_event_params", bundle2);
            }
            String str6 = this.mTriggeredEventName;
            if (str6 != null) {
                bundle.putString("triggered_event_name", str6);
            }
            Bundle bundle3 = this.mTriggeredEventParams;
            if (bundle3 != null) {
                bundle.putBundle("triggered_event_params", bundle3);
            }
            bundle.putLong("time_to_live", this.mTimeToLive);
            String str7 = this.mExpiredEventName;
            if (str7 != null) {
                bundle.putString("expired_event_name", str7);
            }
            Bundle bundle4 = this.mExpiredEventParams;
            if (bundle4 != null) {
                bundle.putBundle("expired_event_params", bundle4);
            }
            bundle.putLong("creation_timestamp", this.mCreationTimestamp);
            bundle.putBoolean("active", this.mActive);
            bundle.putLong("triggered_timestamp", this.mTriggeredTimestamp);
            return bundle;
        }
    }

    public AppMeasurement(a5 a5Var) {
        Objects.requireNonNull(a5Var, "null reference");
        this.a = a5Var;
        this.b = null;
        this.c = false;
    }

    @Keep
    @Deprecated
    public static AppMeasurement getInstance(Context context) {
        d7 d7Var;
        if (d == null) {
            synchronized (AppMeasurement.class) {
                if (d == null) {
                    try {
                        d7Var = (d7) Class.forName("com.google.firebase.analytics.FirebaseAnalytics").getDeclaredMethod("getScionFrontendApiImplementation", Context.class, Bundle.class).invoke(null, context, null);
                    } catch (ClassNotFoundException unused) {
                        d7Var = null;
                    }
                    if (d7Var != null) {
                        d = new AppMeasurement(d7Var);
                    } else {
                        d = new AppMeasurement(a5.a(context, new f(0, 0, true, null, null, null, null), null));
                    }
                }
            }
        }
        return d;
    }

    @Keep
    public void beginAdUnitExposure(String str) {
        if (this.c) {
            this.b.h(str);
            return;
        }
        a A = this.a.A();
        Objects.requireNonNull((c) this.a.n);
        A.w(str, SystemClock.elapsedRealtime());
    }

    @Keep
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        if (this.c) {
            this.b.l(str, str2, bundle);
            return;
        }
        f6 s = this.a.s();
        Objects.requireNonNull(s.a);
        s.P(null, str, str2, bundle);
    }

    @Keep
    public void clearConditionalUserPropertyAs(String str, String str2, String str3, Bundle bundle) {
        if (this.c) {
            throw new IllegalStateException("Unexpected call on client side");
        }
        f6 s = this.a.s();
        Objects.requireNonNull(s);
        m0.g.a.a.c.e(str);
        s.m();
        throw null;
    }

    @Keep
    public void endAdUnitExposure(String str) {
        if (this.c) {
            this.b.j(str);
            return;
        }
        a A = this.a.A();
        Objects.requireNonNull((c) this.a.n);
        A.z(str, SystemClock.elapsedRealtime());
    }

    @Keep
    public long generateEventId() {
        return this.c ? this.b.e() : this.a.t().u0();
    }

    @Keep
    public String getAppInstanceId() {
        if (this.c) {
            return this.b.c();
        }
        f6 s = this.a.s();
        Objects.requireNonNull(s.a);
        return s.g.get();
    }

    @Keep
    public List<ConditionalUserProperty> getConditionalUserProperties(String str, String str2) {
        List<Bundle> list;
        if (this.c) {
            list = this.b.g(str, str2);
        } else {
            f6 s = this.a.s();
            Objects.requireNonNull(s.a);
            list = s.M(null, str, str2);
        }
        ArrayList arrayList = new ArrayList(list == null ? 0 : list.size());
        for (Bundle bundle : list) {
            arrayList.add(new ConditionalUserProperty(bundle));
        }
        return arrayList;
    }

    @Keep
    public List<ConditionalUserProperty> getConditionalUserPropertiesAs(String str, String str2, String str3) {
        if (this.c) {
            throw new IllegalStateException("Unexpected call on client side");
        }
        f6 s = this.a.s();
        Objects.requireNonNull(s);
        m0.g.a.a.c.e(str);
        s.m();
        throw null;
    }

    @Keep
    public String getCurrentScreenClass() {
        return this.c ? this.b.b() : this.a.s().J();
    }

    @Keep
    public String getCurrentScreenName() {
        return this.c ? this.b.a() : this.a.s().I();
    }

    @Keep
    public String getGmpAppId() {
        return this.c ? this.b.d() : this.a.s().K();
    }

    @Keep
    public int getMaxUserProperties(String str) {
        if (this.c) {
            return this.b.i(str);
        }
        this.a.s();
        m0.g.a.a.c.e(str);
        return 25;
    }

    @Keep
    public Map<String, Object> getUserProperties(String str, String str2, boolean z) {
        if (this.c) {
            return this.b.k(str, str2, z);
        }
        f6 s = this.a.s();
        Objects.requireNonNull(s.a);
        return s.N(null, str, str2, z);
    }

    @Keep
    public Map<String, Object> getUserPropertiesAs(String str, String str2, String str3, boolean z) {
        if (this.c) {
            throw new IllegalStateException("Unexpected call on client side");
        }
        f6 s = this.a.s();
        Objects.requireNonNull(s);
        m0.g.a.a.c.e(str);
        s.m();
        throw null;
    }

    @Keep
    public void logEventInternal(String str, String str2, Bundle bundle) {
        if (this.c) {
            this.b.m(str, str2, bundle);
        } else {
            this.a.s().B(str, str2, bundle);
        }
    }

    @Keep
    public void setConditionalUserProperty(ConditionalUserProperty conditionalUserProperty) {
        Objects.requireNonNull(conditionalUserProperty, "null reference");
        if (this.c) {
            this.b.f(conditionalUserProperty.a());
            return;
        }
        f6 s = this.a.s();
        Bundle a2 = conditionalUserProperty.a();
        Objects.requireNonNull((c) s.a.n);
        s.x(a2, System.currentTimeMillis());
    }

    @Keep
    public void setConditionalUserPropertyAs(ConditionalUserProperty conditionalUserProperty) {
        Objects.requireNonNull(conditionalUserProperty, "null reference");
        if (this.c) {
            throw new IllegalStateException("Unexpected call on client side");
        }
        f6 s = this.a.s();
        Bundle a2 = conditionalUserProperty.a();
        Objects.requireNonNull(s);
        m0.g.a.a.c.e(a2.getString("app_id"));
        s.m();
        throw null;
    }

    public AppMeasurement(d7 d7Var) {
        Objects.requireNonNull(d7Var, "null reference");
        this.b = d7Var;
        this.a = null;
        this.c = true;
    }
}
