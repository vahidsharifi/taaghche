package com.yandex.metrica.impl.ob;

import android.app.Activity;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes2.dex */
class Ik implements InterfaceC0734tl {

    @Nullable
    private final Bundle a;

    public Ik(@NonNull Context context) {
        this(context, new Zn());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0734tl
    @Nullable
    public Bundle a(@NonNull Activity activity) {
        return this.a;
    }

    @VisibleForTesting
    public Ik(@NonNull Context context, @NonNull Zn zn) {
        ApplicationInfo applicationInfoA = zn.a(context, context.getPackageName(), 128);
        if (applicationInfoA != null) {
            this.a = applicationInfoA.metaData;
        } else {
            this.a = null;
        }
    }
}
