package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.p12;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0628pe implements InterfaceC0404ge {

    @NonNull
    private Set<String> a;

    public C0628pe(@Nullable List<C0528le> list) {
        if (list == null) {
            this.a = new HashSet();
            return;
        }
        this.a = new HashSet(list.size());
        for (C0528le c0528le : list) {
            if (c0528le.b) {
                this.a.add(c0528le.a);
            }
        }
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0404ge
    public boolean a(@NonNull String str) {
        return this.a.contains(str);
    }

    public String toString() {
        StringBuilder sbA = p12.a("StartupBasedPermissionStrategy{mEnabledPermissions=");
        sbA.append(this.a);
        sbA.append('}');
        return sbA.toString();
    }
}
