package com.google.android.gms.location.places;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "AddPlaceRequestCreator")
@SafeParcelable.Reserved({1000})
@Deprecated
public class AddPlaceRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<AddPlaceRequest> CREATOR = new zzc();

    @SafeParcelable.Field(getter = "getName", id = 1)
    public final String a;

    @SafeParcelable.Field(getter = "getLatLng", id = 2)
    public final LatLng b;

    @SafeParcelable.Field(getter = "getAddress", id = 3)
    public final String c;

    @SafeParcelable.Field(getter = "getPlaceTypes", id = 4)
    public final List<Integer> d;

    @SafeParcelable.Field(getter = "getPhoneNumber", id = 5)
    public final String e;

    @SafeParcelable.Field(getter = "getWebsiteUri", id = 6)
    public final Uri f;

    @SafeParcelable.Constructor
    public AddPlaceRequest(@SafeParcelable.Param(id = 1) String str, @SafeParcelable.Param(id = 2) LatLng latLng, @SafeParcelable.Param(id = 3) String str2, @SafeParcelable.Param(id = 4) List<Integer> list, @SafeParcelable.Param(id = 5) String str3, @SafeParcelable.Param(id = 6) Uri uri) {
        this.a = Preconditions.checkNotEmpty(str);
        this.b = (LatLng) Preconditions.checkNotNull(latLng);
        this.c = Preconditions.checkNotEmpty(str2);
        this.d = new ArrayList((Collection) Preconditions.checkNotNull(list));
        boolean z = true;
        Preconditions.checkArgument(!r1.isEmpty(), "At least one place type should be provided.");
        if (TextUtils.isEmpty(str3) && uri == null) {
            z = false;
        }
        Preconditions.checkArgument(z, "One of phone number or URI should be provided.");
        this.e = str3;
        this.f = uri;
    }

    public String getAddress() {
        return this.c;
    }

    public LatLng getLatLng() {
        return this.b;
    }

    public String getName() {
        return this.a;
    }

    @Nullable
    public String getPhoneNumber() {
        return this.e;
    }

    public List<Integer> getPlaceTypes() {
        return this.d;
    }

    @Nullable
    public Uri getWebsiteUri() {
        return this.f;
    }

    public String toString() {
        return Objects.toStringHelper(this).add("name", this.a).add("latLng", this.b).add("address", this.c).add("placeTypes", this.d).add("phoneNumer", this.e).add("websiteUri", this.f).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, getName(), false);
        SafeParcelWriter.writeParcelable(parcel, 2, getLatLng(), i, false);
        SafeParcelWriter.writeString(parcel, 3, getAddress(), false);
        SafeParcelWriter.writeIntegerList(parcel, 4, getPlaceTypes(), false);
        SafeParcelWriter.writeString(parcel, 5, getPhoneNumber(), false);
        SafeParcelWriter.writeParcelable(parcel, 6, getWebsiteUri(), i, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    public AddPlaceRequest(String str, LatLng latLng, String str2, List<Integer> list, String str3) {
        this(str, latLng, str2, list, Preconditions.checkNotEmpty(str3), null);
    }

    public AddPlaceRequest(String str, LatLng latLng, String str2, List<Integer> list, Uri uri) {
        this(str, latLng, str2, list, null, (Uri) Preconditions.checkNotNull(uri));
    }
}
