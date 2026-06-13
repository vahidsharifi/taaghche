package com.google.android.gms.phenotype;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import defpackage.ui1;
import defpackage.wc0;
import defpackage.ze;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
@SafeParcelable.Class(creator = "ExperimentTokensCreator")
@SafeParcelable.Reserved({1})
public class ExperimentTokens extends AbstractSafeParcelable {

    @KeepForSdk
    public static final Parcelable.Creator<ExperimentTokens> CREATOR = new zzh();

    @SafeParcelable.Field(id = 2)
    public final String a;

    @SafeParcelable.Field(id = 3)
    public final byte[] b;

    @SafeParcelable.Field(id = 4)
    public final byte[][] c;

    @SafeParcelable.Field(id = 5)
    public final byte[][] d;

    @SafeParcelable.Field(id = 6)
    public final byte[][] e;

    @SafeParcelable.Field(id = 7)
    public final byte[][] f;

    @SafeParcelable.Field(id = 8)
    public final int[] g;

    @SafeParcelable.Field(id = 9)
    public final byte[][] h;

    static {
        byte[][] bArr = new byte[0][];
        new ExperimentTokens("", null, bArr, bArr, bArr, bArr, null, null);
    }

    @SafeParcelable.Constructor
    public ExperimentTokens(@SafeParcelable.Param(id = 2) String str, @SafeParcelable.Param(id = 3) byte[] bArr, @SafeParcelable.Param(id = 4) byte[][] bArr2, @SafeParcelable.Param(id = 5) byte[][] bArr3, @SafeParcelable.Param(id = 6) byte[][] bArr4, @SafeParcelable.Param(id = 7) byte[][] bArr5, @SafeParcelable.Param(id = 8) int[] iArr, @SafeParcelable.Param(id = 9) byte[][] bArr6) {
        this.a = str;
        this.b = bArr;
        this.c = bArr2;
        this.d = bArr3;
        this.e = bArr4;
        this.f = bArr5;
        this.g = iArr;
        this.h = bArr6;
    }

    public static List<String> Z(byte[][] bArr) {
        if (bArr == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(bArr.length);
        for (byte[] bArr2 : bArr) {
            arrayList.add(Base64.encodeToString(bArr2, 3));
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static List<Integer> a(int[] iArr) {
        if (iArr == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList.add(Integer.valueOf(i));
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static void b0(StringBuilder sb, String str, byte[][] bArr) {
        String str2;
        sb.append(str);
        sb.append("=");
        if (bArr == null) {
            str2 = "null";
        } else {
            sb.append("(");
            int length = bArr.length;
            boolean z = true;
            int i = 0;
            while (i < length) {
                byte[] bArr2 = bArr[i];
                if (!z) {
                    sb.append(", ");
                }
                sb.append("'");
                sb.append(Base64.encodeToString(bArr2, 3));
                sb.append("'");
                i++;
                z = false;
            }
            str2 = ")";
        }
        sb.append(str2);
    }

    public boolean equals(Object obj) {
        if (obj instanceof ExperimentTokens) {
            ExperimentTokens experimentTokens = (ExperimentTokens) obj;
            if (zzn.a(this.a, experimentTokens.a) && Arrays.equals(this.b, experimentTokens.b) && zzn.a(Z(this.c), Z(experimentTokens.c)) && zzn.a(Z(this.d), Z(experimentTokens.d)) && zzn.a(Z(this.e), Z(experimentTokens.e)) && zzn.a(Z(this.f), Z(experimentTokens.f)) && zzn.a(a(this.g), a(experimentTokens.g)) && zzn.a(Z(this.h), Z(experimentTokens.h))) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        StringBuilder sbB = ui1.b("ExperimentTokens", "(");
        String str = this.a;
        sbB.append(str == null ? "null" : wc0.d(ze.b(str, 2), "'", str, "'"));
        sbB.append(", ");
        byte[] bArr = this.b;
        sbB.append("direct");
        sbB.append("=");
        if (bArr == null) {
            sbB.append("null");
        } else {
            sbB.append("'");
            sbB.append(Base64.encodeToString(bArr, 3));
            sbB.append("'");
        }
        sbB.append(", ");
        b0(sbB, "GAIA", this.c);
        sbB.append(", ");
        b0(sbB, "PSEUDO", this.d);
        sbB.append(", ");
        b0(sbB, "ALWAYS", this.e);
        sbB.append(", ");
        b0(sbB, "OTHER", this.f);
        sbB.append(", ");
        int[] iArr = this.g;
        sbB.append("weak");
        sbB.append("=");
        if (iArr == null) {
            sbB.append("null");
        } else {
            sbB.append("(");
            int length = iArr.length;
            boolean z = true;
            int i = 0;
            while (i < length) {
                int i2 = iArr[i];
                if (!z) {
                    sbB.append(", ");
                }
                sbB.append(i2);
                i++;
                z = false;
            }
            sbB.append(")");
        }
        sbB.append(", ");
        b0(sbB, "directs", this.h);
        sbB.append(")");
        return sbB.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 2, this.a, false);
        SafeParcelWriter.writeByteArray(parcel, 3, this.b, false);
        SafeParcelWriter.writeByteArrayArray(parcel, 4, this.c, false);
        SafeParcelWriter.writeByteArrayArray(parcel, 5, this.d, false);
        SafeParcelWriter.writeByteArrayArray(parcel, 6, this.e, false);
        SafeParcelWriter.writeByteArrayArray(parcel, 7, this.f, false);
        SafeParcelWriter.writeIntArray(parcel, 8, this.g, false);
        SafeParcelWriter.writeByteArrayArray(parcel, 9, this.h, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
