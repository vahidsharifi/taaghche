package defpackage;

import java.util.TimerTask;

/* JADX INFO: loaded from: classes3.dex */
public final class zi2 extends TimerTask {
    public final /* synthetic */ aj2 a;
    public final /* synthetic */ qa0 b;
    public final /* synthetic */ w31<jq3> c;

    @ie0(c = "ir.taaghche.player.timer.PlayerIntervalTimer$startIntervalTimer$1$run$1", f = "PlayerIntervalTimer.kt", l = {}, m = "invokeSuspend")
    public static final class a extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
        public final /* synthetic */ w31<jq3> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(w31<jq3> w31Var, x90<? super a> x90Var) {
            super(2, x90Var);
            this.a = w31Var;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            return new a(this.a, x90Var);
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) throws Throwable {
            a aVar = (a) create(xa0Var, x90Var);
            jq3 jq3Var = jq3.a;
            aVar.invokeSuspend(jq3Var);
            return jq3Var;
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            jk2.r(obj);
            this.a.invoke();
            return jq3.a;
        }
    }

    public zi2(aj2 aj2Var, qa0 qa0Var, w31<jq3> w31Var) {
        this.a = aj2Var;
        this.b = qa0Var;
        this.c = w31Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        this.a.b = m80.f(ic.b(this.b), null, 0, new a(this.c, null), 3);
    }
}
