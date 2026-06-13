package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes3.dex */
public final class i81 extends j81 {
    private volatile i81 _immediate;
    public final Handler a;
    public final String b;
    public final boolean c;
    public final i81 d;

    public static final class a implements Runnable {
        public final /* synthetic */ tu a;
        public final /* synthetic */ i81 b;

        public a(tu tuVar, i81 i81Var) {
            this.a = tuVar;
            this.b = i81Var;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.h(this.b);
        }
    }

    public static final class b extends fp1 implements y31<Throwable, jq3> {
        public final /* synthetic */ Runnable b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Runnable runnable) {
            super(1);
            this.b = runnable;
        }

        @Override // defpackage.y31
        public final jq3 invoke(Throwable th) {
            i81.this.a.removeCallbacks(this.b);
            return jq3.a;
        }
    }

    public i81(Handler handler, String str, boolean z) {
        super(null);
        this.a = handler;
        this.b = str;
        this.c = z;
        this._immediate = z ? this : null;
        i81 i81Var = this._immediate;
        if (i81Var == null) {
            i81Var = new i81(handler, str, true);
            this._immediate = i81Var;
        }
        this.d = i81Var;
    }

    @Override // defpackage.jz1
    public final jz1 N() {
        return this.d;
    }

    @Override // defpackage.hj0
    public final void b(long j, tu<? super jq3> tuVar) {
        a aVar = new a(tuVar, this);
        Handler handler = this.a;
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (!handler.postDelayed(aVar, j)) {
            b0(((uu) tuVar).e, aVar);
        } else {
            ((uu) tuVar).i(new b(aVar));
        }
    }

    public final void b0(qa0 qa0Var, Runnable runnable) {
        l.c(qa0Var, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        ql0.c.dispatch(qa0Var, runnable);
    }

    @Override // defpackage.ta0
    public final void dispatch(qa0 qa0Var, Runnable runnable) {
        if (this.a.post(runnable)) {
            return;
        }
        b0(qa0Var, runnable);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof i81) && ((i81) obj).a == this.a;
    }

    public final int hashCode() {
        return System.identityHashCode(this.a);
    }

    @Override // defpackage.ta0
    public final boolean isDispatchNeeded(qa0 qa0Var) {
        return (this.c && kb.a(Looper.myLooper(), this.a.getLooper())) ? false : true;
    }

    @Override // defpackage.jz1, defpackage.ta0
    public final String toString() {
        String strZ = Z();
        if (strZ != null) {
            return strZ;
        }
        String string = this.b;
        if (string == null) {
            string = this.a.toString();
        }
        return this.c ? th3.a(string, ".immediate") : string;
    }
}
