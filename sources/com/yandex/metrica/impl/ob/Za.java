package com.yandex.metrica.impl.ob;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.p12;
import defpackage.ui1;

/* JADX INFO: loaded from: classes2.dex */
public class Za implements Parcelable {
    public static final Parcelable.Creator<Za> CREATOR = new a();
    public final long a;
    public final int b;

    public class a implements Parcelable.Creator<Za> {
        @Override // android.os.Parcelable.Creator
        public Za createFromParcel(Parcel parcel) {
            return new Za(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public Za[] newArray(int i) {
            return new Za[i];
        }
    }

    public Za(long j, int i) {
        this.a = j;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sbA = p12.a("DiagnosticsConfig{expirationTimestampSeconds=");
        sbA.append(this.a);
        sbA.append(", intervalSeconds=");
        return ui1.a(sbA, this.b, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.a);
        parcel.writeInt(this.b);
    }

    public Za(Parcel parcel) {
        this.a = parcel.readLong();
        this.b = parcel.readInt();
    }
}
