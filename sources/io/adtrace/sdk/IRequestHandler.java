package io.adtrace.sdk;

/* JADX INFO: loaded from: classes2.dex */
public interface IRequestHandler {
    void init(IActivityHandler iActivityHandler, IPackageHandler iPackageHandler);

    void sendPackage(ActivityPackage activityPackage, int i);

    void teardown();
}
