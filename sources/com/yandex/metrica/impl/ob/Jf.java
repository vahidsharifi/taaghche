package com.yandex.metrica.impl.ob;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.C0331dg;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class Jf {
    private static final int[] c = {0, 1, 2, 3};
    private final SparseArray<HashMap<String, C0331dg.a>> a;
    private int b;

    public Jf() {
        this(c);
    }

    @Nullable
    public C0331dg.a a(int i, @NonNull String str) {
        return this.a.get(i).get(str);
    }

    public void b() {
        this.b++;
    }

    @NonNull
    public C0331dg c() {
        C0331dg c0331dg = new C0331dg();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.a.size(); i++) {
            SparseArray<HashMap<String, C0331dg.a>> sparseArray = this.a;
            Iterator<C0331dg.a> it = sparseArray.get(sparseArray.keyAt(i)).values().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        }
        c0331dg.b = (C0331dg.a[]) arrayList.toArray(new C0331dg.a[arrayList.size()]);
        return c0331dg;
    }

    @VisibleForTesting
    public Jf(int[] iArr) {
        this.a = new SparseArray<>();
        this.b = 0;
        for (int i : iArr) {
            this.a.put(i, new HashMap<>());
        }
    }

    public void a(@NonNull C0331dg.a aVar) {
        this.a.get(aVar.c).put(new String(aVar.b), aVar);
    }

    public int a() {
        return this.b;
    }
}
