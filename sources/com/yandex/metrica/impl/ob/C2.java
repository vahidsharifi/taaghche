package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.os.ResultReceiver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.CounterConfiguration;

/* JADX INFO: loaded from: classes2.dex */
public class C2 {

    @NonNull
    private final String a;

    @NonNull
    private final Context b;

    @Nullable
    private final CounterConfiguration.b c;

    @NonNull
    private final E2 d;

    public C2(@NonNull String str, @NonNull Context context, @NonNull CounterConfiguration.b bVar, @NonNull E2 e2) {
        this.a = str;
        this.b = context;
        int iOrdinal = bVar.ordinal();
        if (iOrdinal == 0) {
            this.c = CounterConfiguration.b.SELF_DIAGNOSTIC_MAIN;
        } else if (iOrdinal != 1) {
            this.c = null;
        } else {
            this.c = CounterConfiguration.b.SELF_DIAGNOSTIC_MANUAL;
        }
        this.d = e2;
    }

    public void a(@NonNull C0489k0 c0489k0) {
        if (this.c != null) {
            try {
                String str = this.a;
                CounterConfiguration counterConfiguration = new CounterConfiguration();
                synchronized (counterConfiguration) {
                    synchronized (counterConfiguration) {
                        counterConfiguration.a.put("CFG_API_KEY", str);
                    }
                    counterConfiguration.d(this.c);
                    this.d.a(c0489k0.b(new C0491k2(new U3(this.b, (ResultReceiver) null), counterConfiguration, null).c()));
                }
                counterConfiguration.d(this.c);
                this.d.a(c0489k0.b(new C0491k2(new U3(this.b, (ResultReceiver) null), counterConfiguration, null).c()));
            } catch (Throwable unused) {
            }
        }
    }
}
