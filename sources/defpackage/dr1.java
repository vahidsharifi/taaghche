package defpackage;

import android.widget.Toast;
import defpackage.xq1;
import ir.mservices.mybook.core.MainActivity;
import ir.taaghche.player.service.AudioPlayerService;

/* JADX INFO: loaded from: classes2.dex */
public final class dr1 implements dk2 {
    public final /* synthetic */ xq1.h a;

    public dr1(xq1.h hVar) {
        this.a = hVar;
    }

    @Override // defpackage.dk2
    public final void b(String str) {
        MainActivity mainActivity = this.a.y;
        mainActivity.getClass();
        mainActivity.U(null, str, null, null);
        MainActivity mainActivity2 = this.a.y;
        mainActivity2.getClass();
        mainActivity2.Y();
    }

    @Override // defpackage.dk2
    public final void c(String str) {
        Toast.makeText(this.a.y, str, 0).show();
        qk2.x(-this.a.s.getId(), this.a.y);
        xq1.h hVar = this.a;
        ((he0) hVar.p.c).J(hVar.s, new cr1(this));
        AudioPlayerService audioPlayerService = this.a.y.M;
        kb.c(audioPlayerService);
        if (audioPlayerService.r()) {
            AudioPlayerService audioPlayerService2 = this.a.y.M;
            kb.c(audioPlayerService2);
            if (audioPlayerService2.l.getId() == this.a.s.getId()) {
                this.a.y.j0();
            }
        }
        this.a.y.Y();
        this.a.dismissAllowingStateLoss();
    }
}
