package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import defpackage.wx3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0463j implements InterfaceC0687s {
    private boolean a;

    @NonNull
    private final InterfaceC0737u b;

    @NonNull
    private final Map<String, wx3> c = new HashMap();

    public C0463j(@NonNull InterfaceC0737u interfaceC0737u) {
        C0791w3 c0791w3 = (C0791w3) interfaceC0737u;
        for (wx3 wx3Var : c0791w3.a()) {
            this.c.put(wx3Var.b, wx3Var);
        }
        this.a = c0791w3.b();
        this.b = c0791w3;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0687s
    @WorkerThread
    public void a(@NonNull Map<String, wx3> map) {
        for (wx3 wx3Var : map.values()) {
            this.c.put(wx3Var.b, wx3Var);
        }
        ((C0791w3) this.b).a(new ArrayList(this.c.values()), this.a);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0687s
    public void b() {
        if (this.a) {
            return;
        }
        this.a = true;
        ((C0791w3) this.b).a(new ArrayList(this.c.values()), this.a);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0687s
    @Nullable
    public wx3 a(@NonNull String str) {
        return this.c.get(str);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0687s
    public boolean a() {
        return this.a;
    }
}
