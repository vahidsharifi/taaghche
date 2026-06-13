package com.yandex.metrica.impl.ob;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.ah0;
import defpackage.p12;

/* JADX INFO: loaded from: classes2.dex */
public final class Ai implements Parcelable {
    public static final a CREATOR = new a(null);
    private final Boolean a;
    private final EnumC0341e1 b;
    private final String c;

    public static final class a implements Parcelable.Creator<Ai> {
        private a() {
        }

        @Override // android.os.Parcelable.Creator
        public Ai createFromParcel(Parcel parcel) {
            Object value = parcel.readValue(Boolean.TYPE.getClassLoader());
            if (!(value instanceof Boolean)) {
                value = null;
            }
            EnumC0341e1 enumC0341e1A = EnumC0341e1.a(parcel.readString());
            defpackage.kb.e(enumC0341e1A, "IdentifierStatus.from(parcel.readString())");
            return new Ai((Boolean) value, enumC0341e1A, parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public Ai[] newArray(int i) {
            return new Ai[i];
        }

        public /* synthetic */ a(ah0 ah0Var) {
            this();
        }
    }

    public Ai(Boolean bool, EnumC0341e1 enumC0341e1, String str) {
        this.a = bool;
        this.b = enumC0341e1;
        this.c = str;
    }

    public final String a() {
        return this.c;
    }

    public final Boolean b() {
        return this.a;
    }

    public final EnumC0341e1 c() {
        return this.b;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Ai)) {
            return false;
        }
        Ai ai = (Ai) obj;
        return defpackage.kb.a(this.a, ai.a) && defpackage.kb.a(this.b, ai.b) && defpackage.kb.a(this.c, ai.c);
    }

    public int hashCode() {
        Boolean bool = this.a;
        int iHashCode = (bool != null ? bool.hashCode() : 0) * 31;
        EnumC0341e1 enumC0341e1 = this.b;
        int iHashCode2 = (iHashCode + (enumC0341e1 != null ? enumC0341e1.hashCode() : 0)) * 31;
        String str = this.c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sbA = p12.a("FeaturesInternal(sslPinning=");
        sbA.append(this.a);
        sbA.append(", status=");
        sbA.append(this.b);
        sbA.append(", errorExplanation=");
        return defpackage.h0.a(sbA, this.c, ")");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeValue(this.a);
        parcel.writeString(this.b.a());
        parcel.writeString(this.c);
    }

    public Ai() {
        this(null, EnumC0341e1.UNKNOWN, null);
    }
}
