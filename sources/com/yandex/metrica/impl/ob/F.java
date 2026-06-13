package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.location.LocationManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class F {

    @Nullable
    private final LocationManager a;

    public F(@NonNull Context context) {
        this((LocationManager) context.getSystemService(FirebaseAnalytics.Param.LOCATION));
    }

    @NonNull
    public List<String> a() {
        List<String> providers;
        LocationManager locationManager = this.a;
        List<String> listEmptyList = Collections.emptyList();
        if (locationManager != null) {
            try {
                providers = locationManager.getProviders(true);
            } catch (Throwable unused) {
                providers = null;
            }
        } else {
            providers = null;
        }
        return providers == null ? listEmptyList : providers;
    }

    @VisibleForTesting
    public F(@Nullable LocationManager locationManager) {
        this.a = locationManager;
    }
}
