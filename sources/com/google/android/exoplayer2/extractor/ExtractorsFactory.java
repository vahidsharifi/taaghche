package com.google.android.exoplayer2.extractor;

import android.net.Uri;
import defpackage.t6;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface ExtractorsFactory {
    public static final ExtractorsFactory EMPTY = t6.c;

    Extractor[] createExtractors();

    Extractor[] createExtractors(Uri uri, Map<String, List<String>> map);
}
