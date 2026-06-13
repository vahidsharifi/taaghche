package com.yandex.metrica.impl.ob;

import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.DeferredDeeplinkListener;
import com.yandex.metrica.DeferredDeeplinkParametersListener;

/* JADX INFO: loaded from: classes2.dex */
public class Gg implements Hg {
    private final boolean a;

    @NonNull
    private final C0566n2 b;

    @NonNull
    private final I9 c;

    @NonNull
    private final C0838y0 d;

    @NonNull
    private final C0342e2 e;

    @NonNull
    private final Handler f;

    public Gg(C0566n2 c0566n2, I9 i9, @NonNull Handler handler) {
        this(c0566n2, i9, handler, i9.w());
    }

    public void a() {
        if (this.a) {
            return;
        }
        this.b.a(new Jg(this.f, this));
    }

    private Gg(@NonNull C0566n2 c0566n2, @NonNull I9 i9, @NonNull Handler handler, boolean z) {
        this(c0566n2, i9, handler, z, new C0838y0(z), new C0342e2());
    }

    @Override // com.yandex.metrica.impl.ob.Hg
    public void a(@Nullable Ig ig) {
        String str = ig == null ? null : ig.a;
        if (!this.a) {
            synchronized (this) {
                this.d.a(this.e.a(str));
            }
        }
    }

    @VisibleForTesting
    public Gg(@NonNull C0566n2 c0566n2, I9 i9, @NonNull Handler handler, boolean z, @NonNull C0838y0 c0838y0, @NonNull C0342e2 c0342e2) {
        this.b = c0566n2;
        this.c = i9;
        this.a = z;
        this.d = c0838y0;
        this.e = c0342e2;
        this.f = handler;
    }

    public synchronized void a(@NonNull DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
        try {
            this.d.a(deferredDeeplinkParametersListener);
        } finally {
            this.c.y();
        }
    }

    public synchronized void a(@NonNull DeferredDeeplinkListener deferredDeeplinkListener) {
        try {
            this.d.a(deferredDeeplinkListener);
        } finally {
            this.c.y();
        }
    }
}
