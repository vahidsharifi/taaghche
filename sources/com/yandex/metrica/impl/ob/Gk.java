package com.yandex.metrica.impl.ob;

import android.app.Activity;
import android.content.ComponentName;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes2.dex */
class Gk implements InterfaceC0734tl {

    @NonNull
    private final Zn a;

    public Gk() {
        this(new Zn());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0734tl
    @Nullable
    public Bundle a(@NonNull Activity activity) {
        ActivityInfo activityInfo;
        Zn zn = this.a;
        ComponentName componentName = activity.getComponentName();
        zn.getClass();
        try {
            activityInfo = activity.getPackageManager().getActivityInfo(componentName, 128);
        } catch (Throwable unused) {
            activityInfo = null;
        }
        if (activityInfo != null) {
            return activityInfo.metaData;
        }
        return null;
    }

    @VisibleForTesting
    public Gk(@NonNull Zn zn) {
        this.a = zn;
    }
}
