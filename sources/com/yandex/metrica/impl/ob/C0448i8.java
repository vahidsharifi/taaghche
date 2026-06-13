package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.yandex.metrica.impl.ac.CrashpadHelper;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.i8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@RequiresApi(api = 21)
public class C0448i8 implements S7 {

    @NonNull
    private final Context a;

    @NonNull
    private final U3 b;

    @NonNull
    private C0398g8 c;

    @NonNull
    private final Xm<Bundle> d;

    @NonNull
    private final C0547m8 e;

    @NonNull
    private final C0647q8 f;

    @NonNull
    private final Ym<Void, String> g;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.i8$a */
    public class a implements Xm<Bundle> {
        @Override // com.yandex.metrica.impl.ob.Xm
        public void b(Bundle bundle) {
            CrashpadHelper.setUpNativeUncaughtExceptionHandler(bundle);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.i8$b */
    public class b implements Ym<Void, String> {
        @Override // com.yandex.metrica.impl.ob.Ym
        public String a(Void r1) {
            return CrashpadHelper.getLibraryVersion();
        }
    }

    public C0448i8(@NonNull Context context, @NonNull U3 u3) {
        this(context, u3, new L0(), new a());
    }

    @Override // com.yandex.metrica.impl.ob.S7
    @NonNull
    public String a() {
        return "appmetrica_native_crashes";
    }

    @Override // com.yandex.metrica.impl.ob.S7
    @WorkerThread
    public void a(@NonNull String str, @NonNull String str2, @Nullable String str3) {
        C0497k8 c0497k8B = this.c.b();
        if (c0497k8B != null) {
            if (TextUtils.isEmpty(c0497k8B.a) && c0497k8B.d == null) {
                return;
            }
            this.f.a(str3);
            String strEncodeToString = null;
            this.f.b(this.g.a(null));
            Xm<Bundle> xm = this.d;
            String strA = this.f.a();
            Bundle bundle = new Bundle();
            C0547m8 c0547m8 = this.e;
            U3 u3 = this.b;
            c0547m8.getClass();
            try {
                strEncodeToString = Base64.encodeToString(new JSONObject().put("arg_cd", new JSONObject().put("arg_ak", str).put("arg_pn", u3.f()).put("arg_pd", u3.g()).put("arg_ps", u3.h()).put("arg_rt", "main")).toString().getBytes(), 0);
            } catch (Throwable unused) {
            }
            bundle.putString("arg_cd", strEncodeToString);
            bundle.putString("arg_rc", strA);
            bundle.putString("arg_dd", str2);
            bundle.putString("arg_hp", c0497k8B.a);
            bundle.putBoolean("arg_i64", c0497k8B.b);
            bundle.putBoolean("arg_ul", c0497k8B.c);
            bundle.putString("arg_sn", this.a.getPackageName() + "-crashpad_new_crash_socket");
            if (c0497k8B.d == null) {
                bundle.putBoolean("arg_ap", false);
            } else {
                bundle.putBoolean("arg_ap", true);
                c0497k8B.d.getClass();
                bundle.putString("arg_mc", "com.yandex.metrica.impl.ac.HandlerRunner");
                bundle.putString("arg_akp", c0497k8B.d.a);
                bundle.putString("arg_lp", c0497k8B.d.b);
                bundle.putString("arg_dp", c0497k8B.d.c);
            }
            xm.b(bundle);
        }
    }

    @Override // com.yandex.metrica.impl.ob.S7
    public void b() {
        CrashpadHelper.cancelSetUpNativeUncaughtExceptionHandler();
    }

    @Override // com.yandex.metrica.impl.ob.S7
    @NonNull
    public String c() {
        return "appmetrica-native";
    }

    private C0448i8(@NonNull Context context, @NonNull U3 u3, @NonNull L0 l0, @NonNull Xm<Bundle> xm) {
        this(context, u3, new C0398g8(context, l0, Y.g().d().b()), xm, new C0547m8(), new C0647q8(), new b());
    }

    @VisibleForTesting
    public C0448i8(@NonNull Context context, @NonNull U3 u3, @NonNull C0398g8 c0398g8, @NonNull Xm<Bundle> xm, @NonNull C0547m8 c0547m8, @NonNull C0647q8 c0647q8, @NonNull Ym<Void, String> ym) {
        this.a = context;
        this.b = u3;
        this.c = c0398g8;
        this.d = xm;
        this.e = c0547m8;
        this.f = c0647q8;
        this.g = ym;
    }

    @Override // com.yandex.metrica.impl.ob.S7
    public void a(boolean z) {
        CrashpadHelper.logsEnabled(z);
    }

    @Override // com.yandex.metrica.impl.ob.S7
    public void a(@Nullable String str) {
        this.f.a(str);
        CrashpadHelper.updateRuntimeConfig(this.f.a());
    }
}
