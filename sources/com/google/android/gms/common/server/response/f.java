package com.google.android.gms.common.server.response;

import androidx.annotation.Nullable;
import java.io.BufferedReader;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements i<String> {
    @Override // com.google.android.gms.common.server.response.i
    @Nullable
    public final String a(FastParser fastParser, BufferedReader bufferedReader) {
        return fastParser.h(bufferedReader, fastParser.b, fastParser.d, null);
    }
}
