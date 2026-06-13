package com.yandex.metrica.impl.ob;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes2.dex */
public class J6 {

    @NonNull
    private final InterfaceExecutorC0786vn a;

    public static class a implements Runnable {

        @NonNull
        private final P6 a;

        @Nullable
        private final Bundle b;

        @Nullable
        private final O6 c;

        public a(@NonNull P6 p6, @Nullable Bundle bundle, @Nullable O6 o6) {
            this.a = p6;
            this.b = bundle;
            this.c = o6;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.a.a(this.b, this.c);
            } catch (Throwable unused) {
                O6 o6 = this.c;
                if (o6 != null) {
                    o6.a();
                }
            }
        }
    }

    public J6() {
        this(P0.i().s().a());
    }

    public void a(@NonNull P6 p6, @Nullable Bundle bundle) {
        ((C0761un) this.a).execute(new a(p6, bundle, null));
    }

    @VisibleForTesting
    public J6(@NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn) {
        this.a = interfaceExecutorC0786vn;
    }

    public void a(@NonNull P6 p6, @Nullable Bundle bundle, @Nullable O6 o6) {
        ((C0761un) this.a).execute(new a(p6, bundle, o6));
    }

    @NonNull
    public InterfaceExecutorC0786vn a() {
        return this.a;
    }
}
