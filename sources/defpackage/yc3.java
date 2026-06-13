package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public final class yc3 {
    public static yc3 b;

    @NonNull
    public final Object a = new Object();

    public class a implements Handler.Callback {
        public a() {
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(@NonNull Message message) {
            if (message.what != 0) {
                return false;
            }
            yc3 yc3Var = yc3.this;
            b bVar = (b) message.obj;
            synchronized (yc3Var.a) {
                if (bVar == null) {
                    bVar.getClass();
                    throw null;
                }
            }
            return true;
        }
    }

    public static class b {
    }

    public yc3() {
        new Handler(Looper.getMainLooper(), new a());
    }
}
