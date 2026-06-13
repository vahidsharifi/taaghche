package com.google.android.gms.common.server.response;

import androidx.annotation.Nullable;
import java.io.BufferedReader;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements i<Float> {
    @Override // com.google.android.gms.common.server.response.i
    @Nullable
    public final /* synthetic */ Float a(FastParser fastParser, BufferedReader bufferedReader) {
        return Float.valueOf(fastParser.d(bufferedReader));
    }
}
