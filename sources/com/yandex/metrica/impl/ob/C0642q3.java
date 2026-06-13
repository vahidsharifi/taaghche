package com.yandex.metrica.impl.ob;

import com.yandex.metrica.plugins.YandexMetricaPlugins;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.q3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0642q3 {
    private static final YandexMetricaPlugins a;

    static {
        Y yG = Y.g();
        defpackage.kb.e(yG, "ClientServiceLocator.getInstance()");
        InterfaceExecutorC0786vn interfaceExecutorC0786vnC = yG.c();
        defpackage.kb.e(interfaceExecutorC0786vnC, "ClientServiceLocator.get…stance().apiProxyExecutor");
        a = new C0617p3(new C0829xg(interfaceExecutorC0786vnC));
    }

    public static final YandexMetricaPlugins a() {
        return a;
    }
}
