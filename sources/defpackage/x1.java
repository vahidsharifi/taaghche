package defpackage;

import android.app.SharedElementCallback;
import androidx.core.app.ActivityCompat;
import androidx.core.app.SharedElementCallback;
import com.google.android.exoplayer2.offline.DownloadManager;
import com.google.android.exoplayer2.scheduler.RequirementsWatcher;
import defpackage.jp;
import io.realm.l;
import ir.taaghche.player.ui.fragments.audioplayer.AudioPlayerFragmentViewModel;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x1 implements SharedElementCallback.OnSharedElementsReadyListener, RequirementsWatcher.Listener, jp.a, l.a {
    public final /* synthetic */ Object a;

    public /* synthetic */ x1(Object obj) {
        this.a = obj;
    }

    @Override // io.realm.l.a
    public final void e(l lVar) {
        uu2 uu2Var = (uu2) this.a;
        int i = he0.f;
        lVar.m0(uu2.class);
        lVar.k0(uu2Var);
    }

    @Override // jp.a
    public final void onDeleteAudioFiles(zn znVar, boolean z) {
        AudioPlayerFragmentViewModel audioPlayerFragmentViewModel = (AudioPlayerFragmentViewModel) this.a;
        kb.f(audioPlayerFragmentViewModel, "this$0");
        ((he0) audioPlayerFragmentViewModel.c.c).c0(znVar);
    }

    @Override // com.google.android.exoplayer2.scheduler.RequirementsWatcher.Listener
    public final void onRequirementsStateChanged(RequirementsWatcher requirementsWatcher, int i) {
        ((DownloadManager) this.a).onRequirementsStateChanged(requirementsWatcher, i);
    }

    @Override // androidx.core.app.SharedElementCallback.OnSharedElementsReadyListener
    public final void onSharedElementsReady() {
        ActivityCompat.e.a((SharedElementCallback.OnSharedElementsReadyListener) this.a);
    }
}
