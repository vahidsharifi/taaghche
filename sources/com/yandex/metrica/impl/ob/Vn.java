package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class Vn<T> extends Un {

    @Nullable
    private final Un b;

    public Vn(int i) {
        this(i, null);
    }

    public int b(@Nullable T t) {
        throw null;
    }

    public Vn(int i, @Nullable Un un) {
        super(i);
        this.b = un;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yandex.metrica.impl.ob.Un
    @NonNull
    public Tn<List<T>, Kn> a(@Nullable List<T> list) {
        int iB;
        int i = 0;
        if (list == null || (list.size() <= a() && this.b == null)) {
            iB = 0;
        } else {
            ArrayList arrayList = new ArrayList();
            iB = 0;
            int i2 = 0;
            for (Object obj : list) {
                if (i2 < a()) {
                    Un un = this.b;
                    if (un != null) {
                        Tn<Object, In> tnA = un.a(obj);
                        Object obj2 = tnA.a;
                        iB += tnA.b.a();
                        obj = obj2;
                    }
                    arrayList.add(obj);
                } else {
                    i++;
                    iB += b(obj);
                }
                i2++;
            }
            list = arrayList;
        }
        return new Tn<>(list, new Kn(i, iB));
    }
}
