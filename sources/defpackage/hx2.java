package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
public final class hx2 {
    public boolean a;
    public final Handler b = new Handler(Looper.getMainLooper(), new a());

    public static final class a implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((xw2) message.obj).recycle();
            return true;
        }
    }

    public final synchronized void a(xw2<?> xw2Var, boolean z) {
        if (this.a || z) {
            this.b.obtainMessage(1, xw2Var).sendToTarget();
        } else {
            this.a = true;
            xw2Var.recycle();
            this.a = false;
        }
    }
}
