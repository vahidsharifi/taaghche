package com.google.android.exoplayer2;

import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.util.ListenerSet;
import com.google.android.exoplayer2.video.VideoSize;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x implements ListenerSet.Event {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ x(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.a) {
            case 0:
                ExoPlayerImpl.lambda$updatePlaybackInfo$26((PlaybackInfo) this.b, (Player.Listener) obj);
                break;
            default:
                ((Player.Listener) obj).onVideoSizeChanged((VideoSize) this.b);
                break;
        }
    }
}
