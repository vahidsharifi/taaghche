package defpackage;

import java.util.Timer;

/* JADX INFO: loaded from: classes3.dex */
public final class aj2 {
    public Timer a;
    public um1 b;

    public static void a(aj2 aj2Var, w31 w31Var, long j, int i) {
        jz1 jz1Var;
        if ((i & 2) != 0) {
            fi0 fi0Var = ql0.a;
            jz1Var = lz1.a;
        } else {
            jz1Var = null;
        }
        long j2 = (i & 4) != 0 ? 1000L : 0L;
        long j3 = (i & 8) != 0 ? 0L : j;
        aj2Var.getClass();
        kb.f(jz1Var, "dispatcher");
        if (aj2Var.a == null) {
            Timer timer = new Timer();
            aj2Var.a = timer;
            timer.scheduleAtFixedRate(new zi2(aj2Var, jz1Var, w31Var), j3, j2);
        }
    }

    public final void b() {
        Timer timer = this.a;
        if (timer != null) {
            if (timer != null) {
                timer.cancel();
            }
            Timer timer2 = this.a;
            if (timer2 != null) {
                timer2.purge();
            }
            um1 um1Var = this.b;
            if (um1Var != null) {
                um1Var.a(null);
            }
            this.a = null;
        }
    }
}
