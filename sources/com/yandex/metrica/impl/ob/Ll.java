package com.yandex.metrica.impl.ob;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.p12;

/* JADX INFO: loaded from: classes2.dex */
public class Ll implements Parcelable {
    public static final Parcelable.Creator<Ll> CREATOR = new a();
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;

    @Nullable
    public final C0362em e;

    @Nullable
    public final Nl f;

    @Nullable
    public final Nl g;

    @Nullable
    public final Nl h;

    public class a implements Parcelable.Creator<Ll> {
        @Override // android.os.Parcelable.Creator
        public Ll createFromParcel(Parcel parcel) {
            return new Ll(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public Ll[] newArray(int i) {
            return new Ll[i];
        }
    }

    public Ll(@NonNull Ti ti) {
        this(ti.f().k, ti.f().m, ti.f().l, ti.f().n, ti.T(), ti.S(), ti.R(), ti.U());
    }

    public boolean a() {
        return (this.e == null || this.f == null || this.g == null || this.h == null) ? false : true;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Ll.class != obj.getClass()) {
            return false;
        }
        Ll ll = (Ll) obj;
        if (this.a != ll.a || this.b != ll.b || this.c != ll.c || this.d != ll.d) {
            return false;
        }
        C0362em c0362em = this.e;
        if (c0362em == null ? ll.e != null : !c0362em.equals(ll.e)) {
            return false;
        }
        Nl nl = this.f;
        if (nl == null ? ll.f != null : !nl.equals(ll.f)) {
            return false;
        }
        Nl nl2 = this.g;
        if (nl2 == null ? ll.g != null : !nl2.equals(ll.g)) {
            return false;
        }
        Nl nl3 = this.h;
        return nl3 != null ? nl3.equals(ll.h) : ll.h == null;
    }

    public int hashCode() {
        int i = (((((((this.a ? 1 : 0) * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31;
        C0362em c0362em = this.e;
        int iHashCode = (i + (c0362em != null ? c0362em.hashCode() : 0)) * 31;
        Nl nl = this.f;
        int iHashCode2 = (iHashCode + (nl != null ? nl.hashCode() : 0)) * 31;
        Nl nl2 = this.g;
        int iHashCode3 = (iHashCode2 + (nl2 != null ? nl2.hashCode() : 0)) * 31;
        Nl nl3 = this.h;
        return iHashCode3 + (nl3 != null ? nl3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sbA = p12.a("UiAccessConfig{uiParsingEnabled=");
        sbA.append(this.a);
        sbA.append(", uiEventSendingEnabled=");
        sbA.append(this.b);
        sbA.append(", uiCollectingForBridgeEnabled=");
        sbA.append(this.c);
        sbA.append(", uiRawEventSendingEnabled=");
        sbA.append(this.d);
        sbA.append(", uiParsingConfig=");
        sbA.append(this.e);
        sbA.append(", uiEventSendingConfig=");
        sbA.append(this.f);
        sbA.append(", uiCollectingForBridgeConfig=");
        sbA.append(this.g);
        sbA.append(", uiRawEventSendingConfig=");
        sbA.append(this.h);
        sbA.append('}');
        return sbA.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.a ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.b ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.d ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.e, i);
        parcel.writeParcelable(this.f, i);
        parcel.writeParcelable(this.g, i);
        parcel.writeParcelable(this.h, i);
    }

    public Ll(boolean z, boolean z2, boolean z3, boolean z4, @Nullable C0362em c0362em, @Nullable Nl nl, @Nullable Nl nl2, @Nullable Nl nl3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = c0362em;
        this.f = nl;
        this.g = nl2;
        this.h = nl3;
    }

    public Ll(Parcel parcel) {
        this.a = parcel.readByte() != 0;
        this.b = parcel.readByte() != 0;
        this.c = parcel.readByte() != 0;
        this.d = parcel.readByte() != 0;
        this.e = (C0362em) parcel.readParcelable(C0362em.class.getClassLoader());
        this.f = (Nl) parcel.readParcelable(Nl.class.getClassLoader());
        this.g = (Nl) parcel.readParcelable(Nl.class.getClassLoader());
        this.h = (Nl) parcel.readParcelable(Nl.class.getClassLoader());
    }
}
