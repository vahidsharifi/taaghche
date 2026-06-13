package defpackage;

import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import io.realm.l;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class xi0 implements DefaultTrackSelector.TrackInfo.Factory, l.a.b {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xi0(Object obj, Object obj2) {
        this.a = obj;
        this.b = obj2;
    }

    @Override // com.google.android.exoplayer2.trackselection.DefaultTrackSelector.TrackInfo.Factory
    public final List create(int i, TrackGroup trackGroup, int[] iArr) {
        return DefaultTrackSelector.lambda$selectTextTrack$4((DefaultTrackSelector.Parameters) this.a, (String) this.b, i, trackGroup, iArr);
    }

    @Override // io.realm.l.a.b
    public final void m() {
        l lVar = (l) this.a;
        Runnable runnable = (Runnable) this.b;
        int i = he0.f;
        lVar.close();
        if (runnable != null) {
            runnable.run();
        }
    }
}
