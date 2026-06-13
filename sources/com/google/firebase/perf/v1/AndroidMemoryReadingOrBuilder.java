package com.google.firebase.perf.v1;

import com.google.protobuf.b0;
import defpackage.v22;

/* JADX INFO: loaded from: classes2.dex */
public interface AndroidMemoryReadingOrBuilder extends v22 {
    long getClientTimeUs();

    @Override // defpackage.v22
    /* synthetic */ b0 getDefaultInstanceForType();

    int getUsedAppJavaHeapMemoryKb();

    boolean hasClientTimeUs();

    boolean hasUsedAppJavaHeapMemoryKb();

    @Override // defpackage.v22
    /* synthetic */ boolean isInitialized();
}
