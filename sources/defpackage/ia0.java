package defpackage;

import android.os.Bundle;
import android.view.ViewGroup;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.TracksInfo;
import com.google.android.exoplayer2.util.ListenerSet;
import com.google.android.gms.tasks.OnFailureListener;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ia0 implements s80, sz2, ListenerSet.Event, Bundleable.Creator, OnFailureListener {
    public static final /* synthetic */ ia0 a = new ia0();
    public static final /* synthetic */ ia0 b = new ia0();
    public static final /* synthetic */ ia0 c = new ia0();
    public static final /* synthetic */ ia0 d = new ia0();

    @Override // defpackage.sz2
    public final a70 d(ViewGroup viewGroup) {
        return new rz0(viewGroup);
    }

    @Override // com.google.android.exoplayer2.Bundleable.Creator
    public final Bundleable fromBundle(Bundle bundle) {
        return TracksInfo.lambda$static$0(bundle);
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public final void invoke(Object obj) {
        ((Player.Listener) obj).onSeekProcessed();
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        int i = w00.a0;
    }
}
