package com.google.android.gms.location.places.internal;

import android.os.Parcelable;
import android.text.style.CharacterStyle;
import androidx.annotation.Nullable;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.location.places.AutocompletePrediction;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzd extends zzaw implements AutocompletePrediction {
    public zzd(DataHolder dataHolder, int i) {
        super(dataHolder, i);
    }

    @Override // com.google.android.gms.common.data.Freezable
    public final AutocompletePrediction freeze() {
        String placeId = getPlaceId();
        List<Integer> placeTypes = getPlaceTypes();
        int i = i("ap_personalization_type", 6);
        String strE = e("ap_description", "");
        Parcelable.Creator<zzb> creator = zzb.CREATOR;
        return new zzc(placeId, placeTypes, i, (String) Preconditions.checkNotNull(strE), f("ap_matched_subscriptions", creator, Collections.emptyList()), e("ap_primary_text", ""), f("ap_primary_text_matched", creator, Collections.emptyList()), e("ap_secondary_text", ""), f("ap_secondary_text_matched", creator, Collections.emptyList()));
    }

    @Override // com.google.android.gms.location.places.AutocompletePrediction
    public final CharSequence getFullText(@Nullable CharacterStyle characterStyle) {
        return zzi.zzb(e("ap_description", ""), f("ap_matched_subscriptions", zzb.CREATOR, Collections.emptyList()), characterStyle);
    }

    @Override // com.google.android.gms.location.places.AutocompletePrediction
    public final String getPlaceId() {
        return e("ap_place_id", null);
    }

    @Override // com.google.android.gms.location.places.AutocompletePrediction
    public final List<Integer> getPlaceTypes() {
        return g("ap_place_types", Collections.emptyList());
    }

    @Override // com.google.android.gms.location.places.AutocompletePrediction
    public final CharSequence getPrimaryText(@Nullable CharacterStyle characterStyle) {
        return zzi.zzb(e("ap_primary_text", ""), f("ap_primary_text_matched", zzb.CREATOR, Collections.emptyList()), characterStyle);
    }

    @Override // com.google.android.gms.location.places.AutocompletePrediction
    public final CharSequence getSecondaryText(@Nullable CharacterStyle characterStyle) {
        return zzi.zzb(e("ap_secondary_text", ""), f("ap_secondary_text_matched", zzb.CREATOR, Collections.emptyList()), characterStyle);
    }
}
