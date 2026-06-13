package com.google.android.gms.location.places;

import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.Objects;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class PlacesOptions implements Api.ApiOptions.Optional {

    @Nullable
    public final String zzas = null;

    @Nullable
    public final String zzat = null;
    public final int zzau = 0;

    @Nullable
    public final String zzav = null;

    public static class Builder {
        public PlacesOptions build() {
            return new PlacesOptions();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof PlacesOptions) && Objects.equal(null, null) && Objects.equal(null, null) && Objects.equal(0, 0) && Objects.equal(null, null) && Objects.equal(null, null);
    }

    public final int hashCode() {
        return Objects.hashCode(null, null, 0, null, null);
    }
}
