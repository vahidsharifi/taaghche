package com.yandex.metrica.impl.ob;

import android.content.ContentValues;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.os.ResultReceiver;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.YandexMetrica;
import defpackage.p12;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public class U3 implements Parcelable {

    @NonNull
    private final ContentValues a;

    @Nullable
    private ResultReceiver b;
    public static final String c = UUID.randomUUID().toString();
    public static final Parcelable.Creator<U3> CREATOR = new a();

    public class a implements Parcelable.Creator<U3> {
        @Override // android.os.Parcelable.Creator
        public U3 createFromParcel(Parcel parcel) {
            Bundle bundle = parcel.readBundle(ResultReceiverC0564n0.class.getClassLoader());
            return new U3((ContentValues) bundle.getParcelable("CFG_KEY_PROCESS_ENVIRONMENT"), (ResultReceiver) bundle.getParcelable("CFG_KEY_PROCESS_ENVIRONMENT_RECEIVER"));
        }

        @Override // android.os.Parcelable.Creator
        public U3[] newArray(int i) {
            return new U3[i];
        }
    }

    public U3(Context context, @Nullable ResultReceiver resultReceiver) {
        ContentValues contentValues = new ContentValues();
        this.a = contentValues;
        contentValues.put("PROCESS_CFG_PROCESS_ID", Integer.valueOf(Process.myPid()));
        contentValues.put("PROCESS_CFG_PROCESS_SESSION_ID", c);
        contentValues.put("PROCESS_CFG_SDK_API_LEVEL", Integer.valueOf(YandexMetrica.getLibraryApiLevel()));
        contentValues.put("PROCESS_CFG_PACKAGE_NAME", context.getPackageName());
        this.b = resultReceiver;
    }

    @Nullable
    public static U3 a(Bundle bundle) {
        if (bundle != null) {
            try {
                return (U3) bundle.getParcelable("PROCESS_CFG_OBJ");
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0024 A[Catch: all -> 0x0040, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0009, B:6:0x000b, B:8:0x0017, B:11:0x001a, B:12:0x001b, B:13:0x001c, B:15:0x0024, B:16:0x002a, B:18:0x0036, B:21:0x0039, B:22:0x003a, B:23:0x003b, B:24:0x003e, B:17:0x002b, B:7:0x000c), top: B:29:0x0001, inners: #1, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(@androidx.annotation.Nullable com.yandex.metrica.b r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            java.util.List<java.lang.String> r0 = r4.d     // Catch: java.lang.Throwable -> L40
            boolean r0 = com.yandex.metrica.impl.ob.U2.a(r0)     // Catch: java.lang.Throwable -> L40
            if (r0 == 0) goto L1c
            java.util.List<java.lang.String> r0 = r4.d     // Catch: java.lang.Throwable -> L40
            monitor-enter(r3)     // Catch: java.lang.Throwable -> L40
            android.content.ContentValues r1 = r3.a     // Catch: java.lang.Throwable -> L19
            java.lang.String r0 = com.yandex.metrica.impl.ob.Bm.c(r0)     // Catch: java.lang.Throwable -> L19
            java.lang.String r2 = "PROCESS_CFG_CUSTOM_HOSTS"
            r1.put(r2, r0)     // Catch: java.lang.Throwable -> L19
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L40
            goto L1c
        L19:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L40
            throw r4     // Catch: java.lang.Throwable -> L40
        L1c:
            java.util.Map<java.lang.String, java.lang.String> r0 = r4.b     // Catch: java.lang.Throwable -> L40
            boolean r0 = com.yandex.metrica.impl.ob.U2.a(r0)     // Catch: java.lang.Throwable -> L40
            if (r0 == 0) goto L3b
            java.util.Map<java.lang.String, java.lang.String> r0 = r4.b     // Catch: java.lang.Throwable -> L40
            java.util.Map r0 = com.yandex.metrica.impl.ob.Bm.i(r0)     // Catch: java.lang.Throwable -> L40
            monitor-enter(r3)     // Catch: java.lang.Throwable -> L40
            android.content.ContentValues r1 = r3.a     // Catch: java.lang.Throwable -> L38
            java.lang.String r0 = com.yandex.metrica.impl.ob.Bm.g(r0)     // Catch: java.lang.Throwable -> L38
            java.lang.String r2 = "PROCESS_CFG_CLIDS"
            r1.put(r2, r0)     // Catch: java.lang.Throwable -> L38
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L40
            goto L3b
        L38:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L40
            throw r4     // Catch: java.lang.Throwable -> L40
        L3b:
            r3.a(r4)     // Catch: java.lang.Throwable -> L40
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L40
            return
        L40:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L40
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.metrica.impl.ob.U3.b(com.yandex.metrica.b):void");
    }

    @Nullable
    public ResultReceiver c() {
        return this.b;
    }

    @Nullable
    public String d() {
        return this.a.getAsString("PROCESS_CFG_DISTRIBUTION_REFERRER");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Nullable
    public String e() {
        return this.a.getAsString("PROCESS_CFG_INSTALL_REFERRER_SOURCE");
    }

    @NonNull
    public String f() {
        return this.a.getAsString("PROCESS_CFG_PACKAGE_NAME");
    }

    @NonNull
    public Integer g() {
        return this.a.getAsInteger("PROCESS_CFG_PROCESS_ID");
    }

    @NonNull
    public String h() {
        return this.a.getAsString("PROCESS_CFG_PROCESS_SESSION_ID");
    }

    public int i() {
        return this.a.getAsInteger("PROCESS_CFG_SDK_API_LEVEL").intValue();
    }

    public boolean j() {
        return this.a.containsKey("PROCESS_CFG_CUSTOM_HOSTS");
    }

    public String toString() {
        StringBuilder sbA = p12.a("ProcessConfiguration{mParamsMapping=");
        sbA.append(this.a);
        sbA.append(", mDataResultReceiver=");
        sbA.append(this.b);
        sbA.append('}');
        return sbA.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("CFG_KEY_PROCESS_ENVIRONMENT", this.a);
        bundle.putParcelable("CFG_KEY_PROCESS_ENVIRONMENT_RECEIVER", this.b);
        parcel.writeBundle(bundle);
    }

    private void a(@NonNull com.yandex.metrica.b bVar) {
        if (U2.a((Object) bVar.c)) {
            String str = bVar.c;
            synchronized (this) {
                this.a.put("PROCESS_CFG_DISTRIBUTION_REFERRER", str);
            }
            synchronized (this) {
                this.a.put("PROCESS_CFG_INSTALL_REFERRER_SOURCE", "api");
            }
        }
    }

    public synchronized void a(@Nullable List<String> list) {
        this.a.put("PROCESS_CFG_CUSTOM_HOSTS", Bm.c(list));
    }

    @Nullable
    public Map<String, String> a() {
        return Bm.d(this.a.getAsString("PROCESS_CFG_CLIDS"));
    }

    public U3(U3 u3) {
        synchronized (u3) {
            this.a = new ContentValues(u3.a);
            this.b = u3.b;
        }
    }

    public synchronized void a(@Nullable Map<String, String> map) {
        this.a.put("PROCESS_CFG_CLIDS", Bm.g(map));
    }

    public synchronized void a(@Nullable String str) {
        this.a.put("PROCESS_CFG_DISTRIBUTION_REFERRER", str);
    }

    @Nullable
    public List<String> b() {
        String asString = this.a.getAsString("PROCESS_CFG_CUSTOM_HOSTS");
        if (TextUtils.isEmpty(asString)) {
            return null;
        }
        return Bm.c(asString);
    }

    public synchronized void b(@Nullable String str) {
        this.a.put("PROCESS_CFG_INSTALL_REFERRER_SOURCE", str);
    }

    public U3(@NonNull ContentValues contentValues, @Nullable ResultReceiver resultReceiver) {
        this.a = contentValues == null ? new ContentValues() : contentValues;
        this.b = resultReceiver;
    }
}
