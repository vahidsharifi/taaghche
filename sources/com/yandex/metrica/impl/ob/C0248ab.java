package com.yandex.metrica.impl.ob;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import defpackage.p12;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ab, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0248ab implements Parcelable {
    public static final Parcelable.Creator<C0248ab> CREATOR = new a();

    @Nullable
    public final Za a;

    @Nullable
    public final Za b;

    @Nullable
    public final Za c;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ab$a */
    public class a implements Parcelable.Creator<C0248ab> {
        @Override // android.os.Parcelable.Creator
        public C0248ab createFromParcel(Parcel parcel) {
            return new C0248ab(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public C0248ab[] newArray(int i) {
            return new C0248ab[i];
        }
    }

    public C0248ab() {
        this(null, null, null);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sbA = p12.a("DiagnosticsConfigsHolder{activationConfig=");
        sbA.append(this.a);
        sbA.append(", clidsInfoConfig=");
        sbA.append(this.b);
        sbA.append(", preloadInfoConfig=");
        sbA.append(this.c);
        sbA.append('}');
        return sbA.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.a, i);
        parcel.writeParcelable(this.b, i);
        parcel.writeParcelable(this.c, i);
    }

    public C0248ab(@Nullable Za za, @Nullable Za za2, @Nullable Za za3) {
        this.a = za;
        this.b = za2;
        this.c = za3;
    }

    public C0248ab(Parcel parcel) {
        this.a = (Za) parcel.readParcelable(Za.class.getClassLoader());
        this.b = (Za) parcel.readParcelable(Za.class.getClassLoader());
        this.c = (Za) parcel.readParcelable(Za.class.getClassLoader());
    }
}
