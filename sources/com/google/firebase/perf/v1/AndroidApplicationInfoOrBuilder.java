package com.google.firebase.perf.v1;

import com.google.protobuf.b0;
import defpackage.jt;
import defpackage.v22;

/* JADX INFO: loaded from: classes2.dex */
public interface AndroidApplicationInfoOrBuilder extends v22 {
    @Override // defpackage.v22
    /* synthetic */ b0 getDefaultInstanceForType();

    String getPackageName();

    jt getPackageNameBytes();

    String getSdkVersion();

    jt getSdkVersionBytes();

    String getVersionName();

    jt getVersionNameBytes();

    boolean hasPackageName();

    boolean hasSdkVersion();

    boolean hasVersionName();

    @Override // defpackage.v22
    /* synthetic */ boolean isInitialized();
}
