package com.yandex.metrica.impl.ob;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageInfo;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ne, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@TargetApi(16)
class C0578ne implements InterfaceC0503ke {
    private final Context a;
    private final Zn b;

    @VisibleForTesting
    public C0578ne(Context context, @NonNull Zn zn) {
        this.a = context;
        this.b = zn;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0503ke
    @NonNull
    public List<C0528le> a() {
        ArrayList arrayList = new ArrayList();
        Zn zn = this.b;
        Context context = this.a;
        PackageInfo packageInfoB = zn.b(context, context.getPackageName(), 4096);
        if (packageInfoB == null) {
            return arrayList;
        }
        String[] strArr = packageInfoB.requestedPermissions;
        int[] iArr = packageInfoB.requestedPermissionsFlags;
        if (strArr == null) {
            return arrayList;
        }
        for (int i = 0; i < strArr.length; i++) {
            String str = strArr[i];
            if (iArr == null || iArr.length <= i || (iArr[i] & 2) == 0) {
                arrayList.add(new C0528le(str, false));
            } else {
                arrayList.add(new C0528le(str, true));
            }
        }
        return arrayList;
    }
}
