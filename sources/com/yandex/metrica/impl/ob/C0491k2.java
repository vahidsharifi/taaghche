package com.yandex.metrica.impl.ob;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.CounterConfiguration;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.k2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0491k2 extends T3 {
    public H0 c;
    public Se d;
    private boolean e;

    @Nullable
    private final String f;

    public C0491k2(@NonNull U3 u3, @NonNull CounterConfiguration counterConfiguration) {
        this(u3, counterConfiguration, null);
    }

    public void a(On on) {
        this.c = new H0(on);
    }

    public Bundle c() {
        Bundle bundle = new Bundle();
        CounterConfiguration counterConfigurationB = b();
        synchronized (counterConfigurationB) {
            bundle.putParcelable("COUNTER_CFG_OBJ", counterConfigurationB);
        }
        U3 u3A = a();
        synchronized (u3A) {
            bundle.putParcelable("PROCESS_CFG_OBJ", u3A);
        }
        return bundle;
    }

    @Nullable
    public String d() {
        return this.c.a();
    }

    @Nullable
    public String e() {
        return this.f;
    }

    public boolean f() {
        return this.e;
    }

    public void g() {
        this.e = true;
    }

    public void h() {
        this.e = false;
    }

    public C0491k2(@NonNull U3 u3, @NonNull CounterConfiguration counterConfiguration, @Nullable String str) {
        super(u3, counterConfiguration);
        this.e = true;
        this.f = str;
    }

    public void a(Ni ni) {
        if (ni != null) {
            CounterConfiguration counterConfigurationB = b();
            String strE = ((Li) ni).e();
            synchronized (counterConfigurationB) {
                counterConfigurationB.a.put("CFG_UUID", strE);
            }
        }
    }

    public void a(Se se) {
        this.d = se;
    }
}
