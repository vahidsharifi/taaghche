package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.Zl;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0709sl implements InterfaceC0511km {

    @NonNull
    private final Pattern a;

    public C0709sl(@NonNull Pattern pattern) {
        this.a = pattern;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0511km
    public boolean a(@NonNull Object obj) {
        return this.a.matcher((String) obj).matches();
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0511km
    @NonNull
    public Zl.b a() {
        return Zl.b.BAD_REGEXP_MATCHED;
    }
}
