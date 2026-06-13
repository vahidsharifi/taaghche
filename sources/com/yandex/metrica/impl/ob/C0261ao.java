package com.yandex.metrica.impl.ob;

import android.annotation.TargetApi;
import android.content.pm.InstallSourceInfo;
import android.content.pm.PackageManager;
import com.yandex.metrica.DoNotInline;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ao, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@TargetApi(30)
@DoNotInline
public final class C0261ao {
    public static final C0261ao a = new C0261ao();

    private C0261ao() {
    }

    public static final String a(PackageManager packageManager, String str) throws PackageManager.NameNotFoundException {
        InstallSourceInfo installSourceInfo = packageManager.getInstallSourceInfo(str);
        defpackage.kb.e(installSourceInfo, "packageManager.getInstallSourceInfo(packageName)");
        return installSourceInfo.getInstallingPackageName();
    }
}
