package com.google.android.gms.phenotype;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import defpackage.o12;
import defpackage.p12;
import defpackage.v1;
import defpackage.ze;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "FlagCreator")
@SafeParcelable.Reserved({1})
public final class zzi extends AbstractSafeParcelable implements Comparable<zzi> {
    public static final Parcelable.Creator<zzi> CREATOR = new zzk();

    @SafeParcelable.Field(id = 3)
    public final long a;

    @SafeParcelable.Field(id = 4)
    public final boolean b;

    @SafeParcelable.Field(id = 5)
    public final double c;

    @SafeParcelable.Field(id = 6)
    public final String d;

    @SafeParcelable.Field(id = 7)
    public final byte[] e;

    @SafeParcelable.Field(id = 8)
    public final int f;

    @SafeParcelable.Field(id = 2)
    public final String name;

    @SafeParcelable.Field(id = 9)
    public final int zzah;

    @SafeParcelable.Constructor
    public zzi(@SafeParcelable.Param(id = 2) String str, @SafeParcelable.Param(id = 3) long j, @SafeParcelable.Param(id = 4) boolean z, @SafeParcelable.Param(id = 5) double d, @SafeParcelable.Param(id = 6) String str2, @SafeParcelable.Param(id = 7) byte[] bArr, @SafeParcelable.Param(id = 8) int i, @SafeParcelable.Param(id = 9) int i2) {
        this.name = str;
        this.a = j;
        this.b = z;
        this.c = d;
        this.d = str2;
        this.e = bArr;
        this.f = i;
        this.zzah = i2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(zzi zziVar) {
        zzi zziVar2 = zziVar;
        int iCompareTo = this.name.compareTo(zziVar2.name);
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        int i = this.f;
        int i2 = zziVar2.f;
        int i3 = i < i2 ? -1 : i == i2 ? 0 : 1;
        if (i3 != 0) {
            return i3;
        }
        if (i == 1) {
            long j = this.a;
            long j2 = zziVar2.a;
            if (j < j2) {
                return -1;
            }
            return j == j2 ? 0 : 1;
        }
        if (i == 2) {
            boolean z = this.b;
            if (z == zziVar2.b) {
                return 0;
            }
            return z ? 1 : -1;
        }
        if (i == 3) {
            return Double.compare(this.c, zziVar2.c);
        }
        if (i == 4) {
            String str = this.d;
            String str2 = zziVar2.d;
            if (str == str2) {
                return 0;
            }
            if (str == null) {
                return -1;
            }
            if (str2 == null) {
                return 1;
            }
            return str.compareTo(str2);
        }
        if (i != 5) {
            throw new AssertionError(v1.b(31, "Invalid enum value: ", this.f));
        }
        byte[] bArr = this.e;
        byte[] bArr2 = zziVar2.e;
        if (bArr == bArr2) {
            return 0;
        }
        if (bArr == null) {
            return -1;
        }
        if (bArr2 == null) {
            return 1;
        }
        for (int i4 = 0; i4 < Math.min(this.e.length, zziVar2.e.length); i4++) {
            int i5 = this.e[i4] - zziVar2.e[i4];
            if (i5 != 0) {
                return i5;
            }
        }
        int length = this.e.length;
        int length2 = zziVar2.e.length;
        if (length < length2) {
            return -1;
        }
        return length == length2 ? 0 : 1;
    }

    public final boolean equals(Object obj) {
        int i;
        if (obj instanceof zzi) {
            zzi zziVar = (zzi) obj;
            if (zzn.a(this.name, zziVar.name) && (i = this.f) == zziVar.f && this.zzah == zziVar.zzah) {
                if (i != 1) {
                    if (i == 2) {
                        return this.b == zziVar.b;
                    }
                    if (i == 3) {
                        return this.c == zziVar.c;
                    }
                    if (i == 4) {
                        return zzn.a(this.d, zziVar.d);
                    }
                    if (i == 5) {
                        return Arrays.equals(this.e, zziVar.e);
                    }
                    throw new AssertionError(v1.b(31, "Invalid enum value: ", this.f));
                }
                if (this.a == zziVar.a) {
                    return true;
                }
            }
        }
        return false;
    }

    public final String toString() {
        String strEncodeToString;
        StringBuilder sbA = p12.a("Flag(");
        sbA.append(this.name);
        sbA.append(", ");
        int i = this.f;
        if (i == 1) {
            sbA.append(this.a);
        } else if (i == 2) {
            sbA.append(this.b);
        } else if (i != 3) {
            if (i == 4) {
                sbA.append("'");
                strEncodeToString = this.d;
            } else {
                if (i != 5) {
                    String str = this.name;
                    int i2 = this.f;
                    StringBuilder sb = new StringBuilder(ze.b(str, 27));
                    sb.append("Invalid type: ");
                    sb.append(str);
                    sb.append(", ");
                    sb.append(i2);
                    throw new AssertionError(sb.toString());
                }
                if (this.e == null) {
                    sbA.append("null");
                } else {
                    sbA.append("'");
                    strEncodeToString = Base64.encodeToString(this.e, 3);
                }
            }
            sbA.append(strEncodeToString);
            sbA.append("'");
        } else {
            sbA.append(this.c);
        }
        sbA.append(", ");
        sbA.append(this.f);
        sbA.append(", ");
        return o12.a(sbA, this.zzah, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 2, this.name, false);
        SafeParcelWriter.writeLong(parcel, 3, this.a);
        SafeParcelWriter.writeBoolean(parcel, 4, this.b);
        SafeParcelWriter.writeDouble(parcel, 5, this.c);
        SafeParcelWriter.writeString(parcel, 6, this.d, false);
        SafeParcelWriter.writeByteArray(parcel, 7, this.e, false);
        SafeParcelWriter.writeInt(parcel, 8, this.f);
        SafeParcelWriter.writeInt(parcel, 9, this.zzah);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
