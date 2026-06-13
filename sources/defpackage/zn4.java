package defpackage;

import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.internal.zact;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.zav;
import com.google.android.gms.measurement.internal.zzdz;
import com.google.android.gms.measurement.internal.zzgk;
import com.google.android.gms.measurement.internal.zzjj;
import com.google.android.gms.measurement.internal.zzp;
import com.google.android.gms.signin.SignInOptions;
import com.google.android.gms.signin.internal.zak;
import com.google.android.gms.signin.zae;
import com.google.android.gms.tasks.RuntimeExecutionException;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskExecutors;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zn4 implements Runnable {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;

    public /* synthetic */ zn4(Object obj, Object obj2, int i) {
        this.a = i;
        this.c = obj;
        this.b = obj2;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ig4 ig4Var = (ig4) this.b;
                IBinder iBinder = (IBinder) this.c;
                synchronized (ig4Var) {
                    int i = 0;
                    try {
                        if (iBinder == null) {
                            ig4Var.a(0, "Null service connection");
                        } else {
                            try {
                                ig4Var.c = new kr4(iBinder);
                                ig4Var.a = 2;
                                ig4Var.f.b.execute(new qm4(ig4Var, i));
                            } catch (RemoteException e) {
                                ig4Var.a(0, e.getMessage());
                            }
                        }
                    } finally {
                    }
                }
                return;
            case 1:
                zact zactVar = (zact) this.c;
                zak zakVar = (zak) this.b;
                Api.AbstractClientBuilder<? extends zae, SignInOptions> abstractClientBuilder = zact.h;
                ConnectionResult connectionResultZaa = zakVar.zaa();
                if (connectionResultZaa.isSuccess()) {
                    zav zavVar = (zav) Preconditions.checkNotNull(zakVar.zab());
                    ConnectionResult connectionResultZaa2 = zavVar.zaa();
                    if (!connectionResultZaa2.isSuccess()) {
                        String strValueOf = String.valueOf(connectionResultZaa2);
                        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(strValueOf), new Exception());
                        zactVar.g.zae(connectionResultZaa2);
                        zactVar.f.disconnect();
                        return;
                    }
                    zactVar.g.zaf(zavVar.zab(), zactVar.d);
                } else {
                    zactVar.g.zae(connectionResultZaa);
                }
                zactVar.f.disconnect();
                return;
            case 2:
                ((zzgk) this.c).a.a();
                ((zzgk) this.c).a.k((zzp) this.b);
                return;
            case 3:
                zzjj zzjjVar = (zzjj) this.c;
                zzdz zzdzVar = zzjjVar.d;
                if (zzdzVar == null) {
                    s6.e(zzjjVar.a, "Discarding data. Failed to send app launch");
                    return;
                }
                try {
                    Preconditions.checkNotNull((zzp) this.b);
                    zzdzVar.zzj((zzp) this.b);
                    ((zzjj) this.c).a.zzi().zzm();
                    ((zzjj) this.c).c(zzdzVar, null, (zzp) this.b);
                    ((zzjj) this.c).i();
                    return;
                } catch (RemoteException e2) {
                    ((zzjj) this.c).a.zzay().zzd().zzb("Failed to send app launch to the service", e2);
                    return;
                }
            default:
                try {
                    Task taskThen = ((rr4) this.c).b.then((TResult) ((Task) this.b).getResult());
                    if (taskThen == null) {
                        ((rr4) this.c).onFailure(new NullPointerException("Continuation returned null"));
                        return;
                    }
                    ps4 ps4Var = TaskExecutors.a;
                    taskThen.addOnSuccessListener(ps4Var, (rr4) this.c);
                    taskThen.addOnFailureListener(ps4Var, (rr4) this.c);
                    taskThen.addOnCanceledListener(ps4Var, (rr4) this.c);
                    return;
                } catch (RuntimeExecutionException e3) {
                    if (e3.getCause() instanceof Exception) {
                        ((rr4) this.c).onFailure((Exception) e3.getCause());
                        return;
                    } else {
                        ((rr4) this.c).onFailure(e3);
                        return;
                    }
                } catch (CancellationException unused) {
                    ((rr4) this.c).onCanceled();
                    return;
                } catch (Exception e4) {
                    ((rr4) this.c).onFailure(e4);
                    return;
                }
        }
    }

    public zn4(ig4 ig4Var, IBinder iBinder) {
        this.a = 0;
        this.b = ig4Var;
        this.c = iBinder;
    }
}
