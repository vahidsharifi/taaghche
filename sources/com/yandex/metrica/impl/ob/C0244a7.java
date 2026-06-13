package com.yandex.metrica.impl.ob;

import com.yandex.metrica.plugins.PluginErrorDetails;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.a7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0244a7 {
    private final K0 a;

    public C0244a7(K0 k0) {
        this.a = k0;
    }

    public final C0621p7 a(PluginErrorDetails pluginErrorDetails) {
        return C0646q7.a(pluginErrorDetails.getExceptionClass(), pluginErrorDetails.getMessage(), pluginErrorDetails.getStacktrace(), pluginErrorDetails.getPlatform(), pluginErrorDetails.getVirtualMachineVersion(), pluginErrorDetails.getPluginEnvironment(), this.a.a(), this.a.b());
    }
}
