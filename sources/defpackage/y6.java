package defpackage;

import android.animation.Animator;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.wav.WavExtractor;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import defpackage.q6;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class y6 implements q6.e, s80, Bundleable.Creator, DrmSessionManager.DrmSessionReference, ExtractorsFactory, LibraryVersionComponent.VersionExtractor {
    public static final /* synthetic */ y6 a = new y6();
    public static final /* synthetic */ y6 b = new y6();
    public static final /* synthetic */ y6 c = new y6();
    public static final /* synthetic */ y6 d = new y6();
    public static final /* synthetic */ y6 e = new y6();

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    public final Extractor[] createExtractors() {
        return WavExtractor.lambda$static$0();
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    public final /* synthetic */ Extractor[] createExtractors(Uri uri, Map map) {
        return tw0.a(this, uri, map);
    }

    @Override // com.google.firebase.platforminfo.LibraryVersionComponent.VersionExtractor
    public final String extract(Object obj) {
        return FirebaseCommonRegistrar.lambda$getComponents$0((Context) obj);
    }

    @Override // com.google.android.exoplayer2.Bundleable.Creator
    public final Bundleable fromBundle(Bundle bundle) {
        return MediaItem.LiveConfiguration.lambda$static$0(bundle);
    }

    @Override // q6.e
    public final Animator getAnimator() {
        return q6.a();
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionManager.DrmSessionReference
    public final void release() {
        io0.a();
    }
}
