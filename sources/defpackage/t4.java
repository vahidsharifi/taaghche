package defpackage;

import android.os.CountDownTimer;

/* JADX INFO: loaded from: classes3.dex */
public final class t4 extends CountDownTimer {
    public final /* synthetic */ u4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t4(long j, u4 u4Var) {
        super(j, 1000L);
        this.a = u4Var;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        this.a.a.w();
        CountDownTimer countDownTimer = this.a.b;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j) {
    }
}
