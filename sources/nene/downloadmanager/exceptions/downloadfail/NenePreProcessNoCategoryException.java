package nene.downloadmanager.exceptions.downloadfail;

import com.google.android.exoplayer2.extractor.ts.TsExtractor;

/* JADX INFO: loaded from: classes3.dex */
public class NenePreProcessNoCategoryException extends NeneDownloadFailException {
    @Override // nene.downloadmanager.exceptions.downloadfail.NeneDownloadFailException
    public final int b() {
        return TsExtractor.TS_STREAM_TYPE_SPLICE_INFO;
    }
}
