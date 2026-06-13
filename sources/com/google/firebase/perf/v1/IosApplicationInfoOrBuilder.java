package com.google.firebase.perf.v1;

import com.google.protobuf.b0;
import defpackage.jt;
import defpackage.v22;

/* JADX INFO: loaded from: classes2.dex */
public interface IosApplicationInfoOrBuilder extends v22 {
    String getBundleShortVersion();

    jt getBundleShortVersionBytes();

    @Override // defpackage.v22
    /* synthetic */ b0 getDefaultInstanceForType();

    String getMccMnc();

    jt getMccMncBytes();

    NetworkConnectionInfo getNetworkConnectionInfo();

    String getSdkVersion();

    jt getSdkVersionBytes();

    boolean hasBundleShortVersion();

    boolean hasMccMnc();

    boolean hasNetworkConnectionInfo();

    boolean hasSdkVersion();

    @Override // defpackage.v22
    /* synthetic */ boolean isInitialized();
}
