package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.zl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0889zl implements InterfaceC0535ll {

    @NonNull
    private final List<Zl> a = new ArrayList();

    @Override // com.yandex.metrica.impl.ob.InterfaceC0784vl
    public void a(@NonNull Zl zl) {
        this.a.add(zl);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0535ll
    @NonNull
    public List<Zl> a() {
        return this.a;
    }
}
