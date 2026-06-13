package defpackage;

import android.net.Uri;
import android.os.Bundle;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor;
import com.google.android.exoplayer2.offline.DownloadHelper;
import com.google.android.exoplayer2.trackselection.TrackSelector;
import com.google.android.exoplayer2.util.ListenerSet;
import com.google.android.exoplayer2.video.ColorInfo;
import defpackage.p62;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k80 implements s80, ListenerSet.Event, Bundleable.Creator, ExtractorsFactory, TrackSelector.InvalidationListener, p62.d {
    public static final /* synthetic */ k80 b = new k80(1);
    public static final /* synthetic */ k80 c = new k80(2);
    public static final /* synthetic */ k80 d = new k80(3);
    public static final /* synthetic */ k80 e = new k80(4);
    public static final /* synthetic */ k80 f = new k80(5);
    public static final /* synthetic */ k80 g = new k80(6);
    public final /* synthetic */ int a;

    public /* synthetic */ k80(int i) {
        this.a = i;
    }

    @Override // p62.d
    public final void b(Object obj) {
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    public final Extractor[] createExtractors() {
        return FragmentedMp4Extractor.lambda$static$0();
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    public final /* synthetic */ Extractor[] createExtractors(Uri uri, Map map) {
        return tw0.a(this, uri, map);
    }

    @Override // com.google.android.exoplayer2.Bundleable.Creator
    public final Bundleable fromBundle(Bundle bundle) {
        switch (this.a) {
            case 2:
                return Timeline.Period.fromBundle(bundle);
            default:
                return ColorInfo.lambda$static$0(bundle);
        }
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public final void invoke(Object obj) {
        ((Player.Listener) obj).onRenderedFirstFrame();
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelector.InvalidationListener
    public final void onTrackSelectionsInvalidated() {
        DownloadHelper.lambda$new$2();
    }
}
