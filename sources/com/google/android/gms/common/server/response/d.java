package com.google.android.gms.common.server.response;

import androidx.annotation.Nullable;
import java.io.BufferedReader;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements i<Double> {
    @Override // com.google.android.gms.common.server.response.i
    @Nullable
    public final /* synthetic */ Double a(FastParser fastParser, BufferedReader bufferedReader) {
        return Double.valueOf(fastParser.c(bufferedReader));
    }
}
