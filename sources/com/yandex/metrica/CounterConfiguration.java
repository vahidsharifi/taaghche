package com.yandex.metrica;

import android.content.ContentValues;
import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.measurement.AppMeasurement;
import com.yandex.metrica.impl.ob.C0403gd;
import com.yandex.metrica.impl.ob.ResultReceiverC0564n0;
import com.yandex.metrica.impl.ob.U2;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class CounterConfiguration implements Parcelable {
    public static final Parcelable.Creator<CounterConfiguration> CREATOR = new a();
    public final ContentValues a;

    public class a implements Parcelable.Creator<CounterConfiguration> {
        @Override // android.os.Parcelable.Creator
        public final CounterConfiguration createFromParcel(Parcel parcel) {
            return new CounterConfiguration((ContentValues) parcel.readBundle(ResultReceiverC0564n0.class.getClassLoader()).getParcelable("com.yandex.metrica.CounterConfiguration.data"));
        }

        @Override // android.os.Parcelable.Creator
        public final CounterConfiguration[] newArray(int i) {
            return new CounterConfiguration[i];
        }
    }

    public enum b {
        MAIN("main"),
        MANUAL("manual"),
        APPMETRICA("appmetrica"),
        COMMUTATION("commutation"),
        SELF_DIAGNOSTIC_MAIN("self_diagnostic_main"),
        SELF_DIAGNOSTIC_MANUAL("self_diagnostic_manual"),
        CRASH(AppMeasurement.CRASH_ORIGIN);


        @NonNull
        public final String a;

        b(@NonNull String str) {
            this.a = str;
        }

        @NonNull
        public static b a(@Nullable String str) {
            b[] bVarArrValues = values();
            for (int i2 = 0; i2 < 7; i2++) {
                b bVar = bVarArrValues[i2];
                if (bVar.a.equals(str)) {
                    return bVar;
                }
            }
            return MAIN;
        }
    }

    public CounterConfiguration(@NonNull CounterConfiguration counterConfiguration) {
        synchronized (counterConfiguration) {
            this.a = new ContentValues(counterConfiguration.a);
            k();
        }
    }

    public final String a() {
        return this.a.getAsString("CFG_API_KEY");
    }

    public final synchronized void c(@Nullable Location location) {
        ContentValues contentValues = this.a;
        int i = C0403gd.q;
        byte[] bArrMarshall = null;
        if (location != null) {
            Parcel parcelObtain = Parcel.obtain();
            try {
                parcelObtain.writeValue(location);
                bArrMarshall = parcelObtain.marshall();
            } catch (Throwable unused) {
            }
            parcelObtain.recycle();
        }
        contentValues.put("CFG_MANUAL_LOCATION", bArrMarshall);
    }

    public final synchronized void d(@NonNull b bVar) {
        this.a.put("CFG_REPORTER_TYPE", bVar.a);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final void e(@Nullable Integer num) {
        if (U2.a(num)) {
            int iIntValue = num.intValue();
            synchronized (this) {
                this.a.put("CFG_DISPATCH_PERIOD", Integer.valueOf(iIntValue));
            }
        }
    }

    public final void f(@Nullable Integer num) {
        if (U2.a(num)) {
            int iIntValue = num.intValue();
            synchronized (this) {
                ContentValues contentValues = this.a;
                if (iIntValue <= 0) {
                    iIntValue = Integer.MAX_VALUE;
                }
                contentValues.put("CFG_MAX_REPORTS_COUNT", Integer.valueOf(iIntValue));
            }
        }
    }

    public final synchronized void g(boolean z) {
        this.a.put("CFG_LOCATION_TRACKING", Boolean.valueOf(z));
    }

    public final void h(@Nullable String str) {
        if ("20799a27-fa80-4b36-b2db-0f8141f24180".equals(str)) {
            synchronized (this) {
                this.a.put("CFG_REPORTER_TYPE", "appmetrica");
            }
        } else {
            synchronized (this) {
                this.a.put("CFG_REPORTER_TYPE", "manual");
            }
        }
    }

    public final synchronized void i(boolean z) {
        this.a.put("CFG_STATISTICS_SENDING", Boolean.valueOf(z));
    }

    public final void j(@Nullable Integer num) {
        if (U2.a(num)) {
            int iIntValue = num.intValue();
            synchronized (this) {
                this.a.put("CFG_SESSION_TIMEOUT", Integer.valueOf(iIntValue));
            }
        }
    }

    public final void k() {
        if (this.a.containsKey("CFG_REPORTER_TYPE")) {
            return;
        }
        if (this.a.containsKey("CFG_MAIN_REPORTER")) {
            if (!this.a.getAsBoolean("CFG_MAIN_REPORTER").booleanValue()) {
                h(a());
                return;
            } else {
                synchronized (this) {
                    this.a.put("CFG_REPORTER_TYPE", "main");
                }
            }
        }
        if (!this.a.containsKey("CFG_COMMUTATION_REPORTER") || !this.a.getAsBoolean("CFG_COMMUTATION_REPORTER").booleanValue()) {
            return;
        }
        synchronized (this) {
            this.a.put("CFG_REPORTER_TYPE", "commutation");
        }
    }

    public final synchronized String toString() {
        return "CounterConfiguration{mParamsMapping=" + this.a + '}';
    }

    @Override // android.os.Parcelable
    public final synchronized void writeToParcel(Parcel parcel, int i) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.yandex.metrica.CounterConfiguration.data", this.a);
        parcel.writeBundle(bundle);
    }

    public CounterConfiguration() {
        this.a = new ContentValues();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0026 A[Catch: all -> 0x0129, TryCatch #7 {, blocks: (B:4:0x0004, B:6:0x000c, B:8:0x0014, B:11:0x0017, B:12:0x0018, B:13:0x0019, B:15:0x0026, B:16:0x002b, B:18:0x0033, B:19:0x003c, B:21:0x0044, B:22:0x0046, B:29:0x0055, B:32:0x0058, B:33:0x0059, B:34:0x005a, B:36:0x006c, B:37:0x006e, B:39:0x0076, B:42:0x0079, B:43:0x007a, B:44:0x007b, B:46:0x0083, B:47:0x0089, B:49:0x0095, B:52:0x0098, B:53:0x0099, B:54:0x009a, B:56:0x00a2, B:57:0x00a8, B:59:0x00b4, B:62:0x00b7, B:63:0x00b8, B:64:0x00b9, B:66:0x00c1, B:67:0x00c7, B:69:0x00d3, B:72:0x00d6, B:73:0x00d7, B:74:0x00d8, B:76:0x00e0, B:77:0x00e7, B:79:0x00ef, B:80:0x00f6, B:82:0x00fe, B:83:0x0105, B:85:0x010d, B:86:0x0113, B:88:0x011f, B:91:0x0122, B:92:0x0123, B:93:0x0124, B:94:0x0127, B:87:0x0114, B:68:0x00c8, B:58:0x00a9, B:7:0x000d, B:48:0x008a, B:23:0x0047, B:25:0x004b, B:28:0x0052, B:38:0x006f), top: B:113:0x0004, inners: #0, #1, #2, #3, #4, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0033 A[Catch: all -> 0x0129, TryCatch #7 {, blocks: (B:4:0x0004, B:6:0x000c, B:8:0x0014, B:11:0x0017, B:12:0x0018, B:13:0x0019, B:15:0x0026, B:16:0x002b, B:18:0x0033, B:19:0x003c, B:21:0x0044, B:22:0x0046, B:29:0x0055, B:32:0x0058, B:33:0x0059, B:34:0x005a, B:36:0x006c, B:37:0x006e, B:39:0x0076, B:42:0x0079, B:43:0x007a, B:44:0x007b, B:46:0x0083, B:47:0x0089, B:49:0x0095, B:52:0x0098, B:53:0x0099, B:54:0x009a, B:56:0x00a2, B:57:0x00a8, B:59:0x00b4, B:62:0x00b7, B:63:0x00b8, B:64:0x00b9, B:66:0x00c1, B:67:0x00c7, B:69:0x00d3, B:72:0x00d6, B:73:0x00d7, B:74:0x00d8, B:76:0x00e0, B:77:0x00e7, B:79:0x00ef, B:80:0x00f6, B:82:0x00fe, B:83:0x0105, B:85:0x010d, B:86:0x0113, B:88:0x011f, B:91:0x0122, B:92:0x0123, B:93:0x0124, B:94:0x0127, B:87:0x0114, B:68:0x00c8, B:58:0x00a9, B:7:0x000d, B:48:0x008a, B:23:0x0047, B:25:0x004b, B:28:0x0052, B:38:0x006f), top: B:113:0x0004, inners: #0, #1, #2, #3, #4, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0044 A[Catch: all -> 0x0129, TryCatch #7 {, blocks: (B:4:0x0004, B:6:0x000c, B:8:0x0014, B:11:0x0017, B:12:0x0018, B:13:0x0019, B:15:0x0026, B:16:0x002b, B:18:0x0033, B:19:0x003c, B:21:0x0044, B:22:0x0046, B:29:0x0055, B:32:0x0058, B:33:0x0059, B:34:0x005a, B:36:0x006c, B:37:0x006e, B:39:0x0076, B:42:0x0079, B:43:0x007a, B:44:0x007b, B:46:0x0083, B:47:0x0089, B:49:0x0095, B:52:0x0098, B:53:0x0099, B:54:0x009a, B:56:0x00a2, B:57:0x00a8, B:59:0x00b4, B:62:0x00b7, B:63:0x00b8, B:64:0x00b9, B:66:0x00c1, B:67:0x00c7, B:69:0x00d3, B:72:0x00d6, B:73:0x00d7, B:74:0x00d8, B:76:0x00e0, B:77:0x00e7, B:79:0x00ef, B:80:0x00f6, B:82:0x00fe, B:83:0x0105, B:85:0x010d, B:86:0x0113, B:88:0x011f, B:91:0x0122, B:92:0x0123, B:93:0x0124, B:94:0x0127, B:87:0x0114, B:68:0x00c8, B:58:0x00a9, B:7:0x000d, B:48:0x008a, B:23:0x0047, B:25:0x004b, B:28:0x0052, B:38:0x006f), top: B:113:0x0004, inners: #0, #1, #2, #3, #4, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005a A[Catch: all -> 0x0129, TryCatch #7 {, blocks: (B:4:0x0004, B:6:0x000c, B:8:0x0014, B:11:0x0017, B:12:0x0018, B:13:0x0019, B:15:0x0026, B:16:0x002b, B:18:0x0033, B:19:0x003c, B:21:0x0044, B:22:0x0046, B:29:0x0055, B:32:0x0058, B:33:0x0059, B:34:0x005a, B:36:0x006c, B:37:0x006e, B:39:0x0076, B:42:0x0079, B:43:0x007a, B:44:0x007b, B:46:0x0083, B:47:0x0089, B:49:0x0095, B:52:0x0098, B:53:0x0099, B:54:0x009a, B:56:0x00a2, B:57:0x00a8, B:59:0x00b4, B:62:0x00b7, B:63:0x00b8, B:64:0x00b9, B:66:0x00c1, B:67:0x00c7, B:69:0x00d3, B:72:0x00d6, B:73:0x00d7, B:74:0x00d8, B:76:0x00e0, B:77:0x00e7, B:79:0x00ef, B:80:0x00f6, B:82:0x00fe, B:83:0x0105, B:85:0x010d, B:86:0x0113, B:88:0x011f, B:91:0x0122, B:92:0x0123, B:93:0x0124, B:94:0x0127, B:87:0x0114, B:68:0x00c8, B:58:0x00a9, B:7:0x000d, B:48:0x008a, B:23:0x0047, B:25:0x004b, B:28:0x0052, B:38:0x006f), top: B:113:0x0004, inners: #0, #1, #2, #3, #4, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006c A[Catch: all -> 0x0129, TryCatch #7 {, blocks: (B:4:0x0004, B:6:0x000c, B:8:0x0014, B:11:0x0017, B:12:0x0018, B:13:0x0019, B:15:0x0026, B:16:0x002b, B:18:0x0033, B:19:0x003c, B:21:0x0044, B:22:0x0046, B:29:0x0055, B:32:0x0058, B:33:0x0059, B:34:0x005a, B:36:0x006c, B:37:0x006e, B:39:0x0076, B:42:0x0079, B:43:0x007a, B:44:0x007b, B:46:0x0083, B:47:0x0089, B:49:0x0095, B:52:0x0098, B:53:0x0099, B:54:0x009a, B:56:0x00a2, B:57:0x00a8, B:59:0x00b4, B:62:0x00b7, B:63:0x00b8, B:64:0x00b9, B:66:0x00c1, B:67:0x00c7, B:69:0x00d3, B:72:0x00d6, B:73:0x00d7, B:74:0x00d8, B:76:0x00e0, B:77:0x00e7, B:79:0x00ef, B:80:0x00f6, B:82:0x00fe, B:83:0x0105, B:85:0x010d, B:86:0x0113, B:88:0x011f, B:91:0x0122, B:92:0x0123, B:93:0x0124, B:94:0x0127, B:87:0x0114, B:68:0x00c8, B:58:0x00a9, B:7:0x000d, B:48:0x008a, B:23:0x0047, B:25:0x004b, B:28:0x0052, B:38:0x006f), top: B:113:0x0004, inners: #0, #1, #2, #3, #4, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007b A[Catch: all -> 0x0129, TryCatch #7 {, blocks: (B:4:0x0004, B:6:0x000c, B:8:0x0014, B:11:0x0017, B:12:0x0018, B:13:0x0019, B:15:0x0026, B:16:0x002b, B:18:0x0033, B:19:0x003c, B:21:0x0044, B:22:0x0046, B:29:0x0055, B:32:0x0058, B:33:0x0059, B:34:0x005a, B:36:0x006c, B:37:0x006e, B:39:0x0076, B:42:0x0079, B:43:0x007a, B:44:0x007b, B:46:0x0083, B:47:0x0089, B:49:0x0095, B:52:0x0098, B:53:0x0099, B:54:0x009a, B:56:0x00a2, B:57:0x00a8, B:59:0x00b4, B:62:0x00b7, B:63:0x00b8, B:64:0x00b9, B:66:0x00c1, B:67:0x00c7, B:69:0x00d3, B:72:0x00d6, B:73:0x00d7, B:74:0x00d8, B:76:0x00e0, B:77:0x00e7, B:79:0x00ef, B:80:0x00f6, B:82:0x00fe, B:83:0x0105, B:85:0x010d, B:86:0x0113, B:88:0x011f, B:91:0x0122, B:92:0x0123, B:93:0x0124, B:94:0x0127, B:87:0x0114, B:68:0x00c8, B:58:0x00a9, B:7:0x000d, B:48:0x008a, B:23:0x0047, B:25:0x004b, B:28:0x0052, B:38:0x006f), top: B:113:0x0004, inners: #0, #1, #2, #3, #4, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0083 A[Catch: all -> 0x0129, TryCatch #7 {, blocks: (B:4:0x0004, B:6:0x000c, B:8:0x0014, B:11:0x0017, B:12:0x0018, B:13:0x0019, B:15:0x0026, B:16:0x002b, B:18:0x0033, B:19:0x003c, B:21:0x0044, B:22:0x0046, B:29:0x0055, B:32:0x0058, B:33:0x0059, B:34:0x005a, B:36:0x006c, B:37:0x006e, B:39:0x0076, B:42:0x0079, B:43:0x007a, B:44:0x007b, B:46:0x0083, B:47:0x0089, B:49:0x0095, B:52:0x0098, B:53:0x0099, B:54:0x009a, B:56:0x00a2, B:57:0x00a8, B:59:0x00b4, B:62:0x00b7, B:63:0x00b8, B:64:0x00b9, B:66:0x00c1, B:67:0x00c7, B:69:0x00d3, B:72:0x00d6, B:73:0x00d7, B:74:0x00d8, B:76:0x00e0, B:77:0x00e7, B:79:0x00ef, B:80:0x00f6, B:82:0x00fe, B:83:0x0105, B:85:0x010d, B:86:0x0113, B:88:0x011f, B:91:0x0122, B:92:0x0123, B:93:0x0124, B:94:0x0127, B:87:0x0114, B:68:0x00c8, B:58:0x00a9, B:7:0x000d, B:48:0x008a, B:23:0x0047, B:25:0x004b, B:28:0x0052, B:38:0x006f), top: B:113:0x0004, inners: #0, #1, #2, #3, #4, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009a A[Catch: all -> 0x0129, TryCatch #7 {, blocks: (B:4:0x0004, B:6:0x000c, B:8:0x0014, B:11:0x0017, B:12:0x0018, B:13:0x0019, B:15:0x0026, B:16:0x002b, B:18:0x0033, B:19:0x003c, B:21:0x0044, B:22:0x0046, B:29:0x0055, B:32:0x0058, B:33:0x0059, B:34:0x005a, B:36:0x006c, B:37:0x006e, B:39:0x0076, B:42:0x0079, B:43:0x007a, B:44:0x007b, B:46:0x0083, B:47:0x0089, B:49:0x0095, B:52:0x0098, B:53:0x0099, B:54:0x009a, B:56:0x00a2, B:57:0x00a8, B:59:0x00b4, B:62:0x00b7, B:63:0x00b8, B:64:0x00b9, B:66:0x00c1, B:67:0x00c7, B:69:0x00d3, B:72:0x00d6, B:73:0x00d7, B:74:0x00d8, B:76:0x00e0, B:77:0x00e7, B:79:0x00ef, B:80:0x00f6, B:82:0x00fe, B:83:0x0105, B:85:0x010d, B:86:0x0113, B:88:0x011f, B:91:0x0122, B:92:0x0123, B:93:0x0124, B:94:0x0127, B:87:0x0114, B:68:0x00c8, B:58:0x00a9, B:7:0x000d, B:48:0x008a, B:23:0x0047, B:25:0x004b, B:28:0x0052, B:38:0x006f), top: B:113:0x0004, inners: #0, #1, #2, #3, #4, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a2 A[Catch: all -> 0x0129, TryCatch #7 {, blocks: (B:4:0x0004, B:6:0x000c, B:8:0x0014, B:11:0x0017, B:12:0x0018, B:13:0x0019, B:15:0x0026, B:16:0x002b, B:18:0x0033, B:19:0x003c, B:21:0x0044, B:22:0x0046, B:29:0x0055, B:32:0x0058, B:33:0x0059, B:34:0x005a, B:36:0x006c, B:37:0x006e, B:39:0x0076, B:42:0x0079, B:43:0x007a, B:44:0x007b, B:46:0x0083, B:47:0x0089, B:49:0x0095, B:52:0x0098, B:53:0x0099, B:54:0x009a, B:56:0x00a2, B:57:0x00a8, B:59:0x00b4, B:62:0x00b7, B:63:0x00b8, B:64:0x00b9, B:66:0x00c1, B:67:0x00c7, B:69:0x00d3, B:72:0x00d6, B:73:0x00d7, B:74:0x00d8, B:76:0x00e0, B:77:0x00e7, B:79:0x00ef, B:80:0x00f6, B:82:0x00fe, B:83:0x0105, B:85:0x010d, B:86:0x0113, B:88:0x011f, B:91:0x0122, B:92:0x0123, B:93:0x0124, B:94:0x0127, B:87:0x0114, B:68:0x00c8, B:58:0x00a9, B:7:0x000d, B:48:0x008a, B:23:0x0047, B:25:0x004b, B:28:0x0052, B:38:0x006f), top: B:113:0x0004, inners: #0, #1, #2, #3, #4, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b9 A[Catch: all -> 0x0129, TryCatch #7 {, blocks: (B:4:0x0004, B:6:0x000c, B:8:0x0014, B:11:0x0017, B:12:0x0018, B:13:0x0019, B:15:0x0026, B:16:0x002b, B:18:0x0033, B:19:0x003c, B:21:0x0044, B:22:0x0046, B:29:0x0055, B:32:0x0058, B:33:0x0059, B:34:0x005a, B:36:0x006c, B:37:0x006e, B:39:0x0076, B:42:0x0079, B:43:0x007a, B:44:0x007b, B:46:0x0083, B:47:0x0089, B:49:0x0095, B:52:0x0098, B:53:0x0099, B:54:0x009a, B:56:0x00a2, B:57:0x00a8, B:59:0x00b4, B:62:0x00b7, B:63:0x00b8, B:64:0x00b9, B:66:0x00c1, B:67:0x00c7, B:69:0x00d3, B:72:0x00d6, B:73:0x00d7, B:74:0x00d8, B:76:0x00e0, B:77:0x00e7, B:79:0x00ef, B:80:0x00f6, B:82:0x00fe, B:83:0x0105, B:85:0x010d, B:86:0x0113, B:88:0x011f, B:91:0x0122, B:92:0x0123, B:93:0x0124, B:94:0x0127, B:87:0x0114, B:68:0x00c8, B:58:0x00a9, B:7:0x000d, B:48:0x008a, B:23:0x0047, B:25:0x004b, B:28:0x0052, B:38:0x006f), top: B:113:0x0004, inners: #0, #1, #2, #3, #4, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c1 A[Catch: all -> 0x0129, TryCatch #7 {, blocks: (B:4:0x0004, B:6:0x000c, B:8:0x0014, B:11:0x0017, B:12:0x0018, B:13:0x0019, B:15:0x0026, B:16:0x002b, B:18:0x0033, B:19:0x003c, B:21:0x0044, B:22:0x0046, B:29:0x0055, B:32:0x0058, B:33:0x0059, B:34:0x005a, B:36:0x006c, B:37:0x006e, B:39:0x0076, B:42:0x0079, B:43:0x007a, B:44:0x007b, B:46:0x0083, B:47:0x0089, B:49:0x0095, B:52:0x0098, B:53:0x0099, B:54:0x009a, B:56:0x00a2, B:57:0x00a8, B:59:0x00b4, B:62:0x00b7, B:63:0x00b8, B:64:0x00b9, B:66:0x00c1, B:67:0x00c7, B:69:0x00d3, B:72:0x00d6, B:73:0x00d7, B:74:0x00d8, B:76:0x00e0, B:77:0x00e7, B:79:0x00ef, B:80:0x00f6, B:82:0x00fe, B:83:0x0105, B:85:0x010d, B:86:0x0113, B:88:0x011f, B:91:0x0122, B:92:0x0123, B:93:0x0124, B:94:0x0127, B:87:0x0114, B:68:0x00c8, B:58:0x00a9, B:7:0x000d, B:48:0x008a, B:23:0x0047, B:25:0x004b, B:28:0x0052, B:38:0x006f), top: B:113:0x0004, inners: #0, #1, #2, #3, #4, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d8 A[Catch: all -> 0x0129, TryCatch #7 {, blocks: (B:4:0x0004, B:6:0x000c, B:8:0x0014, B:11:0x0017, B:12:0x0018, B:13:0x0019, B:15:0x0026, B:16:0x002b, B:18:0x0033, B:19:0x003c, B:21:0x0044, B:22:0x0046, B:29:0x0055, B:32:0x0058, B:33:0x0059, B:34:0x005a, B:36:0x006c, B:37:0x006e, B:39:0x0076, B:42:0x0079, B:43:0x007a, B:44:0x007b, B:46:0x0083, B:47:0x0089, B:49:0x0095, B:52:0x0098, B:53:0x0099, B:54:0x009a, B:56:0x00a2, B:57:0x00a8, B:59:0x00b4, B:62:0x00b7, B:63:0x00b8, B:64:0x00b9, B:66:0x00c1, B:67:0x00c7, B:69:0x00d3, B:72:0x00d6, B:73:0x00d7, B:74:0x00d8, B:76:0x00e0, B:77:0x00e7, B:79:0x00ef, B:80:0x00f6, B:82:0x00fe, B:83:0x0105, B:85:0x010d, B:86:0x0113, B:88:0x011f, B:91:0x0122, B:92:0x0123, B:93:0x0124, B:94:0x0127, B:87:0x0114, B:68:0x00c8, B:58:0x00a9, B:7:0x000d, B:48:0x008a, B:23:0x0047, B:25:0x004b, B:28:0x0052, B:38:0x006f), top: B:113:0x0004, inners: #0, #1, #2, #3, #4, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e0 A[Catch: all -> 0x0129, TryCatch #7 {, blocks: (B:4:0x0004, B:6:0x000c, B:8:0x0014, B:11:0x0017, B:12:0x0018, B:13:0x0019, B:15:0x0026, B:16:0x002b, B:18:0x0033, B:19:0x003c, B:21:0x0044, B:22:0x0046, B:29:0x0055, B:32:0x0058, B:33:0x0059, B:34:0x005a, B:36:0x006c, B:37:0x006e, B:39:0x0076, B:42:0x0079, B:43:0x007a, B:44:0x007b, B:46:0x0083, B:47:0x0089, B:49:0x0095, B:52:0x0098, B:53:0x0099, B:54:0x009a, B:56:0x00a2, B:57:0x00a8, B:59:0x00b4, B:62:0x00b7, B:63:0x00b8, B:64:0x00b9, B:66:0x00c1, B:67:0x00c7, B:69:0x00d3, B:72:0x00d6, B:73:0x00d7, B:74:0x00d8, B:76:0x00e0, B:77:0x00e7, B:79:0x00ef, B:80:0x00f6, B:82:0x00fe, B:83:0x0105, B:85:0x010d, B:86:0x0113, B:88:0x011f, B:91:0x0122, B:92:0x0123, B:93:0x0124, B:94:0x0127, B:87:0x0114, B:68:0x00c8, B:58:0x00a9, B:7:0x000d, B:48:0x008a, B:23:0x0047, B:25:0x004b, B:28:0x0052, B:38:0x006f), top: B:113:0x0004, inners: #0, #1, #2, #3, #4, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ef A[Catch: all -> 0x0129, TryCatch #7 {, blocks: (B:4:0x0004, B:6:0x000c, B:8:0x0014, B:11:0x0017, B:12:0x0018, B:13:0x0019, B:15:0x0026, B:16:0x002b, B:18:0x0033, B:19:0x003c, B:21:0x0044, B:22:0x0046, B:29:0x0055, B:32:0x0058, B:33:0x0059, B:34:0x005a, B:36:0x006c, B:37:0x006e, B:39:0x0076, B:42:0x0079, B:43:0x007a, B:44:0x007b, B:46:0x0083, B:47:0x0089, B:49:0x0095, B:52:0x0098, B:53:0x0099, B:54:0x009a, B:56:0x00a2, B:57:0x00a8, B:59:0x00b4, B:62:0x00b7, B:63:0x00b8, B:64:0x00b9, B:66:0x00c1, B:67:0x00c7, B:69:0x00d3, B:72:0x00d6, B:73:0x00d7, B:74:0x00d8, B:76:0x00e0, B:77:0x00e7, B:79:0x00ef, B:80:0x00f6, B:82:0x00fe, B:83:0x0105, B:85:0x010d, B:86:0x0113, B:88:0x011f, B:91:0x0122, B:92:0x0123, B:93:0x0124, B:94:0x0127, B:87:0x0114, B:68:0x00c8, B:58:0x00a9, B:7:0x000d, B:48:0x008a, B:23:0x0047, B:25:0x004b, B:28:0x0052, B:38:0x006f), top: B:113:0x0004, inners: #0, #1, #2, #3, #4, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00fe A[Catch: all -> 0x0129, TryCatch #7 {, blocks: (B:4:0x0004, B:6:0x000c, B:8:0x0014, B:11:0x0017, B:12:0x0018, B:13:0x0019, B:15:0x0026, B:16:0x002b, B:18:0x0033, B:19:0x003c, B:21:0x0044, B:22:0x0046, B:29:0x0055, B:32:0x0058, B:33:0x0059, B:34:0x005a, B:36:0x006c, B:37:0x006e, B:39:0x0076, B:42:0x0079, B:43:0x007a, B:44:0x007b, B:46:0x0083, B:47:0x0089, B:49:0x0095, B:52:0x0098, B:53:0x0099, B:54:0x009a, B:56:0x00a2, B:57:0x00a8, B:59:0x00b4, B:62:0x00b7, B:63:0x00b8, B:64:0x00b9, B:66:0x00c1, B:67:0x00c7, B:69:0x00d3, B:72:0x00d6, B:73:0x00d7, B:74:0x00d8, B:76:0x00e0, B:77:0x00e7, B:79:0x00ef, B:80:0x00f6, B:82:0x00fe, B:83:0x0105, B:85:0x010d, B:86:0x0113, B:88:0x011f, B:91:0x0122, B:92:0x0123, B:93:0x0124, B:94:0x0127, B:87:0x0114, B:68:0x00c8, B:58:0x00a9, B:7:0x000d, B:48:0x008a, B:23:0x0047, B:25:0x004b, B:28:0x0052, B:38:0x006f), top: B:113:0x0004, inners: #0, #1, #2, #3, #4, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x010d A[Catch: all -> 0x0129, TryCatch #7 {, blocks: (B:4:0x0004, B:6:0x000c, B:8:0x0014, B:11:0x0017, B:12:0x0018, B:13:0x0019, B:15:0x0026, B:16:0x002b, B:18:0x0033, B:19:0x003c, B:21:0x0044, B:22:0x0046, B:29:0x0055, B:32:0x0058, B:33:0x0059, B:34:0x005a, B:36:0x006c, B:37:0x006e, B:39:0x0076, B:42:0x0079, B:43:0x007a, B:44:0x007b, B:46:0x0083, B:47:0x0089, B:49:0x0095, B:52:0x0098, B:53:0x0099, B:54:0x009a, B:56:0x00a2, B:57:0x00a8, B:59:0x00b4, B:62:0x00b7, B:63:0x00b8, B:64:0x00b9, B:66:0x00c1, B:67:0x00c7, B:69:0x00d3, B:72:0x00d6, B:73:0x00d7, B:74:0x00d8, B:76:0x00e0, B:77:0x00e7, B:79:0x00ef, B:80:0x00f6, B:82:0x00fe, B:83:0x0105, B:85:0x010d, B:86:0x0113, B:88:0x011f, B:91:0x0122, B:92:0x0123, B:93:0x0124, B:94:0x0127, B:87:0x0114, B:68:0x00c8, B:58:0x00a9, B:7:0x000d, B:48:0x008a, B:23:0x0047, B:25:0x004b, B:28:0x0052, B:38:0x006f), top: B:113:0x0004, inners: #0, #1, #2, #3, #4, #5, #6 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public CounterConfiguration(com.yandex.metrica.b r5, @androidx.annotation.NonNull com.yandex.metrica.CounterConfiguration.b r6) {
        /*
            Method dump skipped, instruction units count: 300
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.metrica.CounterConfiguration.<init>(com.yandex.metrica.b, com.yandex.metrica.CounterConfiguration$b):void");
    }

    @VisibleForTesting
    public CounterConfiguration(ContentValues contentValues) {
        this.a = contentValues;
        k();
    }
}
