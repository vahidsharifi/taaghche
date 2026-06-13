package defpackage;

import com.google.android.gms.common.ConnectionResult;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class sb3<T> extends ob3<T> {
    public final Callable<? extends T> a = new Callable() { // from class: q63
        @Override // java.util.concurrent.Callable
        public final Object call() {
            boolean z;
            try {
                Socket socket = new Socket();
                socket.connect(new InetSocketAddress("8.8.8.8", 53), ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED);
                socket.close();
                z = true;
            } catch (IOException unused) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    };

    @Override // defpackage.ob3
    public final void b(wb3<? super T> wb3Var) {
        a03 a03Var = new a03(a51.a);
        wb3Var.a(a03Var);
        if (a03Var.a()) {
            return;
        }
        try {
            T tCall = this.a.call();
            jk2.o(tCall, "The callable returned a null value");
            if (a03Var.a()) {
                return;
            }
            wb3Var.onSuccess(tCall);
        } catch (Throwable th) {
            ic.m(th);
            if (a03Var.a()) {
                j03.b(th);
            } else {
                wb3Var.onError(th);
            }
        }
    }
}
