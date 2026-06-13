package defpackage;

import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class gz1 extends b72<uc2> {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ jp b;
    public final /* synthetic */ boolean c = false;
    public final /* synthetic */ MainActivity d;

    public gz1(MainActivity mainActivity, boolean z, jp jpVar) {
        this.d = mainActivity;
        this.a = z;
        this.b = jpVar;
    }

    @Override // defpackage.b72
    public final void a(String str) {
        this.d.Y();
        if (str != null) {
            this.d.U(null, str, null, null);
        }
    }

    @Override // defpackage.b72
    public final void b(uc2 uc2Var) {
        uc2 uc2Var2 = uc2Var;
        this.d.Y();
        if (uc2Var2 == null) {
            d.c(this.d, R.string.server_error, null, null, null);
            return;
        }
        if (this.a) {
            this.b.swapSampleAudioFiles(uc2Var2.tracks);
        } else {
            this.b.swapAudioFilesOnLocal(uc2Var2.tracks);
            this.b.swapServerAudioFiles(uc2Var2.tracks);
        }
        this.d.G0(this.b);
    }
}
