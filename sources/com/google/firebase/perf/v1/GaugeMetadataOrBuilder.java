package com.google.firebase.perf.v1;

import com.google.protobuf.b0;
import defpackage.jt;
import defpackage.v22;

/* JADX INFO: loaded from: classes2.dex */
public interface GaugeMetadataOrBuilder extends v22 {
    int getCpuClockRateKhz();

    int getCpuProcessorCount();

    @Override // defpackage.v22
    /* synthetic */ b0 getDefaultInstanceForType();

    int getDeviceRamSizeKb();

    int getMaxAppJavaHeapMemoryKb();

    int getMaxEncouragedAppJavaHeapMemoryKb();

    String getProcessName();

    jt getProcessNameBytes();

    boolean hasCpuClockRateKhz();

    boolean hasCpuProcessorCount();

    boolean hasDeviceRamSizeKb();

    boolean hasMaxAppJavaHeapMemoryKb();

    boolean hasMaxEncouragedAppJavaHeapMemoryKb();

    boolean hasProcessName();

    @Override // defpackage.v22
    /* synthetic */ boolean isInitialized();
}
