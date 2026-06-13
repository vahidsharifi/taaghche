package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class l61 {
    public final e61 a;
    public final Handler b;
    public final List<b> c;
    public final ow2 d;
    public final yl e;
    public boolean f;
    public boolean g;
    public ew2<Bitmap> h;
    public a i;
    public boolean j;
    public a k;
    public Bitmap l;
    public yn3<Bitmap> m;
    public a n;
    public int o;
    public int p;
    public int q;

    @VisibleForTesting
    public static class a extends pc0<Bitmap> {
        public final Handler d;
        public final int e;
        public final long f;
        public Bitmap g;

        public a(Handler handler, int i, long j) {
            this.d = handler;
            this.e = i;
            this.f = j;
        }

        @Override // defpackage.mj3
        public final void e(@NonNull Object obj) {
            this.g = (Bitmap) obj;
            this.d.sendMessageAtTime(this.d.obtainMessage(1, this), this.f);
        }

        @Override // defpackage.mj3
        public final void j(@Nullable Drawable drawable) {
            this.g = null;
        }
    }

    public interface b {
        void a();
    }

    public class c implements Handler.Callback {
        public c() {
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                l61.this.b((a) message.obj);
                return true;
            }
            if (i != 2) {
                return false;
            }
            l61.this.d.k((a) message.obj);
            return false;
        }
    }

    public l61(com.bumptech.glide.a aVar, e61 e61Var, int i, int i2, yn3<Bitmap> yn3Var, Bitmap bitmap) {
        yl ylVar = aVar.a;
        ow2 ow2VarE = com.bumptech.glide.a.e(aVar.c.getBaseContext());
        ew2<Bitmap> ew2VarX = com.bumptech.glide.a.e(aVar.c.getBaseContext()).b().x(((sw2) ((sw2) sw2.x(el0.a).v()).r()).k(i, i2));
        this.c = new ArrayList();
        this.d = ow2VarE;
        Handler handler = new Handler(Looper.getMainLooper(), new c());
        this.e = ylVar;
        this.b = handler;
        this.h = ew2VarX;
        this.a = e61Var;
        c(yn3Var, bitmap);
    }

    public final void a() {
        if (!this.f || this.g) {
            return;
        }
        a aVar = this.n;
        if (aVar != null) {
            this.n = null;
            b(aVar);
            return;
        }
        this.g = true;
        long jUptimeMillis = SystemClock.uptimeMillis() + ((long) this.a.d());
        this.a.b();
        this.k = new a(this.b, this.a.e(), jUptimeMillis);
        ew2<Bitmap> ew2VarX = this.h.x(new sw2().q(new ua2(Double.valueOf(Math.random()))));
        ew2VarX.K = this.a;
        ew2VarX.M = true;
        ew2VarX.z(this.k);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.ArrayList, java.util.List<l61$b>] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.ArrayList, java.util.List<l61$b>] */
    @VisibleForTesting
    public final void b(a aVar) {
        this.g = false;
        if (this.j) {
            this.b.obtainMessage(2, aVar).sendToTarget();
            return;
        }
        if (!this.f) {
            this.n = aVar;
            return;
        }
        if (aVar.g != null) {
            Bitmap bitmap = this.l;
            if (bitmap != null) {
                this.e.a(bitmap);
                this.l = null;
            }
            a aVar2 = this.i;
            this.i = aVar;
            int size = this.c.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                } else {
                    ((b) this.c.get(size)).a();
                }
            }
            if (aVar2 != null) {
                this.b.obtainMessage(2, aVar2).sendToTarget();
            }
        }
        a();
    }

    public final void c(yn3<Bitmap> yn3Var, Bitmap bitmap) {
        jk2.f(yn3Var);
        this.m = yn3Var;
        jk2.f(bitmap);
        this.l = bitmap;
        this.h = this.h.x(new sw2().t(yn3Var, true));
        this.o = ns3.d(bitmap);
        this.p = bitmap.getWidth();
        this.q = bitmap.getHeight();
    }
}
