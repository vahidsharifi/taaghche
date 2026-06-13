package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import org.greenrobot.eventbus.EventBusException;

/* JADX INFO: loaded from: classes3.dex */
public final class l81 extends Handler {
    public final p03 a;
    public final int b;
    public final lt0 c;
    public boolean d;

    public l81(lt0 lt0Var, Looper looper) {
        super(looper);
        this.c = lt0Var;
        this.b = 10;
        this.a = new p03();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            do {
                yf2 yf2VarB = this.a.b();
                if (yf2VarB == null) {
                    synchronized (this) {
                        yf2VarB = this.a.b();
                        if (yf2VarB == null) {
                            return;
                        }
                    }
                }
                this.c.c(yf2VarB);
            } while (SystemClock.uptimeMillis() - jUptimeMillis < this.b);
            if (!sendMessage(obtainMessage())) {
                throw new EventBusException("Could not send handler message");
            }
            this.d = true;
        } finally {
            this.d = false;
        }
    }
}
