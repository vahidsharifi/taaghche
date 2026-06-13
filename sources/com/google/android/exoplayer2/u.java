package com.google.android.exoplayer2;

import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.util.FlagSet;
import com.google.android.exoplayer2.util.ListenerSet;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u implements ListenerSet.IterationFinishedEvent, ListenerSet.Event {
    public final /* synthetic */ Object a;

    public /* synthetic */ u(Object obj) {
        this.a = obj;
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public final void invoke(Object obj) {
        ExoPlayerImpl.lambda$updatePlaybackInfo$21((PlaybackInfo) this.a, (Player.Listener) obj);
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.IterationFinishedEvent
    public final void invoke(Object obj, FlagSet flagSet) {
        ((ExoPlayerImpl) this.a).lambda$new$0((Player.Listener) obj, flagSet);
    }
}
