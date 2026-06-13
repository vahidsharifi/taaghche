package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.os.SystemClock;
import defpackage.jc0;
import defpackage.w10;
import ir.mservices.mybook.adapters.checkInBox.CheckInTimerViewHolder;
import ir.mservices.presentation.components.countDown.CountdownView;

/* JADX INFO: loaded from: classes2.dex */
public final class t00 extends AnimatorListenerAdapter {
    public final /* synthetic */ v10 a;
    public final /* synthetic */ w00 b;

    public class a implements w10.a {
        public a() {
        }
    }

    public t00(w00 w00Var, v10 v10Var) {
        this.b = w00Var;
        this.a = v10Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        long j;
        CheckInTimerViewHolder checkInTimerViewHolder = this.b.S.checkInTimer;
        v10 v10Var = this.a;
        a aVar = new a();
        int i = 0;
        if (checkInTimerViewHolder.b != null && v10Var.remainingSeconds != null) {
            if (ma0.m(v10Var.buttonText) || v10Var.getDestination().type == 0) {
                checkInTimerViewHolder.d.setVisibility(8);
            } else {
                checkInTimerViewHolder.d.setVisibility(0);
                checkInTimerViewHolder.d.setText(v10Var.buttonText);
            }
            if (ma0.m(v10Var.coupon)) {
                checkInTimerViewHolder.e.setVisibility(8);
            } else {
                checkInTimerViewHolder.e.setVisibility(0);
            }
            CountdownView countdownView = checkInTimerViewHolder.b;
            long j2 = Long.parseLong(v10Var.remainingSeconds) * 1000;
            countdownView.getClass();
            if (j2 > 0) {
                ir.mservices.presentation.components.countDown.a aVar2 = countdownView.b;
                if (aVar2 != null) {
                    synchronized (aVar2) {
                        aVar2.d = true;
                        aVar2.e.removeMessages(1);
                    }
                    countdownView.b = null;
                }
                if (countdownView.a.j) {
                    countdownView.b(j2);
                    j = 10;
                } else {
                    j = 1000;
                }
                ir.mservices.presentation.components.countDown.a aVar3 = new ir.mservices.presentation.components.countDown.a(countdownView, j2, j);
                countdownView.b = aVar3;
                synchronized (aVar3) {
                    long j3 = aVar3.a;
                    synchronized (aVar3) {
                        aVar3.d = false;
                        if (j3 <= 0) {
                            aVar3.a();
                        } else {
                            aVar3.c = SystemClock.elapsedRealtime() + j3;
                            jc0.a aVar4 = aVar3.e;
                            aVar4.sendMessage(aVar4.obtainMessage(1));
                        }
                    }
                }
            }
            checkInTimerViewHolder.c.setText(String.format("آخرین هدیه شما: \n%s", tf3.b(v10Var.lastPrize)));
            checkInTimerViewHolder.d.setOnClickListener(new kg3(aVar, 1));
            checkInTimerViewHolder.e.setOnClickListener(new x10(aVar, i));
            checkInTimerViewHolder.b.setOnCountdownEndListener(new g6(aVar));
        }
        this.b.S.checkInTimer.setVisibility(0);
    }
}
