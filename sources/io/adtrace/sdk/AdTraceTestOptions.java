package io.adtrace.sdk;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class AdTraceTestOptions {
    public String basePath;
    public String baseUrl;
    public Context context;
    public String gdprPath;
    public String gdprUrl;
    public Boolean noBackoffWait;
    public Long sessionIntervalInMilliseconds;
    public Long subsessionIntervalInMilliseconds;
    public Boolean teardown;
    public Long timerIntervalInMilliseconds;
    public Long timerStartInMilliseconds;
    public Boolean tryInstallReferrer = Boolean.FALSE;
    public Boolean useTestConnectionOptions;
}
