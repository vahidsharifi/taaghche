package androidx.media;

import android.os.Bundle;
import android.os.Parcel;
import android.support.v4.media.MediaBrowserCompat;
import androidx.annotation.Nullable;
import androidx.media.MediaBrowserServiceCompat;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class e extends MediaBrowserServiceCompat.Result<List<MediaBrowserCompat.MediaItem>> {
    public final /* synthetic */ MediaBrowserServiceCompat.k a;
    public final /* synthetic */ Bundle b;
    public final /* synthetic */ MediaBrowserServiceCompat.h c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(MediaBrowserServiceCompat.h hVar, Object obj, MediaBrowserServiceCompat.k kVar, Bundle bundle) {
        super(obj);
        this.c = hVar;
        this.a = kVar;
        this.b = bundle;
    }

    @Override // androidx.media.MediaBrowserServiceCompat.Result
    public final void detach() {
        this.a.a();
    }

    @Override // androidx.media.MediaBrowserServiceCompat.Result
    public final void onResultSent(@Nullable List<MediaBrowserCompat.MediaItem> list) {
        List<MediaBrowserCompat.MediaItem> listApplyOptions = list;
        if (listApplyOptions == null) {
            this.a.b(null);
            return;
        }
        if ((getFlags() & 1) != 0) {
            listApplyOptions = MediaBrowserServiceCompat.this.applyOptions(listApplyOptions, this.b);
        }
        ArrayList arrayList = new ArrayList();
        for (MediaBrowserCompat.MediaItem mediaItem : listApplyOptions) {
            Parcel parcelObtain = Parcel.obtain();
            mediaItem.writeToParcel(parcelObtain, 0);
            arrayList.add(parcelObtain);
        }
        this.a.b(arrayList);
    }
}
