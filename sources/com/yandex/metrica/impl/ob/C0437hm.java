package com.yandex.metrica.impl.ob;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import defpackage.p12;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.hm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0437hm implements Parcelable {
    public static final Parcelable.Creator<C0437hm> CREATOR = new a();

    @NonNull
    public final b a;

    @NonNull
    public final String b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.hm$a */
    public class a implements Parcelable.Creator<C0437hm> {
        @Override // android.os.Parcelable.Creator
        public C0437hm createFromParcel(Parcel parcel) {
            return new C0437hm(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public C0437hm[] newArray(int i) {
            return new C0437hm[i];
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.hm$b */
    public enum b {
        EQUALS(0),
        CONTAINS(1),
        MATCHES(2),
        DOES_NOT_MATCH(3);

        public final int a;

        b(int i) {
            this.a = i;
        }

        @NonNull
        public static b a(int i) {
            b[] bVarArrValues = values();
            for (int i2 = 0; i2 < 4; i2++) {
                b bVar = bVarArrValues[i2];
                if (bVar.a == i) {
                    return bVar;
                }
            }
            return EQUALS;
        }
    }

    public C0437hm(@NonNull b bVar, @NonNull String str) {
        this.a = bVar;
        this.b = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0437hm.class != obj.getClass()) {
            return false;
        }
        C0437hm c0437hm = (C0437hm) obj;
        if (this.a != c0437hm.a) {
            return false;
        }
        return this.b.equals(c0437hm.b);
    }

    public int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public String toString() {
        StringBuilder sbA = p12.a("UiParsingFilter{type=");
        sbA.append(this.a);
        sbA.append(", value='");
        sbA.append(this.b);
        sbA.append('\'');
        sbA.append('}');
        return sbA.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.a);
        parcel.writeString(this.b);
    }

    public C0437hm(Parcel parcel) {
        this.a = b.a(parcel.readInt());
        this.b = (String) Bm.a(parcel.readString(), "");
    }
}
