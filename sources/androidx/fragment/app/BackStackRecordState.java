package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
final class BackStackRecordState implements Parcelable {
    public static final Parcelable.Creator<BackStackRecordState> CREATOR = new a();
    public final int[] a;
    public final ArrayList<String> b;
    public final int[] c;
    public final int[] d;
    public final int e;
    public final String f;
    public final int g;
    public final int h;
    public final CharSequence i;
    public final int j;
    public final CharSequence k;
    public final ArrayList<String> l;
    public final ArrayList<String> m;
    public final boolean n;

    public class a implements Parcelable.Creator<BackStackRecordState> {
        @Override // android.os.Parcelable.Creator
        public final BackStackRecordState createFromParcel(Parcel parcel) {
            return new BackStackRecordState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final BackStackRecordState[] newArray(int i) {
            return new BackStackRecordState[i];
        }
    }

    public BackStackRecordState(androidx.fragment.app.a aVar) {
        int size = aVar.mOps.size();
        this.a = new int[size * 6];
        if (!aVar.mAddToBackStack) {
            throw new IllegalStateException("Not on back stack");
        }
        this.b = new ArrayList<>(size);
        this.c = new int[size];
        this.d = new int[size];
        int i = 0;
        int i2 = 0;
        while (i < size) {
            FragmentTransaction.a aVar2 = aVar.mOps.get(i);
            int i3 = i2 + 1;
            this.a[i2] = aVar2.a;
            ArrayList<String> arrayList = this.b;
            Fragment fragment = aVar2.b;
            arrayList.add(fragment != null ? fragment.mWho : null);
            int[] iArr = this.a;
            int i4 = i3 + 1;
            iArr[i3] = aVar2.c ? 1 : 0;
            int i5 = i4 + 1;
            iArr[i4] = aVar2.d;
            int i6 = i5 + 1;
            iArr[i5] = aVar2.e;
            int i7 = i6 + 1;
            iArr[i6] = aVar2.f;
            iArr[i7] = aVar2.g;
            this.c[i] = aVar2.h.ordinal();
            this.d[i] = aVar2.i.ordinal();
            i++;
            i2 = i7 + 1;
        }
        this.e = aVar.mTransition;
        this.f = aVar.mName;
        this.g = aVar.c;
        this.h = aVar.mBreadCrumbTitleRes;
        this.i = aVar.mBreadCrumbTitleText;
        this.j = aVar.mBreadCrumbShortTitleRes;
        this.k = aVar.mBreadCrumbShortTitleText;
        this.l = aVar.mSharedElementSourceNames;
        this.m = aVar.mSharedElementTargetNames;
        this.n = aVar.mReorderingAllowed;
    }

    public final void a(@NonNull androidx.fragment.app.a aVar) {
        int i = 0;
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            boolean z = true;
            if (i >= iArr.length) {
                aVar.mTransition = this.e;
                aVar.mName = this.f;
                aVar.mAddToBackStack = true;
                aVar.mBreadCrumbTitleRes = this.h;
                aVar.mBreadCrumbTitleText = this.i;
                aVar.mBreadCrumbShortTitleRes = this.j;
                aVar.mBreadCrumbShortTitleText = this.k;
                aVar.mSharedElementSourceNames = this.l;
                aVar.mSharedElementTargetNames = this.m;
                aVar.mReorderingAllowed = this.n;
                return;
            }
            FragmentTransaction.a aVar2 = new FragmentTransaction.a();
            int i3 = i + 1;
            aVar2.a = iArr[i];
            if (FragmentManager.isLoggingEnabled(2)) {
                aVar.toString();
                int i4 = this.a[i3];
            }
            aVar2.h = Lifecycle.State.values()[this.c[i2]];
            aVar2.i = Lifecycle.State.values()[this.d[i2]];
            int[] iArr2 = this.a;
            int i5 = i3 + 1;
            if (iArr2[i3] == 0) {
                z = false;
            }
            aVar2.c = z;
            int i6 = i5 + 1;
            int i7 = iArr2[i5];
            aVar2.d = i7;
            int i8 = i6 + 1;
            int i9 = iArr2[i6];
            aVar2.e = i9;
            int i10 = i8 + 1;
            int i11 = iArr2[i8];
            aVar2.f = i11;
            int i12 = iArr2[i10];
            aVar2.g = i12;
            aVar.mEnterAnim = i7;
            aVar.mExitAnim = i9;
            aVar.mPopEnterAnim = i11;
            aVar.mPopExitAnim = i12;
            aVar.addOp(aVar2);
            i2++;
            i = i10 + 1;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.a);
        parcel.writeStringList(this.b);
        parcel.writeIntArray(this.c);
        parcel.writeIntArray(this.d);
        parcel.writeInt(this.e);
        parcel.writeString(this.f);
        parcel.writeInt(this.g);
        parcel.writeInt(this.h);
        TextUtils.writeToParcel(this.i, parcel, 0);
        parcel.writeInt(this.j);
        TextUtils.writeToParcel(this.k, parcel, 0);
        parcel.writeStringList(this.l);
        parcel.writeStringList(this.m);
        parcel.writeInt(this.n ? 1 : 0);
    }

    public BackStackRecordState(Parcel parcel) {
        this.a = parcel.createIntArray();
        this.b = parcel.createStringArrayList();
        this.c = parcel.createIntArray();
        this.d = parcel.createIntArray();
        this.e = parcel.readInt();
        this.f = parcel.readString();
        this.g = parcel.readInt();
        this.h = parcel.readInt();
        this.i = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.j = parcel.readInt();
        this.k = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.l = parcel.createStringArrayList();
        this.m = parcel.createStringArrayList();
        this.n = parcel.readInt() != 0;
    }
}
