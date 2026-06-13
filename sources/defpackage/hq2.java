package defpackage;

import defpackage.kj3;
import ir.taaghche.player.ui.activity.AudioPlayerActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class hq2 extends kj3.l {
    public final /* synthetic */ AudioPlayerActivity a;

    public hq2(AudioPlayerActivity audioPlayerActivity) {
        this.a = audioPlayerActivity;
    }

    @Override // kj3.l
    public final void a(kj3 kj3Var) {
        b(kj3Var);
    }

    @Override // kj3.l
    public final void b(kj3 kj3Var) {
        kj3Var.b(false);
        AudioPlayerActivity audioPlayerActivity = this.a;
        kb.f(audioPlayerActivity, "context");
        audioPlayerActivity.getSharedPreferences(" ir.taaghche.readingtime.persistence.STORAGE", 0).edit().putBoolean("keyFeatureDiscoveryDisplayed", true).apply();
    }

    @Override // kj3.l
    public final void c(kj3 kj3Var) {
        kj3Var.b(true);
    }
}
