package com.google.android.gms.maps.internal;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbz {
    @Nullable
    public static <T extends Parcelable> T zza(@Nullable Bundle bundle, String str) {
        ClassLoader classLoader = (ClassLoader) Preconditions.checkNotNull(zzbz.class.getClassLoader());
        bundle.setClassLoader(classLoader);
        Bundle bundle2 = bundle.getBundle("map_state");
        if (bundle2 == null) {
            return null;
        }
        bundle2.setClassLoader(classLoader);
        return (T) bundle2.getParcelable(str);
    }

    public static void zzb(@Nullable Bundle bundle, @Nullable Bundle bundle2) {
        if (bundle == null || bundle2 == null) {
            return;
        }
        Parcelable parcelableZza = zza(bundle, "MapOptions");
        if (parcelableZza != null) {
            zzc(bundle2, "MapOptions", parcelableZza);
        }
        Parcelable parcelableZza2 = zza(bundle, "StreetViewPanoramaOptions");
        if (parcelableZza2 != null) {
            zzc(bundle2, "StreetViewPanoramaOptions", parcelableZza2);
        }
        Parcelable parcelableZza3 = zza(bundle, "camera");
        if (parcelableZza3 != null) {
            zzc(bundle2, "camera", parcelableZza3);
        }
        if (bundle.containsKey("position")) {
            bundle2.putString("position", bundle.getString("position"));
        }
        if (bundle.containsKey("com.google.android.wearable.compat.extra.LOWBIT_AMBIENT")) {
            bundle2.putBoolean("com.google.android.wearable.compat.extra.LOWBIT_AMBIENT", bundle.getBoolean("com.google.android.wearable.compat.extra.LOWBIT_AMBIENT", false));
        }
    }

    public static void zzc(Bundle bundle, String str, @Nullable Parcelable parcelable) {
        ClassLoader classLoader = (ClassLoader) Preconditions.checkNotNull(zzbz.class.getClassLoader());
        bundle.setClassLoader(classLoader);
        Bundle bundle2 = bundle.getBundle("map_state");
        if (bundle2 == null) {
            bundle2 = new Bundle();
        }
        bundle2.setClassLoader(classLoader);
        bundle2.putParcelable(str, parcelable);
        bundle.putBundle("map_state", bundle2);
    }
}
