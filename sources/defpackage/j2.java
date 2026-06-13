package defpackage;

import android.view.View;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultCallerKt;
import com.google.android.exoplayer2.extractor.BinarySearchSeeker;
import com.google.android.exoplayer2.extractor.FlacStreamMetadata;
import com.google.android.exoplayer2.offline.ProgressiveDownloader;
import com.google.android.exoplayer2.upstream.cache.CacheWriter;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j2 implements ActivityResultCallback, dc2, BinarySearchSeeker.SeekTimestampConverter, CacheWriter.ProgressListener {
    public final /* synthetic */ Object a;

    public /* synthetic */ j2(Object obj) {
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

    @Override // androidx.activity.result.ActivityResultCallback
    public final void onActivityResult(Object obj) {
        ActivityResultCallerKt.m2registerForActivityResult$lambda1((y31) this.a, obj);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.CacheWriter.ProgressListener
    public final void onProgress(long j, long j2, long j3) {
        ((ProgressiveDownloader) this.a).onProgress(j, j2, j3);
    }

    @Override // com.google.android.exoplayer2.extractor.BinarySearchSeeker.SeekTimestampConverter
    public final long timeUsToTargetTime(long j) {
        return ((FlacStreamMetadata) this.a).getSampleNumber(j);
    }
}
