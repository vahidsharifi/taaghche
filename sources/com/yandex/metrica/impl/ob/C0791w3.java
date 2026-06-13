package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.Pa;
import defpackage.wx3;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.w3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0791w3 implements InterfaceC0737u {

    @NonNull
    private final T9 a;

    @NonNull
    private C0666r3 b;

    public C0791w3(@NonNull Context context) {
        this(Pa.b.a(C0666r3.class).a(context));
    }

    public void a(@NonNull List<wx3> list, boolean z) {
        for (wx3 wx3Var : list) {
        }
        C0666r3 c0666r3 = new C0666r3(list, z);
        this.b = c0666r3;
        this.a.a(c0666r3);
    }

    public boolean b() {
        return this.b.b;
    }

    @VisibleForTesting
    public C0791w3(@NonNull T9 t9) {
        this.a = t9;
        this.b = (C0666r3) t9.b();
    }

    @NonNull
    public List<wx3> a() {
        return this.b.a;
    }
}
