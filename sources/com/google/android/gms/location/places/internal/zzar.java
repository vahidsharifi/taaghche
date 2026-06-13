package com.google.android.gms.location.places.internal;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.internal.places.zzbk;
import com.google.android.gms.internal.places.zzl;
import com.google.android.gms.location.places.Place;
import com.google.android.gms.location.places.internal.PlaceEntity;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class zzar extends zzaw implements Place {
    public final String d;
    public final zzai e;

    public zzar(DataHolder dataHolder, int i) {
        super(dataHolder, i);
        this.d = e("place_id", "");
        zzai zzaiVar = null;
        if (getPlaceTypes().size() > 0 || (getPhoneNumber() != null && getPhoneNumber().length() > 0) || (!(getWebsiteUri() == null || getWebsiteUri().equals(Uri.EMPTY)) || getRating() >= 0.0f || getPriceLevel() >= 0)) {
            zzaiVar = new zzai(getPlaceTypes(), getPhoneNumber() != null ? getPhoneNumber().toString() : null, getWebsiteUri(), getRating(), getPriceLevel());
        }
        this.e = zzaiVar;
    }

    @Override // com.google.android.gms.common.data.Freezable
    public final Place freeze() {
        PlaceEntity placeEntityZzj = new PlaceEntity.zzb().zzd(getAddress().toString()).zzd(j()).zzb(getId()).zzb((!hasColumn("place_is_permanently_closed") || a("place_is_permanently_closed")) ? false : this.a.getBoolean("place_is_permanently_closed", this.b, this.c)).zzb(getLatLng()).zzb(c("place_level_number", 0.0f)).zzc(getName().toString()).zze(getPhoneNumber().toString()).zzc(getPriceLevel()).zzc(getRating()).zzc(getPlaceTypes()).zzb(getViewport()).zzb(getWebsiteUri()).zzb((zzal) d("place_opening_hours", zzal.CREATOR)).zzb(this.e).zzf(e("place_adr_address", "")).zzj();
        placeEntityZzj.setLocale(getLocale());
        return placeEntityZzj;
    }

    @Override // com.google.android.gms.location.places.Place
    public final CharSequence getAddress() {
        return e("place_address", "");
    }

    @Override // com.google.android.gms.location.places.Place
    public final CharSequence getAttributions() {
        return zzi.zzc(j());
    }

    @Override // com.google.android.gms.location.places.Place
    public final String getId() {
        return this.d;
    }

    @Override // com.google.android.gms.location.places.Place
    public final LatLng getLatLng() {
        return (LatLng) d("place_lat_lng", LatLng.CREATOR);
    }

    @Override // com.google.android.gms.location.places.Place
    public final Locale getLocale() {
        String strE = e("place_locale_language", "");
        if (!TextUtils.isEmpty(strE)) {
            return new Locale(strE, e("place_locale_country", ""));
        }
        String strE2 = e("place_locale", "");
        return !TextUtils.isEmpty(strE2) ? new Locale(strE2) : Locale.getDefault();
    }

    @Override // com.google.android.gms.location.places.Place
    public final CharSequence getName() {
        return e("place_name", "");
    }

    @Override // com.google.android.gms.location.places.Place
    public final CharSequence getPhoneNumber() {
        return e("place_phone_number", "");
    }

    @Override // com.google.android.gms.location.places.Place
    public final List<Integer> getPlaceTypes() {
        return g("place_types", Collections.emptyList());
    }

    @Override // com.google.android.gms.location.places.Place
    public final int getPriceLevel() {
        return i("place_price_level", -1);
    }

    @Override // com.google.android.gms.location.places.Place
    public final float getRating() {
        return c("place_rating", -1.0f);
    }

    @Override // com.google.android.gms.location.places.Place
    public final LatLngBounds getViewport() {
        return (LatLngBounds) d("place_viewport", LatLngBounds.CREATOR);
    }

    @Override // com.google.android.gms.location.places.Place
    public final Uri getWebsiteUri() {
        String strE = e("place_website_uri", null);
        if (strE == null) {
            return null;
        }
        return Uri.parse(strE);
    }

    public final List<String> j() {
        List<String> listEmptyList = Collections.emptyList();
        byte[] bArrH = h("place_attributions");
        if (bArrH == null) {
            return listEmptyList;
        }
        try {
            zzl zzlVarZzb = zzl.zzb(bArrH);
            return zzlVarZzb.zzp() == 0 ? listEmptyList : zzlVarZzb.zzo();
        } catch (zzbk unused) {
            return listEmptyList;
        }
    }
}
