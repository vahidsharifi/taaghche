package com.google.android.gms.location.places.internal;

import android.annotation.SuppressLint;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.location.places.Place;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "PlaceEntityCreator")
@SafeParcelable.Reserved({1000, 2, 3, 12, 13, 16, 18})
public final class PlaceEntity extends AbstractSafeParcelable implements ReflectedParcelable, Place {
    public static final Parcelable.Creator<PlaceEntity> CREATOR = new zzag();

    @SafeParcelable.Field(getter = "getId", id = 1)
    public final String a;

    @SafeParcelable.Field(getter = "getLatLng", id = 4)
    public final LatLng b;

    @SafeParcelable.Field(getter = "getLevelNumber", id = 5)
    public final float c;

    @SafeParcelable.Field(getter = "getViewport", id = 6)
    public final LatLngBounds d;

    @SafeParcelable.Field(getter = "getTimeZoneId", id = 7)
    public final String e;

    @SafeParcelable.Field(getter = "getWebsiteUri", id = 8)
    public final Uri f;

    @SafeParcelable.Field(getter = "isPermanentlyClosed", id = 9)
    public final boolean g;

    @SafeParcelable.Field(getter = "getRating", id = 10)
    public final float h;

    @SafeParcelable.Field(getter = "getPriceLevel", id = 11)
    public final int i;

    @SafeParcelable.Field(getter = "getPlaceTypes", id = 20)
    public final List<Integer> j;

    @SafeParcelable.Field(getter = "getName", id = 19)
    public final String k;

    @SafeParcelable.Field(getter = "getAddress", id = 14)
    public final String l;

    @SafeParcelable.Field(getter = "getPhoneNumber", id = 15)
    public final String m;

    @SafeParcelable.Field(getter = "getAttributionsList", id = 17)
    public final List<String> n;

    @SafeParcelable.Field(getter = "getPlaceOpeningHours", id = 21)
    public final zzal o;

    @SafeParcelable.Field(getter = "getExtendedDetails", id = 22)
    public final zzai p;

    @SafeParcelable.Field(getter = "getAdrAddress", id = 23)
    public final String q;
    public Locale r;

    public static class zzb {
        public String a;
        public String b;
        public LatLng c;
        public float d;
        public LatLngBounds e;
        public Uri f;
        public boolean g;
        public List<Integer> j;
        public String k;
        public String l;
        public List<String> m;
        public zzal n;
        public zzai o;
        public String p;
        public int i = -1;
        public float h = -1.0f;

        public final zzb zzb(String str) {
            this.a = str;
            return this;
        }

        public final zzb zzc(String str) {
            this.b = str;
            return this;
        }

        public final zzb zzd(String str) {
            this.k = str;
            return this;
        }

        public final zzb zze(String str) {
            this.l = str;
            return this;
        }

        public final zzb zzf(String str) {
            this.p = str;
            return this;
        }

        public final PlaceEntity zzj() {
            return new PlaceEntity(this.a, this.j, this.b, this.k, this.l, this.m, this.c, this.d, this.e, null, this.f, this.g, this.h, this.i, this.n, this.o, this.p);
        }

        public final zzb zzb(LatLng latLng) {
            this.c = latLng;
            return this;
        }

        public final zzb zzc(float f) {
            this.h = f;
            return this;
        }

        public final zzb zzd(List<String> list) {
            this.m = list;
            return this;
        }

        public final zzb zzb(float f) {
            this.d = f;
            return this;
        }

        public final zzb zzc(int i) {
            this.i = i;
            return this;
        }

        public final zzb zzb(LatLngBounds latLngBounds) {
            this.e = latLngBounds;
            return this;
        }

        public final zzb zzc(List<Integer> list) {
            this.j = list;
            return this;
        }

        public final zzb zzb(Uri uri) {
            this.f = uri;
            return this;
        }

        public final zzb zzb(boolean z) {
            this.g = z;
            return this;
        }

        public final zzb zzb(zzal zzalVar) {
            this.n = zzalVar;
            return this;
        }

        public final zzb zzb(zzai zzaiVar) {
            this.o = zzaiVar;
            return this;
        }
    }

