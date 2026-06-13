package com.google.firebase.perf.v1;

import com.google.firebase.perf.v1.NetworkConnectionInfo;
import com.google.protobuf.b0;
import defpackage.v22;

/* JADX INFO: loaded from: classes2.dex */
public interface NetworkConnectionInfoOrBuilder extends v22 {
    @Override // defpackage.v22
    /* synthetic */ b0 getDefaultInstanceForType();

    NetworkConnectionInfo.MobileSubtype getMobileSubtype();

    NetworkConnectionInfo.NetworkType getNetworkType();

    boolean hasMobileSubtype();

    boolean hasNetworkType();

    @Override // defpackage.v22
    /* synthetic */ boolean isInitialized();
}
