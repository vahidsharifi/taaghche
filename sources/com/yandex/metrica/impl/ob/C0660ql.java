package com.yandex.metrica.impl.ob;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.C0412gm;
import defpackage.cy3;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ql, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C0660ql implements InterfaceC0387fm {

    @NonNull
    private final cy3 a;

    @NonNull
    private final C0412gm.a b;

    @NonNull
    private final InterfaceC0561mm c;

    @NonNull
    private final C0536lm d;

    public C0660ql(@NonNull Xm<Activity> xm, @NonNull InterfaceC0561mm interfaceC0561mm) {
        this(new C0412gm.a(), xm, interfaceC0561mm, new C0460il(), new C0536lm());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0387fm
    public void a(@NonNull Activity activity, long j) {
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0387fm
    public void a(@NonNull Activity activity, boolean z) {
        if (z) {
            return;
        }
        try {
            this.a.subscribe(activity);
        } catch (Throwable unused) {
        }
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0337dm
    public boolean a(@NonNull Ll ll) {
        return false;
    }

    @VisibleForTesting
    public C0660ql(@NonNull C0412gm.a aVar, @NonNull Xm<Activity> xm, @NonNull InterfaceC0561mm interfaceC0561mm, @NonNull C0460il c0460il, @NonNull C0536lm c0536lm) {
        this.b = aVar;
        this.c = interfaceC0561mm;
        this.a = c0460il.a(xm);
        this.d = c0536lm;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0337dm
    public void a(long j, @NonNull Activity activity, @NonNull Jl jl, @NonNull List<Zl> list, @NonNull Ll ll, @NonNull C0386fl c0386fl) {
        Nl nl;
        Nl nl2;
        if (ll.b && (nl2 = ll.f) != null) {
            this.c.b(this.d.a(activity, jl, nl2, c0386fl.b(), j));
        }
        if (!ll.d || (nl = ll.h) == null) {
            return;
        }
        this.c.a(this.d.a(activity, jl, nl, c0386fl.d(), j));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0337dm
    public void a(@NonNull Throwable th, @NonNull C0362em c0362em) {
        this.b.getClass();
        new C0412gm(c0362em, Rh.a()).a("ui_parsing", th);
    }

    public void a(@NonNull Activity activity) {
        try {
            this.a.unsubscribe(activity);
        } catch (Throwable unused) {
        }
    }
}
