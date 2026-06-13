package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.ob.C0331dg;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.tf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0728tf {

    @NonNull
    private final InterfaceC0703sf a;

    public AbstractC0728tf(@NonNull InterfaceC0703sf interfaceC0703sf) {
        this.a = interfaceC0703sf;
    }

    public abstract C0331dg.a a(@NonNull Jf jf, @Nullable C0331dg.a aVar, @NonNull InterfaceC0678rf interfaceC0678rf);

    @NonNull
    public InterfaceC0703sf a() {
        return this.a;
    }
}
