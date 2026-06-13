package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.a6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0243a6 extends R5<AbstractC0693s5> {
    private final AbstractC0693s5 b;

    public C0243a6(Y5 y5, AbstractC0693s5 abstractC0693s5) {
        super(y5);
        this.b = abstractC0693s5;
    }

    @Override // com.yandex.metrica.impl.ob.R5
    public void a(@NonNull List<AbstractC0693s5> list) {
        list.add(this.b);
    }
}
