package com.yandex.metrica.identifiers.impl;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.IBinder;
import com.google.android.exoplayer2.C;
import defpackage.h0;
import defpackage.kb;
import defpackage.p12;
import defpackage.w61;
import defpackage.y31;

/* JADX INFO: loaded from: classes2.dex */
public final class e {
    public final d a;
    public final y31 b;
    public final String c;
    public final w d;

    public e(Intent intent, y31 y31Var, String str) {
        kb.f(intent, "intent");
        kb.f(y31Var, "converter");
        d dVar = new d(intent, str);
        w wVar = new w();
        kb.f("[AdInServiceConnectionController-" + str + ']', w61.COL_TAG);
        this.a = dVar;
        this.b = y31Var;
        this.c = str;
        this.d = wVar;
    }

    public final Object a(Context context) throws j {
        ResolveInfo resolveInfoResolveService;
        kb.f(context, "context");
        Intent intent = this.a.a;
        kb.e(intent, "connection.intent");
        this.d.getClass();
        IBinder iBinder = null;
        try {
            resolveInfoResolveService = context.getPackageManager().resolveService(intent, 0);
        } catch (Throwable unused) {
            resolveInfoResolveService = null;
        }
        if (resolveInfoResolveService == null) {
            throw new m(h0.a(p12.a("could not resolve "), this.c, " services"));
        }
        try {
            d dVar = this.a;
            if (context.bindService(dVar.a, dVar, 1)) {
                d dVar2 = this.a;
                if (dVar2.b == null) {
                    synchronized (dVar2.c) {
                        if (dVar2.b == null) {
                            try {
                                dVar2.c.wait(C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                            } catch (InterruptedException unused2) {
                            }
                        }
                    }
                }
                iBinder = dVar2.b;
            }
        } catch (Throwable unused3) {
        }
        if (iBinder != null) {
            return this.b.invoke(iBinder);
        }
        throw new j(h0.a(p12.a("could not bind to "), this.c, " services"));
    }

    public final void b(Context context) {
        kb.f(context, "context");
        try {
            this.a.a(context);
        } catch (Throwable unused) {
        }
    }
}
