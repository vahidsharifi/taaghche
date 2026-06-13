package defpackage;

import android.os.Process;
import androidx.annotation.GuardedBy;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.a;
import com.google.android.gms.measurement.internal.zzdw;
import com.google.android.gms.measurement.internal.zzfp;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public final class jh4 extends Thread {
    public final Object a;
    public final BlockingQueue<a<?>> b;

    @GuardedBy("threadLifeCycleLock")
    public boolean c = false;
    public final /* synthetic */ zzfp d;

    public jh4(zzfp zzfpVar, String str, BlockingQueue<a<?>> blockingQueue) {
        this.d = zzfpVar;
        Preconditions.checkNotNull(str);
        Preconditions.checkNotNull(blockingQueue);
        this.a = new Object();
        this.b = blockingQueue;
        setName(str);
    }

    public final void a() {
        synchronized (this.d.i) {
            try {
                if (!this.c) {
                    this.d.j.release();
                    this.d.i.notifyAll();
                    zzfp zzfpVar = this.d;
                    if (this == zzfpVar.c) {
                        zzfpVar.c = null;
                    } else if (this == zzfpVar.d) {
                        zzfpVar.d = null;
                    } else {
                        zzfpVar.a.zzay().zzd().zza("Current scheduler thread is neither worker nor network");
                    }
                    this.c = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(InterruptedException interruptedException) {
        this.d.a.zzay().zzk().zzb(String.valueOf(getName()).concat(" was interrupted"), interruptedException);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z = false;
        while (!z) {
            try {
                this.d.j.acquire();
                z = true;
            } catch (InterruptedException e) {
                b(e);
            }
        }
        try {
            int threadPriority = Process.getThreadPriority(Process.myTid());
            while (true) {
                a<?> aVarPoll = this.b.poll();
                if (aVarPoll == null) {
                    synchronized (this.a) {
                        try {
                            if (this.b.peek() == null) {
                                zzfp zzfpVar = this.d;
                                AtomicLong atomicLong = zzfp.k;
                                zzfpVar.getClass();
                                this.a.wait(30000L);
                            }
                        } catch (InterruptedException e2) {
                            b(e2);
                        } finally {
                        }
                    }
                    synchronized (this.d.i) {
                        if (this.b.peek() == null) {
                            break;
                        }
                    }
                } else {
                    Process.setThreadPriority(true != aVarPoll.b ? 10 : threadPriority);
                    aVarPoll.run();
                }
            }
            if (this.d.a.zzf().zzs(null, zzdw.zzak)) {
                a();
            }
        } finally {
            a();
        }
    }
}
