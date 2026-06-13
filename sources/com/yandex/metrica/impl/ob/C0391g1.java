package com.yandex.metrica.impl.ob;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.p12;
import defpackage.s31;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.g1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0391g1 implements Parcelable {
    public static final Parcelable.Creator<C0391g1> CREATOR = new a();

    @Nullable
    public final String a;

    @NonNull
    public final EnumC0341e1 b;

    @Nullable
    public final String c;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.g1$a */
    public class a implements Parcelable.Creator<C0391g1> {
        @Override // android.os.Parcelable.Creator
        public C0391g1 createFromParcel(Parcel parcel) {
            return new C0391g1(parcel.readString(), EnumC0341e1.a(parcel.readString()), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public C0391g1[] newArray(int i) {
            return new C0391g1[i];
        }
    }

    public C0391g1(@Nullable String str, @NonNull EnumC0341e1 enumC0341e1, @Nullable String str2) {
        this.a = str;
        this.b = enumC0341e1;
        this.c = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0391g1.class != obj.getClass()) {
            return false;
        }
        C0391g1 c0391g1 = (C0391g1) obj;
        String str = this.a;
        if (str == null ? c0391g1.a != null : !str.equals(c0391g1.a)) {
            return false;
        }
        if (this.b != c0391g1.b) {
            return false;
        }
        String str2 = this.c;
        return str2 != null ? str2.equals(c0391g1.c) : c0391g1.c == null;
    }

    public int hashCode() {
        String str = this.a;
        int iHashCode = (this.b.hashCode() + ((str != null ? str.hashCode() : 0) * 31)) * 31;
        String str2 = this.c;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sbA = p12.a("IdentifiersResultInternal{mId='");
        s31.b(sbA, this.a, '\'', ", mStatus=");
        sbA.append(this.b);
        sbA.append(", mErrorExplanation='");
        sbA.append(this.c);
        sbA.append('\'');
        sbA.append('}');
        return sbA.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b.a());
        parcel.writeString(this.c);
    }
}
