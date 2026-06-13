package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.content.pm.PackageInfo;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.qe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0653qe implements InterfaceC0503ke {

    @NonNull
    private final Context a;

    @NonNull
    private final String b;

    @NonNull
    private final Zn c;

    public C0653qe(@NonNull Context context, @NonNull String str, @NonNull Zn zn) {
        this.a = context;
        this.b = str;
        this.c = zn;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0503ke
    @NonNull
    public List<C0528le> a() {
        ArrayList arrayList = new ArrayList();
        PackageInfo packageInfoB = this.c.b(this.a, this.b, 4096);
        if (packageInfoB != null) {
            for (String str : packageInfoB.requestedPermissions) {
                arrayList.add(new C0528le(str, true));
            }
        }
        return arrayList;
    }
}
