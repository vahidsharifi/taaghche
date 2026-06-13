package com.google.firebase.perf.v1;

import com.google.protobuf.b0;
import defpackage.jt;
import defpackage.v22;

/* JADX INFO: loaded from: classes2.dex */
public interface WebApplicationInfoOrBuilder extends v22 {
    @Override // defpackage.v22
    /* synthetic */ b0 getDefaultInstanceForType();

    EffectiveConnectionType getEffectiveConnectionType();

    String getPageUrl();

    jt getPageUrlBytes();

    String getSdkVersion();

    jt getSdkVersionBytes();

    ServiceWorkerStatus getServiceWorkerStatus();

    VisibilityState getVisibilityState();

    boolean hasEffectiveConnectionType();

    boolean hasPageUrl();

    boolean hasSdkVersion();

    boolean hasServiceWorkerStatus();

    boolean hasVisibilityState();

    @Override // defpackage.v22
    /* synthetic */ boolean isInitialized();
}
