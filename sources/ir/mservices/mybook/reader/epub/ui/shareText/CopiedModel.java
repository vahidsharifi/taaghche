package ir.mservices.mybook.reader.epub.ui.shareText;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.b7;
import defpackage.i0;
import defpackage.jp;
import defpackage.kb;
import defpackage.p12;

/* JADX INFO: loaded from: classes2.dex */
public final class CopiedModel implements Parcelable {
    public static final Parcelable.Creator<CopiedModel> CREATOR = new a();
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;

    public static final class a implements Parcelable.Creator<CopiedModel> {
        @Override // android.os.Parcelable.Creator
        public final CopiedModel createFromParcel(Parcel parcel) {
            kb.f(parcel, "parcel");
            return new CopiedModel(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final CopiedModel[] newArray(int i) {
            return new CopiedModel[i];
        }
    }

    public CopiedModel(int i, String str, String str2, String str3, String str4, String str5) {
        kb.f(str, "title");
        kb.f(str2, "author");
        kb.f(str3, jp.COL_PUBLISHER);
        kb.f(str4, "text");
        kb.f(str5, "theme");
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CopiedModel)) {
            return false;
        }
        CopiedModel copiedModel = (CopiedModel) obj;
        return this.a == copiedModel.a && kb.a(this.b, copiedModel.b) && kb.a(this.c, copiedModel.c) && kb.a(this.d, copiedModel.d) && kb.a(this.e, copiedModel.e) && kb.a(this.f, copiedModel.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + i0.a(this.e, i0.a(this.d, i0.a(this.c, i0.a(this.b, this.a * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbA = p12.a("CopiedModel(id=");
        sbA.append(this.a);
        sbA.append(", title=");
        sbA.append(this.b);
        sbA.append(", author=");
        sbA.append(this.c);
        sbA.append(", publisher=");
        sbA.append(this.d);
        sbA.append(", text=");
        sbA.append(this.e);
        sbA.append(", theme=");
        return b7.a(sbA, this.f, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        kb.f(parcel, "out");
        parcel.writeInt(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
        parcel.writeString(this.f);
    }
}
