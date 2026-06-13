package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ie, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0454ie {

    @NonNull
    private InterfaceC0404ge a;

    public C0454ie(@NonNull InterfaceC0404ge interfaceC0404ge) {
        this.a = interfaceC0404ge;
    }

    public void a(@NonNull InterfaceC0404ge interfaceC0404ge) {
        this.a = interfaceC0404ge;
    }

    public boolean b(@NonNull Context context) {
        if (this.a.a("android.permission.READ_PHONE_STATE")) {
            return C0379fe.a(context, "android.permission.READ_PHONE_STATE");
        }
        return false;
    }

    public boolean c(@NonNull Context context) {
        if (this.a.a("android.permission.ACCESS_WIFI_STATE")) {
            return C0379fe.a(context, "android.permission.ACCESS_WIFI_STATE");
        }
        return false;
    }

    public boolean a(@NonNull Context context) {
        if (this.a.a("android.permission.ACCESS_COARSE_LOCATION")) {
            return C0379fe.a(context, "android.permission.ACCESS_COARSE_LOCATION");
        }
        return false;
    }
}
