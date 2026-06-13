package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class Id extends AbstractC0315d0 {

    @NonNull
    private final C0292c3 b;

    public Id(@Nullable AbstractC0315d0 abstractC0315d0, @NonNull C0292c3 c0292c3) {
        super(null);
        this.b = c0292c3;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0315d0
    public void b(@Nullable Object obj) {
        List list = (List) obj;
        if (list != null) {
            this.b.b(list);
        }
    }
}
