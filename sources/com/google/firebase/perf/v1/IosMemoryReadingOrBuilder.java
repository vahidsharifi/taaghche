package com.google.firebase.perf.v1;

import com.google.protobuf.b0;
import defpackage.v22;

/* JADX INFO: loaded from: classes2.dex */
public interface IosMemoryReadingOrBuilder extends v22 {
    long getClientTimeUs();

    @Override // defpackage.v22
    /* synthetic */ b0 getDefaultInstanceForType();

    int getFreeAppHeapMemoryKb();

    int getUsedAppHeapMemoryKb();

    boolean hasClientTimeUs();

    boolean hasFreeAppHeapMemoryKb();

    boolean hasUsedAppHeapMemoryKb();

    @Override // defpackage.v22
    /* synthetic */ boolean isInitialized();
}
