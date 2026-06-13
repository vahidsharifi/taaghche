package defpackage;

import android.os.Bundle;
import android.view.ViewGroup;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.util.Consumer;
import defpackage.p62;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class er implements sz2, Bundleable.Creator, Consumer, p62.d {
    public static final /* synthetic */ er a = new er();
    public static final /* synthetic */ er b = new er();
    public static final /* synthetic */ er c = new er();
    public static final /* synthetic */ er d = new er();

    @Override // com.google.android.exoplayer2.util.Consumer
    public final void accept(Object obj) {
        ((DrmSessionEventListener.EventDispatcher) obj).drmKeysRestored();
    }

    @Override // p62.d
    public final void b(Object obj) {
    }

    @Override // defpackage.sz2
    public final a70 d(ViewGroup viewGroup) {
        return new dm0(viewGroup);
    }

    @Override // com.google.android.exoplayer2.Bundleable.Creator
    public final Bundleable fromBundle(Bundle bundle) {
        return Timeline.fromBundle(bundle);
    }
}
