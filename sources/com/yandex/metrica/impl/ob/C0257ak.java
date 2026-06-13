package com.yandex.metrica.impl.ob;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.SparseArray;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ak, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"NewApi"})
public class C0257ak implements Ck<Yj> {

    @SuppressLint({"InlineApi"})
    private static final SparseArray<String> d = new a();

    @NonNull
    private final C0559mk a;

    @NonNull
    private final InterfaceC0478je b;

    @NonNull
    private final InterfaceC0478je c;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ak$a */
    public class a extends SparseArray<String> {
        public a() {
            put(0, null);
            put(7, "1xRTT");
            put(4, "CDMA");
            put(2, "EDGE");
            put(14, "eHRPD");
            put(5, "EVDO rev.0");
            put(6, "EVDO rev.A");
            put(12, "EVDO rev.B");
            put(1, "GPRS");
            put(8, "HSDPA");
            put(10, "HSPA");
            put(15, "HSPA+");
            put(9, "HSUPA");
            put(11, "iDen");
            put(3, "UMTS");
            put(12, "EVDO rev.B");
            put(14, "eHRPD");
            put(13, "LTE");
            put(15, "HSPA+");
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ak$b */
    public class b implements InterfaceC0478je {
        public final /* synthetic */ C0454ie a;

        public b(C0257ak c0257ak, C0454ie c0454ie) {
            this.a = c0454ie;
        }

        @Override // com.yandex.metrica.impl.ob.InterfaceC0478je
        public boolean a(@NonNull Context context) {
            this.a.getClass();
            return false;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ak$c */
    public class c implements InterfaceC0478je {
        public final /* synthetic */ C0454ie a;

        public c(C0257ak c0257ak, C0454ie c0454ie) {
            this.a = c0454ie;
        }

        @Override // com.yandex.metrica.impl.ob.InterfaceC0478je
        public boolean a(@NonNull Context context) {
            return this.a.b(context);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ak$d */
    public class d implements InterfaceC0478je {
        public final /* synthetic */ C0454ie a;

        public d(C0257ak c0257ak, C0454ie c0454ie) {
            this.a = c0454ie;
        }

        @Override // com.yandex.metrica.impl.ob.InterfaceC0478je
        public boolean a(@NonNull Context context) {
            return this.a.a(context);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ak$e */
    public class e implements InterfaceC0478je {
        public e(C0257ak c0257ak) {
        }

        @Override // com.yandex.metrica.impl.ob.InterfaceC0478je
        public boolean a(@NonNull Context context) {
            return true;
        }
    }

    public C0257ak(@NonNull C0559mk c0559mk, @NonNull C0454ie c0454ie) {
        this.a = c0559mk;
        if (U2.a(29)) {
            this.b = new b(this, c0454ie);
            this.c = new c(this, c0454ie);
        } else {
            this.b = new d(this, c0454ie);
            this.c = new e(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ca  */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object b() {
        /*
            Method dump skipped, instruction units count: 290
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.metrica.impl.ob.C0257ak.b():java.lang.Object");
    }
}
