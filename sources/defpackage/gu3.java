package defpackage;

import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes.dex */
public final class gu3 implements Runnable {
    public final /* synthetic */ TimerTask a;
    public final /* synthetic */ iu3 b;

    public gu3(iu3 iu3Var, TimerTask timerTask) {
        this.b = iu3Var;
        this.a = timerTask;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Timer timer = this.b.c;
            if (timer != null) {
                timer.cancel();
            }
            iu3 iu3Var = this.b;
            iu3Var.d = null;
            iu3Var.c = new Timer();
            this.b.c.scheduleAtFixedRate(this.a, 0L, 1000L);
        } catch (Exception unused) {
            int i = iu3.e;
        }
    }
}
