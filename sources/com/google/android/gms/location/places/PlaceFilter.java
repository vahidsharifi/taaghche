package com.google.android.gms.location.places;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Collection;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "PlaceFilterCreator")
@SafeParcelable.Reserved({1000, 2, 5})
@Deprecated
public final class PlaceFilter extends com.google.android.gms.location.places.zzb {
    public static final Parcelable.Creator<PlaceFilter> CREATOR = new zzi();

    @Nullable
    @SafeParcelable.Field(id = 1)
    public final List<Integer> a;

    @SafeParcelable.Field(id = 3)
    public final boolean b;

    @Nullable
    @SafeParcelable.Field(id = 4)
    public final List<zzp> c;

    @Nullable
    @SafeParcelable.Field(id = 6)
    public final List<String> d;

    @NonNull
    public final Set<Integer> e;

    @NonNull
    public final Set<zzp> f;

    @NonNull
    public final Set<String> g;

    @ShowFirstParty
    @Deprecated
    public static final class zzb {
    }

    static {
        new PlaceFilter();
    }

    public PlaceFilter() {
        this(false, null);
    }

    @ShowFirstParty
    @Deprecated
    public static PlaceFilter zzc() {
        return new PlaceFilter(null, false, null, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlaceFilter)) {
            return false;
        }
        PlaceFilter placeFilter = (PlaceFilter) obj;
        return this.e.equals(placeFilter.e) && this.b == placeFilter.b && this.f.equals(placeFilter.f) && this.g.equals(placeFilter.g);
    }

    @Override // com.google.android.gms.location.places.zzb
    public final Set<String> getPlaceIds() {
        return this.g;
    }

    public final int hashCode() {
        return Objects.hashCode(this.e, Boolean.valueOf(this.b), this.f, this.g);
    }

    @Override // com.google.android.gms.location.places.zzb
    public final boolean isRestrictedToPlacesOpenNow() {
        return this.b;
    }

    public final String toString() {
        Objects.ToStringHelper stringHelper = Objects.toStringHelper(this);
        if (!this.e.isEmpty()) {
            stringHelper.add("types", this.e);
        }
        stringHelper.add("requireOpenNow", Boolean.valueOf(this.b));
        if (!this.g.isEmpty()) {
            stringHelper.add("placeIds", this.g);
        }
        if (!this.f.isEmpty()) {
            stringHelper.add("requestedUserDataTypes", this.f);
        }
        return stringHelper.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeIntegerList(parcel, 1, this.a, false);
        SafeParcelWriter.writeBoolean(parcel, 3, this.b);
        SafeParcelWriter.writeTypedList(parcel, 4, this.c, false);
        SafeParcelWriter.writeStringList(parcel, 6, this.d, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    public PlaceFilter(boolean z, @Nullable Collection<String> collection) {
        this(com.google.android.gms.location.places.zzb.a(null), z, com.google.android.gms.location.places.zzb.a(collection), com.google.android.gms.location.places.zzb.a(null));
    }

    @SafeParcelable.Constructor
    public PlaceFilter(@Nullable @SafeParcelable.Param(id = 1) List<Integer> list, @SafeParcelable.Param(id = 3) boolean z, @Nullable @SafeParcelable.Param(id = 6) List<String> list2, @Nullable @SafeParcelable.Param(id = 4) List<zzp> list3) {
        this.a = list;
        this.b = z;
        this.c = list3;
        this.d = list2;
        this.e = com.google.android.gms.location.places.zzb.Z(list);
        this.f = com.google.android.gms.location.places.zzb.Z(list3);
        this.g = com.google.android.gms.location.places.zzb.Z(list2);
    }
}
