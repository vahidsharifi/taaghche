package defpackage;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import defpackage.v13;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class m81 extends v13 {
    public final Handler a;
    public final boolean b = false;

    public static final class a extends v13.c {
        public final Handler a;
        public final boolean b;
        public volatile boolean c;

        public a(Handler handler, boolean z) {
            this.a = handler;
            this.b = z;
        }

        @Override // v13.c
        @SuppressLint({"NewApi"})
        public final sl0 b(Runnable runnable, long j, TimeUnit timeUnit) {
            zp0 zp0Var = zp0.INSTANCE;
            if (runnable == null) {
                throw new NullPointerException("run == null");
            }
            if (timeUnit == null) {
                throw new NullPointerException("unit == null");
            }
            if (this.c) {
                return zp0Var;
            }
            Handler handler = this.a;
            b bVar = new b(handler, runnable);
            Message messageObtain = Message.obtain(handler, bVar);
            messageObtain.obj = this;
            if (this.b) {
                messageObtain.setAsynchronous(true);
            }
            this.a.sendMessageDelayed(messageObtain, timeUnit.toMillis(j));
            if (!this.c) {
                return bVar;
            }
            this.a.removeCallbacks(bVar);
            return zp0Var;
        }

        @Override // defpackage.sl0
        public final void dispose() {
            this.c = true;
            this.a.removeCallbacksAndMessages(this);
        }
    }

    public static final class b implements Runnable, sl0 {
        public final Handler a;
        public final Runnable b;
        public volatile boolean c;

        public b(Handler handler, Runnable runnable) {
            this.a = handler;
            this.b = runnable;
        }

        @Override // defpackage.sl0
        public final void dispose() {
            this.a.removeCallbacks(this);
            this.c = true;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.b.run();
            } catch (Throwable th) {
                j03.b(th);
            }
        }
    }

    public m81(Handler handler) {
        this.a = handler;
    }

    @Override // defpackage.v13
    public final v13.c createWorker() {
        return new a(this.a, this.b);
    }

    @Override // defpackage.v13
    @SuppressLint({"NewApi"})
    public final sl0 scheduleDirect(Runnable runnable, long j, TimeUnit timeUnit) {
        if (runnable == null) {
            throw new NullPointerException("run == null");
        }
        if (timeUnit == null) {
            throw new NullPointerException("unit == null");
        }
        Handler handler = this.a;
        b bVar = new b(handler, runnable);
        Message messageObtain = Message.obtain(handler, bVar);
        if (this.b) {
            messageObtain.setAsynchronous(true);
        }
        this.a.sendMessageDelayed(messageObtain, timeUnit.toMillis(j));
        return bVar;
    }
}
