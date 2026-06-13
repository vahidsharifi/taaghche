package com.google.android.gms.common.server.response;

import androidx.annotation.Nullable;
import java.io.BufferedReader;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements i<Boolean> {
    @Override // com.google.android.gms.common.server.response.i
    @Nullable
    public final /* bridge */ /* synthetic */ Boolean a(FastParser fastParser, BufferedReader bufferedReader) {
        return Boolean.valueOf(fastParser.q(bufferedReader, false));
    }
}
