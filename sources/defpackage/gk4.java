package defpackage;

import android.os.Bundle;
import com.google.android.gms.measurement.internal.zzhv;

/* JADX INFO: loaded from: classes2.dex */
public final class gk4 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Bundle d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ String h = null;
    public final /* synthetic */ zzhv i;

    public gk4(zzhv zzhvVar, String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3) {
        this.i = zzhvVar;
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = bundle;
        this.e = z;
        this.f = z2;
        this.g = z3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.i.e(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h);
    }
}
