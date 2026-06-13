package com.google.android.gms.common.server.response;

import androidx.annotation.Nullable;
import java.io.BufferedReader;
import java.math.BigDecimal;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements i<BigDecimal> {
    @Override // com.google.android.gms.common.server.response.i
    @Nullable
    public final /* synthetic */ BigDecimal a(FastParser fastParser, BufferedReader bufferedReader) {
        return fastParser.k(bufferedReader);
    }
}
