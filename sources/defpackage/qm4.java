package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.cloudmessaging.zza;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.internal.zact;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qm4 implements Runnable {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ qm4(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.ArrayDeque, java.util.Queue<ur4<?>>] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.ArrayDeque, java.util.Queue<ur4<?>>] */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ig4 ig4Var = (ig4) this.b;
                while (true) {
                    synchronized (ig4Var) {
                        if (ig4Var.a != 2) {
                            return;
                        }
                        if (ig4Var.d.isEmpty()) {
                            ig4Var.c();
                            return;
                        }
                        ur4<?> ur4Var = (ur4) ig4Var.d.poll();
                        ig4Var.e.put(ur4Var.a, ur4Var);
                        ig4Var.f.b.schedule(new xo4(ig4Var, ur4Var), 30L, TimeUnit.SECONDS);
                        if (Log.isLoggable("MessengerIpcClient", 3)) {
                            new StringBuilder(String.valueOf(ur4Var).length() + 8);
                        }
                        Context context = ig4Var.f.a;
                        Messenger messenger = ig4Var.b;
                        Message messageObtain = Message.obtain();
                        messageObtain.what = ur4Var.c;
                        messageObtain.arg1 = ur4Var.a;
                        messageObtain.replyTo = messenger;
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("oneWay", ur4Var.d());
                        bundle.putString("pkg", context.getPackageName());
                        bundle.putBundle("data", ur4Var.d);
                        messageObtain.setData(bundle);
                        try {
                            kr4 kr4Var = ig4Var.c;
                            Messenger messenger2 = kr4Var.a;
                            if (messenger2 != null) {
                                messenger2.send(messageObtain);
                            } else {
                                zza zzaVar = kr4Var.b;
                                if (zzaVar == null) {
                                    throw new IllegalStateException("Both messengers are null");
                                }
                                zzaVar.zza(messageObtain);
                            }
                        } catch (RemoteException e) {
                            ig4Var.a(2, e.getMessage());
                        }
                    }
                }
                break;
            default:
                ((zact) this.b).g.zae(new ConnectionResult(4));
                return;
        }
    }
}
