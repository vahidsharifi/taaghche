package defpackage;

import ir.taaghche.player.service.AudioPlayerService;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class oj2 {
    public final AudioPlayerService a;
    public up2 b;
    public long c;

    public oj2(AudioPlayerService audioPlayerService) {
        kb.f(audioPlayerService, "playerService");
        this.a = audioPlayerService;
    }

    public final void a() {
        up2 up2Var = this.b;
        if (up2Var != null) {
            if (up2Var != null) {
                String str = String.format("%d:%d", Arrays.copyOf(new Object[]{Integer.valueOf(this.a.h()), Integer.valueOf(this.a.j())}, 2));
                kb.e(str, "format(format, *args)");
                up2Var.stopRecord(str, (System.currentTimeMillis() - this.c) / ((long) 1000));
            }
            oi3 oi3Var = this.a.f;
            if (oi3Var == null) {
                kb.m("appRepository");
                throw null;
            }
            ((he0) oi3Var.c).f(this.b);
            this.b = null;
            this.c = 0L;
        }
    }
}
