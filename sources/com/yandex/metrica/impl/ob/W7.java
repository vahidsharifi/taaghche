package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.yandex.metrica.impl.ac.NativeCrashesHelper;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class W7 implements S7 {
    @Override // com.yandex.metrica.impl.ob.S7
    @NonNull
    public String a() {
        return "YandexMetricaNativeCrashes";
    }

    @Override // com.yandex.metrica.impl.ob.S7
    public void a(@Nullable String str) {
    }

    @Override // com.yandex.metrica.impl.ob.S7
    @WorkerThread
    public void a(@NonNull String str, @NonNull String str2, @Nullable String str3) {
        NativeCrashesHelper.setUpNativeUncaughtExceptionHandler(str2);
    }

    @Override // com.yandex.metrica.impl.ob.S7
    public void b() {
        NativeCrashesHelper.cancelSetUpNativeUncaughtExceptionHandler();
    }

    @Override // com.yandex.metrica.impl.ob.S7
    @NonNull
    public String c() {
        return "YandexMetricaNativeModule";
    }

    @Override // com.yandex.metrica.impl.ob.S7
    public void a(boolean z) {
        NativeCrashesHelper.logsEnabled(z);
    }
}
