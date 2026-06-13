package com.yandex.metrica.impl.ob;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import defpackage.p12;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.em, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0362em implements Parcelable {
    public static final Parcelable.Creator<C0362em> CREATOR = new a();
    public final int a;
    public final int b;
    public final int c;
    public final long d;
    public final boolean e;
    public final boolean f;
    public final boolean g;

    @NonNull
    public final List<C0437hm> h;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.em$a */
    public class a implements Parcelable.Creator<C0362em> {
        @Override // android.os.Parcelable.Creator
        public C0362em createFromParcel(Parcel parcel) {
            return new C0362em(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public C0362em[] newArray(int i) {
            return new C0362em[i];
        }
    }

    public C0362em(int i, int i2, int i3, long j, boolean z, boolean z2, boolean z3, @NonNull List<C0437hm> list) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = j;
        this.e = z;
        this.f = z2;
        this.g = z3;
        this.h = list;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0362em.class != obj.getClass()) {
            return false;
        }
        C0362em c0362em = (C0362em) obj;
        if (this.a == c0362em.a && this.b == c0362em.b && this.c == c0362em.c && this.d == c0362em.d && this.e == c0362em.e && this.f == c0362em.f && this.g == c0362em.g) {
            return this.h.equals(c0362em.h);
        }
        return false;
    }

    public int hashCode() {
        int i = ((((this.a * 31) + this.b) * 31) + this.c) * 31;
        long j = this.d;
        return this.h.hashCode() + ((((((((i + ((int) (j ^ (j >>> 32)))) * 31) + (this.e ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31);
    }

    public String toString() {
        StringBuilder sbA = p12.a("UiParsingConfig{tooLongTextBound=");
        sbA.append(this.a);
        sbA.append(", truncatedTextBound=");
        sbA.append(this.b);
        sbA.append(", maxVisitedChildrenInLevel=");
        sbA.append(this.c);
        sbA.append(", afterCreateTimeout=");
        sbA.append(this.d);
        sbA.append(", relativeTextSizeCalculation=");
        sbA.append(this.e);
        sbA.append(", errorReporting=");
        sbA.append(this.f);
        sbA.append(", parsingAllowedByDefault=");
        sbA.append(this.g);
        sbA.append(", filters=");
        sbA.append(this.h);
        sbA.append('}');
        return sbA.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
        parcel.writeLong(this.d);
        parcel.writeByte(this.e ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.g ? (byte) 1 : (byte) 0);
        parcel.writeList(this.h);
    }

    public C0362em(Parcel parcel) {
        this.a = parcel.readInt();
        this.b = parcel.readInt();
        this.c = parcel.readInt();
        this.d = parcel.readLong();
        this.e = parcel.readByte() != 0;
        this.f = parcel.readByte() != 0;
        this.g = parcel.readByte() != 0;
        ArrayList arrayList = new ArrayList();
        parcel.readList(arrayList, C0437hm.class.getClassLoader());
        this.h = arrayList;
    }
}
