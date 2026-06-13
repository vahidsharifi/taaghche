package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.content.pm.PackageManager;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class C5 extends AbstractC0693s5 {

    @NonNull
    private final C0291c2 b;

    @NonNull
    private final J8 c;

    @NonNull
    private final Zn d;

    public C5(@NonNull C0369f4 c0369f4) {
        this(c0369f4, c0369f4.w(), P0.i().m(), new Zn());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0569n5
    public boolean a(@NonNull C0489k0 c0489k0) {
        String strA;
        C0369f4 c0369f4A = a();
        if (this.c.l()) {
            return false;
        }
        C0489k0 c0489k0E = c0369f4A.m().Q() ? C0489k0.e(c0489k0) : C0489k0.c(c0489k0);
        JSONObject jSONObject = new JSONObject();
        Zn zn = this.d;
        Context contextG = c0369f4A.g();
        String strB = c0369f4A.e().b();
        zn.getClass();
        JSONObject jSONObject2 = null;
        try {
            PackageManager packageManager = contextG.getPackageManager();
            strA = U2.a(30) ? C0261ao.a(packageManager, strB) : packageManager.getInstallerPackageName(strB);
        } catch (Throwable unused) {
            strA = null;
        }
        if (strA == null) {
            strA = "";
        }
        try {
            jSONObject.put("appInstaller", strA);
            Oe oeA = this.b.a();
            if (oeA.c) {
                jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("trackingId", oeA.a);
                    if (oeA.b.length() > 0) {
                        jSONObject2.put("additionalParams", oeA.b);
                    }
                } catch (Throwable unused2) {
                }
            }
            jSONObject.put("preloadInfo", jSONObject2);
        } catch (Throwable unused3) {
        }
        c0369f4A.r().b(c0489k0E.f(jSONObject.toString()));
        this.c.b(true);
        return false;
    }

    @VisibleForTesting
    public C5(@NonNull C0369f4 c0369f4, @NonNull J8 j8, @NonNull C0291c2 c0291c2, @NonNull Zn zn) {
        super(c0369f4);
        this.c = j8;
        this.b = c0291c2;
        this.d = zn;
    }
}
