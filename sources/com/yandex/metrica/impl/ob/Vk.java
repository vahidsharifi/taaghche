package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes2.dex */
public class Vk {

    @NonNull
    private final Map<Float, Integer> a = new HashMap();

    public Vk(@NonNull TreeSet<Float> treeSet) {
        Iterator<Float> it = treeSet.descendingSet().iterator();
        int i = 0;
        while (it.hasNext()) {
            this.a.put(it.next(), Integer.valueOf(i));
            i++;
        }
    }

    public void a(@NonNull Hl hl) {
        hl.s = this.a.get(hl.m);
    }
}
