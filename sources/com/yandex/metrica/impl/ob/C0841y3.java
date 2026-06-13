package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.ob.E;
import defpackage.by3;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.y3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0841y3 {

    @Nullable
    private r a;

    @NonNull
    private final Context b;

    @NonNull
    private final Executor c;

    @NonNull
    private final Executor d;

    @NonNull
    private final by3 e;

    @NonNull
    private final InterfaceC0737u f;

    @NonNull
    private final InterfaceC0712t g;

    @NonNull
    private final E h;

    @NonNull
    private final C0816x3 i;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.y3$a */
    public class a implements E.b {
        public a() {
        }

        @Override // com.yandex.metrica.impl.ob.E.b
        public void a(@NonNull E.a aVar) {
            C0841y3.a(C0841y3.this, aVar);
        }
    }

    public C0841y3(@NonNull Context context, @NonNull Executor executor, @NonNull Executor executor2, @NonNull by3 by3Var, @NonNull InterfaceC0737u interfaceC0737u, @NonNull InterfaceC0712t interfaceC0712t, @NonNull E e, @NonNull C0816x3 c0816x3) {
        this.b = context;
        this.c = executor;
        this.d = executor2;
        this.e = by3Var;
        this.f = interfaceC0737u;
        this.g = interfaceC0712t;
        this.h = e;
        this.i = c0816x3;
    }

    public static void a(C0841y3 c0841y3, E.a aVar) {
        c0841y3.getClass();
        if (aVar == E.a.VISIBLE) {
            try {
                r rVar = c0841y3.a;
                if (rVar != null) {
                    rVar.b();
                }
            } catch (Throwable unused) {
            }
        }
    }

    public void a(@NonNull Ti ti, @Nullable Boolean bool) {
        r rVarA;
        Boolean bool2 = Boolean.TRUE;
        if (bool == null) {
            bool = bool2;
        }
        if (bool.booleanValue()) {
            synchronized (this) {
                rVarA = this.i.a(this.b, this.c, this.d, this.e, this.f, this.g);
                this.a = rVarA;
            }
            rVarA.a(ti.c());
            if (this.h.a(new a()) == E.a.VISIBLE) {
                try {
                    r rVar = this.a;
                    if (rVar != null) {
                        rVar.b();
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    public synchronized void a(@NonNull Ti ti) {
        r rVar;
        synchronized (this) {
            rVar = this.a;
        }
        if (rVar != null) {
            rVar.a(ti.c());
        }
    }
}
