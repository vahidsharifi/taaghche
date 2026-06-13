package com.google.android.gms.internal.clearcut;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.clearcut.zzge;
import defpackage.o12;
import defpackage.s31;
import defpackage.v1;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "PlayLoggerContextCreator")
@SafeParcelable.Reserved({1})
public final class zzr extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzr> CREATOR = new zzs();

    @SafeParcelable.Field(id = 2)
    public final String a;

    @SafeParcelable.Field(id = 3)
    public final int b;

    @SafeParcelable.Field(id = 5)
    public final String c;

    @SafeParcelable.Field(id = 6)
    public final String d;

    @SafeParcelable.Field(defaultValue = "true", id = 7)
    public final boolean e;

    @SafeParcelable.Field(id = 9)
    public final boolean f;

    @SafeParcelable.Field(id = 10)
    public final int g;

    @SafeParcelable.Field(id = 8)
    public final String zzj;

    @SafeParcelable.Field(id = 4)
    public final int zzk;

    public zzr(String str, int i, int i2, String str2, String str3, String str4, boolean z, zzge.zzv.zzb zzbVar) {
        this.a = (String) Preconditions.checkNotNull(str);
        this.b = i;
        this.zzk = i2;
        this.zzj = str2;
        this.c = str3;
        this.d = str4;
        this.e = !z;
        this.f = z;
        this.g = zzbVar.zzc();
    }

    @SafeParcelable.Constructor
    public zzr(@SafeParcelable.Param(id = 2) String str, @SafeParcelable.Param(id = 3) int i, @SafeParcelable.Param(id = 4) int i2, @SafeParcelable.Param(id = 5) String str2, @SafeParcelable.Param(id = 6) String str3, @SafeParcelable.Param(id = 7) boolean z, @SafeParcelable.Param(id = 8) String str4, @SafeParcelable.Param(id = 9) boolean z2, @SafeParcelable.Param(id = 10) int i3) {
        this.a = str;
        this.b = i;
        this.zzk = i2;
        this.c = str2;
        this.d = str3;
        this.e = z;
        this.zzj = str4;
        this.f = z2;
        this.g = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzr) {
            zzr zzrVar = (zzr) obj;
            if (Objects.equal(this.a, zzrVar.a) && this.b == zzrVar.b && this.zzk == zzrVar.zzk && Objects.equal(this.zzj, zzrVar.zzj) && Objects.equal(this.c, zzrVar.c) && Objects.equal(this.d, zzrVar.d) && this.e == zzrVar.e && this.f == zzrVar.f && this.g == zzrVar.g) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.a, Integer.valueOf(this.b), Integer.valueOf(this.zzk), this.zzj, this.c, this.d, Boolean.valueOf(this.e), Boolean.valueOf(this.f), Integer.valueOf(this.g));
    }

    public final String toString() {
        StringBuilder sbE = v1.e("PlayLoggerContext[", "package=");
        s31.b(sbE, this.a, ',', "packageVersionCode=");
        sbE.append(this.b);
        sbE.append(',');
        sbE.append("logSource=");
        sbE.append(this.zzk);
        sbE.append(',');
        sbE.append("logSourceName=");
        s31.b(sbE, this.zzj, ',', "uploadAccount=");
        s31.b(sbE, this.c, ',', "loggingId=");
        s31.b(sbE, this.d, ',', "logAndroidId=");
        sbE.append(this.e);
        sbE.append(',');
        sbE.append("isAnonymous=");
        sbE.append(this.f);
        sbE.append(',');
        sbE.append("qosTier=");
        return o12.a(sbE, this.g, "]");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 2, this.a, false);
        SafeParcelWriter.writeInt(parcel, 3, this.b);
        SafeParcelWriter.writeInt(parcel, 4, this.zzk);
        SafeParcelWriter.writeString(parcel, 5, this.c, false);
        SafeParcelWriter.writeString(parcel, 6, this.d, false);
        SafeParcelWriter.writeBoolean(parcel, 7, this.e);
        SafeParcelWriter.writeString(parcel, 8, this.zzj, false);
        SafeParcelWriter.writeBoolean(parcel, 9, this.f);
        SafeParcelWriter.writeInt(parcel, 10, this.g);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
