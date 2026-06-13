package defpackage;

import android.content.ComponentName;
import com.google.android.gms.internal.measurement.zzcf;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import com.google.android.gms.measurement.internal.zzji;
import com.google.android.gms.measurement.internal.zzjj;

/* JADX INFO: loaded from: classes2.dex */
public final class dn4 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ dn4(Object obj, Object obj2, int i) {
        this.a = i;
        this.c = obj;
        this.b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                zzjj.l(((zzji) this.c).c, (ComponentName) this.b);
                break;
            default:
                ((AppMeasurementDynamiteService) this.c).a.zzv().zzO((zzcf) this.b, ((AppMeasurementDynamiteService) this.c).a.zzI());
                break;
        }
    }
}
