package com.yandex.metrica.impl.ob;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.w31;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.f1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0366f1 implements Parcelable {
    public static final Parcelable.Creator<C0366f1> CREATOR = new b();

    @Nullable
    private ResultReceiver a;

    @Nullable
    private List<String> b;

    @NonNull
    private Map<String, String> c;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.f1$a */
    public class a implements w31<Q> {
        public a(C0366f1 c0366f1) {
        }

        @Override // defpackage.w31
        public Q invoke() {
            return P0.i().e();
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.f1$b */
    public class b implements Parcelable.Creator<C0366f1> {
        @Override // android.os.Parcelable.Creator
        public C0366f1 createFromParcel(Parcel parcel) {
            return new C0366f1(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public C0366f1[] newArray(int i) {
            return new C0366f1[i];
        }
    }

    public C0366f1(@Nullable List<String> list, @Nullable Map<String, String> map, @Nullable ResultReceiver resultReceiver) {
        this.b = list;
        this.a = resultReceiver;
        this.c = map == null ? new HashMap() : new HashMap(map);
    }

    public boolean a(@NonNull Ti ti) {
        return Ri.a(ti, this.b, this.c, new a(this));
    }

    @Nullable
    public List<String> b() {
        return this.b;
    }

    @Nullable
    public ResultReceiver c() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.yandex.metrica.CounterConfiguration.receiver", this.a);
        if (this.b != null) {
            bundle.putStringArrayList("com.yandex.metrica.CounterConfiguration.identifiersList", new ArrayList<>(this.b));
        }
        Map<String, String> map = this.c;
        if (map != null) {
            bundle.putString("com.yandex.metrica.CounterConfiguration.clidsForVerification", Bm.c(map));
        }
        parcel.writeBundle(bundle);
    }

    @NonNull
    public Map<String, String> a() {
        return this.c;
    }

    public C0366f1(Parcel parcel) {
        Bundle bundle = parcel.readBundle(ResultReceiverC0564n0.class.getClassLoader());
        if (bundle != null) {
            this.a = (ResultReceiver) bundle.getParcelable("com.yandex.metrica.CounterConfiguration.receiver");
            this.b = bundle.getStringArrayList("com.yandex.metrica.CounterConfiguration.identifiersList");
            this.c = Bm.a(bundle.getString("com.yandex.metrica.CounterConfiguration.clidsForVerification"));
            return;
        }
        this.c = new HashMap();
    }
}
