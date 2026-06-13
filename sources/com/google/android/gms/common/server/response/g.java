package com.google.android.gms.common.server.response;

import androidx.annotation.Nullable;
import java.io.BufferedReader;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements i<BigInteger> {
    @Override // com.google.android.gms.common.server.response.i
    @Nullable
    public final /* synthetic */ BigInteger a(FastParser fastParser, BufferedReader bufferedReader) {
        return fastParser.l(bufferedReader);
    }
}