    @SafeParcelable.Constructor
    public PlaceEntity(@SafeParcelable.Param(id = 1) String str, @SafeParcelable.Param(id = 20) List<Integer> list, @SafeParcelable.Param(id = 19) String str2, @SafeParcelable.Param(id = 14) String str3, @SafeParcelable.Param(id = 15) String str4, @SafeParcelable.Param(id = 17) List<String> list2, @SafeParcelable.Param(id = 4) LatLng latLng, @SafeParcelable.Param(id = 5) float f, @SafeParcelable.Param(id = 6) LatLngBounds latLngBounds, @SafeParcelable.Param(id = 7) String str5, @SafeParcelable.Param(id = 8) Uri uri, @SafeParcelable.Param(id = 9) boolean z, @SafeParcelable.Param(id = 10) float f2, @SafeParcelable.Param(id = 11) int i, @SafeParcelable.Param(id = 21) zzal zzalVar, @SafeParcelable.Param(id = 22) zzai zzaiVar, @SafeParcelable.Param(id = 23) String str6) {
        this.a = str;
        this.j = Collections.unmodifiableList(list);
        this.k = str2;
        this.l = str3;
        this.m = str4;
        this.n = list2 != null ? list2 : Collections.emptyList();
        this.b = latLng;
        this.c = f;
        this.d = latLngBounds;
        this.e = str5 != null ? str5 : "UTC";
        this.f = uri;
        this.g = z;
        this.h = f2;
        this.i = i;
        this.r = null;
        this.o = zzalVar;
        this.p = zzaiVar;
        this.q = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlaceEntity)) {
            return false;
        }
        PlaceEntity placeEntity = (PlaceEntity) obj;
        return this.a.equals(placeEntity.a) && Objects.equal(this.r, placeEntity.r);
    }

    @Override // com.google.android.gms.common.data.Freezable
    public final /* bridge */ /* synthetic */ Place freeze() {
        return this;
    }

    @Override // com.google.android.gms.location.places.Place
    public final /* synthetic */ CharSequence getAddress() {
        return this.l;
    }

    @Override // com.google.android.gms.location.places.Place
    public final CharSequence getAttributions() {
        return zzi.zzc(this.n);
    }

    @Override // com.google.android.gms.location.places.Place
    @VisibleForTesting
    public final String getId() {
        return this.a;
    }

    @Override // com.google.android.gms.location.places.Place
    public final LatLng getLatLng() {
        return this.b;
    }

    @Override // com.google.android.gms.location.places.Place
    public final Locale getLocale() {
        return this.r;
    }

    @Override // com.google.android.gms.location.places.Place
    public final /* synthetic */ CharSequence getName() {
        return this.k;
    }

    @Override // com.google.android.gms.location.places.Place
    public final /* synthetic */ CharSequence getPhoneNumber() {
        return this.m;
    }

    @Override // com.google.android.gms.location.places.Place
    public final List<Integer> getPlaceTypes() {
        return this.j;
    }

    @Override // com.google.android.gms.location.places.Place
    public final int getPriceLevel() {
        return this.i;
    }

    @Override // com.google.android.gms.location.places.Place
    public final float getRating() {
        return this.h;
    }

    @Override // com.google.android.gms.location.places.Place
    public final LatLngBounds getViewport() {
        return this.d;
    }

    @Override // com.google.android.gms.location.places.Place
    public final Uri getWebsiteUri() {
        return this.f;
    }

    public final int hashCode() {
        return Objects.hashCode(this.a, this.r);
    }

    @Override // com.google.android.gms.common.data.Freezable
    public final boolean isDataValid() {
        return true;
    }

    @VisibleForTesting
    public final void setLocale(Locale locale) {
        this.r = locale;
    }

    @SuppressLint({"DefaultLocale"})
    public final String toString() {
        return Objects.toStringHelper(this).add("id", this.a).add("placeTypes", this.j).add("locale", this.r).add("name", this.k).add("address", this.l).add("phoneNumber", this.m).add("latlng", this.b).add("viewport", this.d).add("websiteUri", this.f).add("isPermanentlyClosed", Boolean.valueOf(this.g)).add("priceLevel", Integer.valueOf(this.i)).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, getId(), false);
        SafeParcelWriter.writeParcelable(parcel, 4, getLatLng(), i, false);
        SafeParcelWriter.writeFloat(parcel, 5, this.c);
        SafeParcelWriter.writeParcelable(parcel, 6, getViewport(), i, false);
        SafeParcelWriter.writeString(parcel, 7, this.e, false);
        SafeParcelWriter.writeParcelable(parcel, 8, getWebsiteUri(), i, false);
        SafeParcelWriter.writeBoolean(parcel, 9, this.g);
        SafeParcelWriter.writeFloat(parcel, 10, getRating());
        SafeParcelWriter.writeInt(parcel, 11, getPriceLevel());
        SafeParcelWriter.writeString(parcel, 14, (String) getAddress(), false);
        SafeParcelWriter.writeString(parcel, 15, (String) getPhoneNumber(), false);
        SafeParcelWriter.writeStringList(parcel, 17, this.n, false);
        SafeParcelWriter.writeString(parcel, 19, (String) getName(), false);
        SafeParcelWriter.writeIntegerList(parcel, 20, getPlaceTypes(), false);
        SafeParcelWriter.writeParcelable(parcel, 21, this.o, i, false);
        SafeParcelWriter.writeParcelable(parcel, 22, this.p, i, false);
        SafeParcelWriter.writeString(parcel, 23, this.q, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
