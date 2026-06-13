package defpackage;

import android.location.Location;
import android.os.Bundle;
import android.view.Display;
import android.view.View;
import androidx.fragment.app.FragmentKt;
import androidx.fragment.app.FragmentResultListener;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.drm.DrmSessionManagerProvider;
import com.google.android.exoplayer2.offline.DownloadHelper;
import com.google.android.exoplayer2.util.ListenerSet;
import com.google.android.exoplayer2.video.VideoFrameReleaseHelper;
import com.google.android.gms.tasks.OnSuccessListener;
import ir.mservices.mybook.checkInBox.CheckInBoxHolder;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class u21 implements FragmentResultListener, dc2, ListenerSet.Event, DrmSessionManagerProvider, VideoFrameReleaseHelper.DisplayHelper.Listener, OnSuccessListener {
    public final /* synthetic */ Object a;

    public /* synthetic */ u21(Object obj) {
        this.a = obj;
    }

    @Override // defpackage.dc2
    public final void c() {
        vt3 vt3Var = (vt3) this.a;
        View view = vt3Var.a;
        if (view.getVisibility() != 0) {
            view.setAlpha(0.0f);
        }
        float alpha = view.getAlpha();
        vt3Var.setFloatValues(alpha, 1.0f);
        vt3Var.setDuration((long) ((1.0f - alpha) * 200.0f));
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionManagerProvider
    public final DrmSessionManager get(MediaItem mediaItem) {
        return DownloadHelper.lambda$createMediaSourceInternal$6((DrmSessionManager) this.a, mediaItem);
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onSeekProcessed((AnalyticsListener.EventTime) this.a);
    }

    @Override // com.google.android.exoplayer2.video.VideoFrameReleaseHelper.DisplayHelper.Listener
    public final void onDefaultDisplayChanged(Display display) {
        ((VideoFrameReleaseHelper) this.a).updateDefaultDisplayRefreshRateParams(display);
    }

    @Override // androidx.fragment.app.FragmentResultListener
    public final void onFragmentResult(String str, Bundle bundle) {
        FragmentKt.m10setFragmentResultListener$lambda0((m41) this.a, str, bundle);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        CheckInBoxHolder checkInBoxHolder;
        w00 w00Var = (w00) this.a;
        Location location = (Location) obj;
        int i = w00.a0;
        w00Var.getClass();
        if (location == null) {
            w00Var.D = true;
            w00Var.W2();
            return;
        }
        location.toString();
        w00Var.H = location;
        if (w00Var.R2()) {
            return;
        }
        if (!w00Var.s && w00Var.y && w00Var.O.size() == 0 && w00Var.H != null) {
            w00Var.y = false;
            w00Var.s = true;
            w00Var.S2();
            return;
        }
        if (w00Var.Z && (checkInBoxHolder = w00Var.S.checkInBoxHolder) != null) {
            checkInBoxHolder.c(w00Var.O);
            w00Var.Z = false;
        }
        Location location2 = w00Var.H;
        if (location2 == null) {
            return;
        }
        location2.getLatitude();
        location2.getLongitude();
        w00Var.T2(location2.getLatitude(), location2.getLongitude());
    }
}
