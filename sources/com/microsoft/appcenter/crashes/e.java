package com.microsoft.appcenter.crashes;

import com.microsoft.appcenter.crashes.Crashes;
import defpackage.at0;
import defpackage.g81;
import defpackage.xg0;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements Runnable {
    public final /* synthetic */ UUID a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Crashes.e c;
    public final /* synthetic */ Map d;
    public final /* synthetic */ Iterable e;
    public final /* synthetic */ Crashes f;

    public e(Crashes crashes, UUID uuid, String str, Crashes.e eVar, Map map, Iterable iterable) {
        this.f = crashes;
        this.a = uuid;
        this.b = str;
        this.c = eVar;
        this.d = map;
        this.e = iterable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g81 g81Var = new g81();
        g81Var.h = this.a;
        g81Var.e = this.b;
        g81Var.i = at0.d(((d) this.c).a);
        g81Var.g = this.d;
        ((xg0) this.f.a).f(g81Var, "groupErrors", 1);
        Crashes.o(this.f, this.a, this.e);
    }
}
