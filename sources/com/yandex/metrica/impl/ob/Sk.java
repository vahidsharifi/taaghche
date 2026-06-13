package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.Zl;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public class Sk implements InterfaceC0511km {

    @NonNull
    private final Pattern a;

    public Sk(@NonNull Pattern pattern) {
        this.a = pattern;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0511km
    public boolean a(@NonNull Object obj) {
        return !this.a.matcher((String) obj).matches();
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0511km
    @NonNull
    public Zl.b a() {
        return Zl.b.REGEXP_NOT_MATCHED;
    }
}
