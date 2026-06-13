package com.google.android.gms.common.server.response;

import androidx.annotation.Nullable;
import java.io.BufferedReader;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements i<Long> {
    @Override // com.google.android.gms.common.server.response.i
    @Nullable
    public final /* synthetic */ Long a(FastParser fastParser, BufferedReader bufferedReader) {
        return Long.valueOf(fastParser.g(bufferedReader));
    }
}
