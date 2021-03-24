package o0.h.a.b.e.e;

import android.os.Bundle;
import android.os.IInterface;
import java.util.Map;
import o0.h.a.b.c.a;

public interface gc extends IInterface {
    void beginAdUnitExposure(String str, long j);

    void clearConditionalUserProperty(String str, String str2, Bundle bundle);

    void endAdUnitExposure(String str, long j);

    void generateEventId(hc hcVar);

    void getAppInstanceId(hc hcVar);

    void getCachedAppInstanceId(hc hcVar);

    void getConditionalUserProperties(String str, String str2, hc hcVar);

    void getCurrentScreenClass(hc hcVar);

    void getCurrentScreenName(hc hcVar);

    void getGmpAppId(hc hcVar);

    void getMaxUserProperties(String str, hc hcVar);

    void getTestFlag(hc hcVar, int i);

    void getUserProperties(String str, String str2, boolean z, hc hcVar);

    void initForTests(Map map);

    void initialize(a aVar, f fVar, long j);

    void isDataCollectionEnabled(hc hcVar);

    void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j);

    void logEventAndBundle(String str, String str2, Bundle bundle, hc hcVar, long j);

    void logHealthData(int i, String str, a aVar, a aVar2, a aVar3);

    void onActivityCreated(a aVar, Bundle bundle, long j);

    void onActivityDestroyed(a aVar, long j);

    void onActivityPaused(a aVar, long j);

    void onActivityResumed(a aVar, long j);

    void onActivitySaveInstanceState(a aVar, hc hcVar, long j);

    void onActivityStarted(a aVar, long j);

    void onActivityStopped(a aVar, long j);

    void performAction(Bundle bundle, hc hcVar, long j);

    void registerOnMeasurementEventListener(c cVar);

    void resetAnalyticsData(long j);

    void setConditionalUserProperty(Bundle bundle, long j);

    void setCurrentScreen(a aVar, String str, String str2, long j);

    void setDataCollectionEnabled(boolean z);

    void setDefaultEventParameters(Bundle bundle);

    void setEventInterceptor(c cVar);

    void setInstanceIdProvider(d dVar);

    void setMeasurementEnabled(boolean z, long j);

    void setMinimumSessionDuration(long j);

    void setSessionTimeoutDuration(long j);

    void setUserId(String str, long j);

    void setUserProperty(String str, String str2, a aVar, boolean z, long j);

    void unregisterOnMeasurementEventListener(c cVar);
}
