package io.adtrace.sdk;

import android.content.Context;
import android.net.Uri;
import io.adtrace.sdk.ActivityHandler;

/* JADX INFO: loaded from: classes2.dex */
public interface IActivityHandler {
    void addSessionCallbackParameter(String str, String str2);

    void addSessionPartnerParameter(String str, String str2);

    void enableLocation(boolean z);

    void finishedTrackingActivity(ResponseData responseData);

    void gdprForgetMe();

    ActivityState getActivityState();

    AdTraceConfig getAdTraceConfig();

    String getAdid();

    AdTraceAttribution getAttribution();

    String getBasePath();

    Context getContext();

    a getDeviceInfo();

    String getGdprPath();

    ActivityHandler.InternalState getInternalState();

    SessionParameters getSessionParameters();

    void gotOptOutResponse();

    void init(AdTraceConfig adTraceConfig);

    boolean isEnabled();

    void launchAttributionResponseTasks(AttributionResponseData attributionResponseData);

    void launchEventResponseTasks(EventResponseData eventResponseData);

    void launchSdkClickResponseTasks(SdkClickResponseData sdkClickResponseData);

    void launchSessionResponseTasks(SessionResponseData sessionResponseData);

    void onPause();

    void onResume();

    void readOpenUrl(Uri uri, long j);

    void removeSessionCallbackParameter(String str);

    void removeSessionPartnerParameter(String str);

    void resetSessionCallbackParameters();

    void resetSessionPartnerParameters();

    void sendFirstPackages();

    void sendInstallReferrer(String str, long j, long j2);

    void sendReftagReferrer();

    void setAskingAttribution(boolean z);

    void setEnabled(boolean z);

    void setOfflineMode(boolean z);

    void setPushToken(String str, boolean z);

    void teardown();

    void trackEvent(AdTraceEvent adTraceEvent);

    boolean updateAttributionI(AdTraceAttribution adTraceAttribution);
}
