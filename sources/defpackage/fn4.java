package defpackage;

import android.os.Process;
import com.google.android.gms.measurement.internal.zzji;
import com.google.android.gms.measurement.internal.zzjj;

/* JADX INFO: loaded from: classes2.dex */
public final class fn4 implements Runnable {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ fn4(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                zzjj zzjjVar = ((zzji) this.b).c;
                zzjjVar.d = null;
                zzjjVar.h();
                break;
            default:
                Process.setThreadPriority(10);
                ((Runnable) this.b).run();
                break;
        }
    }
}
