package com.yandex.metrica.impl.ob;

import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class ko<T> implements Comparator<Collection<T>> {
    private final ho<T> a;
    private final Comparator<T> b;

    public ko(ho<T> hoVar, Comparator<T> comparator) {
        this.a = hoVar;
        this.b = comparator;
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        Collection collection = (Collection) obj;
        Collection collection2 = (Collection) obj2;
        if (!((collection2 == null) ^ (collection == null))) {
            if (collection == collection2) {
                return 0;
            }
            if (collection.size() == collection2.size()) {
                HashMap map = new HashMap();
                for (Object obj3 : collection) {
                    map.put(this.a.a((T) obj3), obj3);
                }
                for (Object obj4 : collection2) {
                    Object obj5 = map.get(this.a.a((T) obj4));
                    if (obj5 == null || this.b.compare((T) obj5, (T) obj4) != 0) {
                    }
                }
                return 0;
            }
        }
        return 10;
    }
}
