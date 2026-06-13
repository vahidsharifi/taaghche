package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import defpackage.az3;
import defpackage.bz3;
import defpackage.dz3;
import defpackage.fz3;
import defpackage.ny3;
import defpackage.qy3;
import defpackage.ry3;
import defpackage.ty3;
import defpackage.wy3;
import defpackage.zy3;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class Ah {
    private final L0 a;

    public class a implements az3 {
        public a() {
        }

        @Nullable
        public File getCrashesDirectory(@NonNull Context context) {
            return Ah.this.a.a(context, "appmetrica_rtm_crashes");
        }

        @Nullable
        public File getCrashesTriggerDirectory(@NonNull Context context) {
            return Ah.this.a.a(context, "appmetrica_rtm_crashes_triggers");
        }
    }

    public class b implements bz3 {
        public b(Ah ah) {
        }

        @Nullable
        public String getDeviceType(@NonNull Context context) {
            ry3 ry3VarA = P0.i().p().a().a();
            if (ry3VarA == null) {
                return null;
            }
            return ry3VarA.a;
        }

        @Nullable
        public String getVersion(@NonNull Context context) {
            return U2.a(context, context.getPackageName());
        }
    }

    public class c implements az3 {
        public c() {
        }

        @Nullable
        public File getCrashesDirectory(@NonNull Context context) {
            return Ah.this.a.a(context, "appmetrica_rtm_crashes");
        }

        @Nullable
        public File getCrashesTriggerDirectory(@NonNull Context context) {
            return Ah.this.a.a(context, "appmetrica_rtm_crashes_triggers");
        }
    }

    public Ah() {
        this(new L0());
    }

    @NonNull
    public ty3 b(@NonNull Context context) {
        fz3 fz3Var;
        if (B2.a("com.yandex.metrica.rtm.client.ExceptionProcessor")) {
            try {
                fz3Var = new fz3(new a(), context, P0.i().s().g(), new b(this));
            } catch (Throwable unused) {
                fz3Var = null;
            }
        } else {
            fz3Var = null;
        }
        return fz3Var == null ? new C0830xh() : fz3Var;
    }

    @VisibleForTesting
    public Ah(@NonNull L0 l0) {
        this.a = l0;
    }

    @NonNull
    public qy3 a(@NonNull Context context) {
        zy3 zy3Var;
        if (B2.a("com.yandex.metrica.rtm.client.ExceptionProcessor")) {
            try {
                zy3Var = new zy3(new c(), context);
            } catch (Throwable unused) {
                zy3Var = null;
            }
        } else {
            zy3Var = null;
        }
        return zy3Var == null ? new C0805wh() : zy3Var;
    }

    @NonNull
    public ny3 a(@NonNull dz3 dz3Var, @NonNull String str, boolean z) {
        wy3 wy3Var;
        if (B2.a("com.yandex.metrica.rtm.client.ExceptionProcessor")) {
            try {
                wy3Var = new wy3(dz3Var, str, z);
            } catch (Throwable unused) {
                wy3Var = null;
            }
        } else {
            wy3Var = null;
        }
        return wy3Var == null ? new C0780vh() : wy3Var;
    }
}
