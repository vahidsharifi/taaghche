package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.C0580ng;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ka, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0499ka implements InterfaceC0425ha {

    @NonNull
    private final C0474ja a;

    public C0499ka() {
        this(new C0474ja());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public Object a(@NonNull Object obj) {
        C0580ng.f fVar = (C0580ng.f) obj;
        return new C0248ab(a(fVar.b), a(fVar.c), a(fVar.d));
    }

    @VisibleForTesting
    public C0499ka(@NonNull C0474ja c0474ja) {
        this.a = c0474ja;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0580ng.f b(@NonNull C0248ab c0248ab) {
        C0580ng.f fVar = new C0580ng.f();
        fVar.b = a(c0248ab.a);
        fVar.c = a(c0248ab.b);
        fVar.d = a(c0248ab.c);
        return fVar;
    }

    @NonNull
    public C0248ab a(@NonNull C0580ng.f fVar) {
        return new C0248ab(a(fVar.b), a(fVar.c), a(fVar.d));
    }

    @Nullable
    private C0580ng.e a(@Nullable Za za) {
        if (za == null) {
            return null;
        }
        this.a.getClass();
        C0580ng.e eVar = new C0580ng.e();
        eVar.b = za.a;
        eVar.c = za.b;
        return eVar;
    }

    @Nullable
    private Za a(@Nullable C0580ng.e eVar) {
        if (eVar == null) {
            return null;
        }
        return this.a.a(eVar);
    }
}
