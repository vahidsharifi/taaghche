package defpackage;

import android.content.Context;
import android.os.CountDownTimer;

/* JADX INFO: loaded from: classes3.dex */
public final class nt {
    public final Context a;
    public a b;
    public CountDownTimer c;

    public interface a {
        void E(long j);

        void p0();
    }

    public static final class b extends CountDownTimer {
        public final /* synthetic */ a a;
        public final /* synthetic */ nt b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j, a aVar, nt ntVar) {
            super(j, 1000L);
            this.a = aVar;
            this.b = ntVar;
        }

        @Override // android.os.CountDownTimer
        public final void onFinish() {
            this.a.p0();
            this.b.a();
            Context context = this.b.a;
            kb.f(context, "context");
            context.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).edit().putBoolean("CdTimerActiveKey", false).apply();
        }

        @Override // android.os.CountDownTimer
        public final void onTick(long j) {
            this.a.E(j);
            Context context = this.b.a;
            kb.f(context, "context");
            context.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).edit().putLong("CdTimerValueKey", j).apply();
        }
    }

    public nt(Context context) {
        this.a = context;
    }

    public final void a() {
        CountDownTimer countDownTimer = this.c;
        if (countDownTimer != null) {
            if (countDownTimer == null) {
                kb.m("cdTimer");
                throw null;
            }
            countDownTimer.cancel();
            Context context = this.a;
            kb.f(context, "context");
            context.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).edit().putLong("CdTimerValueKey", 0L).apply();
        }
    }

    public final void b(long j, a aVar) {
        this.b = aVar;
        CountDownTimer countDownTimerStart = new b(j, aVar, this).start();
        kb.e(countDownTimerStart, "fun setCDTimer(timeMilli…}\n        }.start()\n    }");
        this.c = countDownTimerStart;
    }
}
