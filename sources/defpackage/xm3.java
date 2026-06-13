package defpackage;

import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.util.ParsableByteArray;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xm3 {
    public static int a(TrackOutput trackOutput, DataReader dataReader, int i, boolean z) {
        return trackOutput.sampleData(dataReader, i, z, 0);
    }

    public static void b(TrackOutput trackOutput, ParsableByteArray parsableByteArray, int i) {
        trackOutput.sampleData(parsableByteArray, i, 0);
    }
}
