package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.C0862yj;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class J2 implements S1<C0862yj> {

    @NonNull
    private final C0832xj a;

    @NonNull
    private final C0350ea b;

    public J2() {
        this(new C0832xj(), new C0350ea());
    }

    @Override // com.yandex.metrica.impl.ob.S1
    @Nullable
    public C0862yj a(int i, byte[] bArr, @NonNull Map map) {
        if (200 == i) {
            List list = (List) map.get("Content-Encoding");
            if (!U2.b(list) && "encrypted".equals(list.get(0))) {
                bArr = this.b.a(bArr, "hBnBQbZrmjPXEWVJ");
            }
            if (bArr != null) {
                C0862yj c0862yjA = this.a.a(bArr);
                if (C0862yj.a.OK == c0862yjA.z()) {
                    return c0862yjA;
                }
            }
        }
        return null;
    }

    @VisibleForTesting
    public J2(@NonNull C0832xj c0832xj, @NonNull C0350ea c0350ea) {
        this.a = c0832xj;
        this.b = c0350ea;
    }
}
