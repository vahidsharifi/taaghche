package com.yandex.metrica.impl.ob;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ac.CrashpadServiceHelper;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.b8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@RequiresApi(21)
public class C0271b8 implements M7<String> {

    @NonNull
    private final C0323d8 a;

    @NonNull
    private final Ym<String, Bundle> b;

    @NonNull
    private final Callable<List<Bundle>> c;

    @NonNull
    private final Xm<String> d;

    @NonNull
    private final C0245a8 e;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.b8$a */
    public class a implements Ym<String, Bundle> {
        @Override // com.yandex.metrica.impl.ob.Ym
        public Bundle a(@NonNull String str) {
            return CrashpadServiceHelper.readCrash(str);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.b8$b */
    public class b implements Callable<List<Bundle>> {
        @Override // java.util.concurrent.Callable
        public List<Bundle> call() {
            return CrashpadServiceHelper.readOldCrashes();
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.b8$c */
    public class c implements Xm<String> {
        @Override // com.yandex.metrica.impl.ob.Xm
        public void b(String str) {
            CrashpadServiceHelper.a(str);
        }
    }

    public C0271b8(@NonNull C0323d8 c0323d8) {
        this(c0323d8, new C0245a8(), new a(), new b(), new c());
    }

    @Override // com.yandex.metrica.impl.ob.M7
    public void a(@NonNull String str) {
        Bundle bundleA;
        String str2 = str;
        try {
            bundleA = this.b.a(str2);
        } catch (Throwable unused) {
        }
        Z7 z7A = bundleA != null ? this.e.a(str2, bundleA) : null;
        if (z7A != null) {
            this.a.a2(z7A);
        } else {
            this.d.b(str2);
        }
    }

    @VisibleForTesting
    public C0271b8(@NonNull C0323d8 c0323d8, @NonNull C0245a8 c0245a8, @NonNull Ym<String, Bundle> ym, @NonNull Callable<List<Bundle>> callable, @NonNull Xm<String> xm) {
        this.a = c0323d8;
        this.e = c0245a8;
        this.b = ym;
        this.c = callable;
        this.d = xm;
    }

    @Override // com.yandex.metrica.impl.ob.M7
    public void a() {
        try {
            for (Bundle bundle : this.c.call()) {
                String string = bundle.getString("arg_ui");
                if (!TextUtils.isEmpty(string)) {
                    Z7 z7A = this.e.a(string, bundle);
                    if (z7A != null) {
                        this.a.b2(z7A);
                    } else {
                        this.d.b(string);
                    }
                }
            }
        } catch (Exception unused) {
        }
    }
}
