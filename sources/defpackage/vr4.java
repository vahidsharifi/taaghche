package defpackage;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import androidx.core.os.EnvironmentCompat;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.zzn;

/* JADX INFO: loaded from: classes.dex */
public final class vr4 implements Handler.Callback {
    public final /* synthetic */ gs4 a;

    public /* synthetic */ vr4(gs4 gs4Var) {
        this.a = gs4Var;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.HashMap, java.util.Map<android.content.ServiceConnection, android.content.ServiceConnection>] */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 0) {
            synchronized (this.a.e) {
                zzn zznVar = (zzn) message.obj;
                cr4 cr4Var = this.a.e.get(zznVar);
                if (cr4Var != null && cr4Var.a.isEmpty()) {
                    if (cr4Var.c) {
                        cr4Var.g.g.removeMessages(1, cr4Var.e);
                        gs4 gs4Var = cr4Var.g;
                        gs4Var.i.unbindService(gs4Var.f, cr4Var);
                        cr4Var.c = false;
                        cr4Var.b = 2;
                    }
                    this.a.e.remove(zznVar);
                }
            }
            return true;
        }
        if (i != 1) {
            return false;
        }
        synchronized (this.a.e) {
            zzn zznVar2 = (zzn) message.obj;
            cr4 cr4Var2 = this.a.e.get(zznVar2);
            if (cr4Var2 != null && cr4Var2.b == 3) {
                new StringBuilder(String.valueOf(zznVar2).length() + 47);
                new Exception();
                ComponentName componentName = cr4Var2.f;
                if (componentName == null) {
                    componentName = zznVar2.zzb();
                }
                if (componentName == null) {
                    String strZzd = zznVar2.zzd();
                    Preconditions.checkNotNull(strZzd);
                    componentName = new ComponentName(strZzd, EnvironmentCompat.MEDIA_UNKNOWN);
                }
                cr4Var2.onServiceDisconnected(componentName);
            }
        }
        return true;
    }
}
