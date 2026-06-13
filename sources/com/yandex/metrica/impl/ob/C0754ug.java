package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ug, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0754ug implements xo<Void> {

    @NonNull
    private final C0804wg a;

    public C0754ug(@NonNull C0804wg c0804wg) {
        this.a = c0804wg;
    }

    @Override // com.yandex.metrica.impl.ob.xo
    public vo a(@Nullable Void r1) {
        this.a.getClass();
        return C0517l3.h() ? vo.a(this) : vo.a(this, "YandexMetrica isn't initialized. Use YandexMetrica#activate(android.content.Context, String) method to activate.");
    }

    public vo a() {
        this.a.getClass();
        if (C0517l3.h()) {
            return vo.a(this);
        }
        return vo.a(this, "YandexMetrica isn't initialized. Use YandexMetrica#activate(android.content.Context, String) method to activate.");
    }
}
