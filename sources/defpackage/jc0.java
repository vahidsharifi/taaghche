package defpackage;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes2.dex */
public abstract class jc0 {
    public final long a;
    public final long b;
    public long c;
    public boolean d = false;
    public a e = new a();

    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            synchronized (jc0.this) {
                jc0 jc0Var = jc0.this;
                if (jc0Var.d) {
                    return;
                }
                long jElapsedRealtime = jc0Var.c - SystemClock.elapsedRealtime();
                if (jElapsedRealtime <= 0) {
                    jc0.this.a();
                } else {
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    ((ir.mservices.presentation.components.countDown.a) jc0.this).f.b(jElapsedRealtime);
                    long jElapsedRealtime3 = (jElapsedRealtime2 + jc0.this.b) - SystemClock.elapsedRealtime();
                    while (jElapsedRealtime3 < 0) {
                        jElapsedRealtime3 += jc0.this.b;
                    }
                    sendMessageDelayed(obtainMessage(1), jElapsedRealtime3);
                }
            }
        }
    }

    public jc0(long j, long j2) {
        this.a = j2 > 1000 ? j + 15 : j;
        this.b = j2;
    }

    public abstract void a();
}
