package androidx.media;

import android.os.Parcel;
import android.support.v4.media.MediaBrowserCompat;
import androidx.annotation.Nullable;
import androidx.media.MediaBrowserServiceCompat;

/* JADX INFO: loaded from: classes.dex */
public final class d extends MediaBrowserServiceCompat.Result<MediaBrowserCompat.MediaItem> {
    public final /* synthetic */ MediaBrowserServiceCompat.k a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Object obj, MediaBrowserServiceCompat.k kVar) {
        super(obj);
        this.a = kVar;
    }

    @Override // androidx.media.MediaBrowserServiceCompat.Result
    public final void detach() {
        this.a.a();
    }

    @Override // androidx.media.MediaBrowserServiceCompat.Result
    public final void onResultSent(@Nullable MediaBrowserCompat.MediaItem mediaItem) {
        MediaBrowserCompat.MediaItem mediaItem2 = mediaItem;
        if (mediaItem2 == null) {
            this.a.b(null);
            return;
        }
        Parcel parcelObtain = Parcel.obtain();
        mediaItem2.writeToParcel(parcelObtain, 0);
        this.a.b(parcelObtain);
    }
}
