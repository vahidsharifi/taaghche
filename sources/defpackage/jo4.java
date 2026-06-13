package defpackage;

import android.os.Bundle;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzat;
import com.google.android.gms.measurement.internal.zzkn;

/* JADX INFO: loaded from: classes2.dex */
public final class jo4 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ Bundle b;
    public final /* synthetic */ or3 c;

    public jo4(or3 or3Var, String str, Bundle bundle) {
        this.c = or3Var;
        this.a = str;
        this.b = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((zzkn) this.c.a).e((zzat) Preconditions.checkNotNull(((zzkn) this.c.a).zzv().U(this.a, "_err", this.b, TtmlNode.TEXT_EMPHASIS_AUTO, ((zzkn) this.c.a).zzav().currentTimeMillis(), false)), this.a);
    }
}
