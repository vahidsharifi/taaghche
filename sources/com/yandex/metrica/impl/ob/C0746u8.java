package com.yandex.metrica.impl.ob;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.F8;
import com.yandex.metrica.impl.ob.R8;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.u8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0746u8 {

    @NonNull
    private final C0771v8 a;

    @NonNull
    private final C0821x8 b;

    @NonNull
    private final F8.b c;

    public C0746u8(@NonNull C0771v8 c0771v8, @NonNull C0821x8 c0821x8, @NonNull F8.b bVar) {
        this.a = c0771v8;
        this.b = c0821x8;
        this.c = bVar;
    }

    public F8 a() {
        HashMap map = new HashMap();
        map.put("binary_data", R8.b.a);
        return this.c.a("auto_inapp", this.a.a(), this.a.b(), new SparseArray<>(), new H8("auto_inapp", map));
    }

    public F8 b() {
        HashMap map = new HashMap();
        map.put("preferences", R8.c.a);
        return this.c.a("client storage", this.a.c(), this.a.d(), new SparseArray<>(), new H8("metrica.db", map));
    }

    public F8 c() {
        return this.c.a("main", this.a.e(), this.a.f(), this.a.l(), new H8("main", this.b.a()));
    }

    public F8 d() {
        HashMap map = new HashMap();
        map.put("preferences", R8.c.a);
        return this.c.a("metrica_multiprocess.db", this.a.g(), this.a.h(), new SparseArray<>(), new H8("metrica_multiprocess.db", map));
    }

    public F8 e() {
        HashMap map = new HashMap();
        List<String> list = R8.c.a;
        map.put("preferences", list);
        map.put("binary_data", R8.b.a);
        map.put("startup", list);
        List<String> list2 = R8.a.a;
        map.put("l_dat", list2);
        map.put("lbs_dat", list2);
        return this.c.a("metrica.db", this.a.i(), this.a.j(), this.a.k(), new H8("metrica.db", map));
    }
}
