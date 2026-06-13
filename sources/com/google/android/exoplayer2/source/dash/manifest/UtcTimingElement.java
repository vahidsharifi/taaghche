package com.google.android.exoplayer2.source.dash.manifest;

import defpackage.wc0;
import defpackage.ze;

/* JADX INFO: loaded from: classes.dex */
public final class UtcTimingElement {
    public final String schemeIdUri;
    public final String value;

    public UtcTimingElement(String str, String str2) {
        this.schemeIdUri = str;
        this.value = str2;
    }

    public String toString() {
        String str = this.schemeIdUri;
        String str2 = this.value;
        return wc0.d(ze.b(str2, ze.b(str, 2)), str, ", ", str2);
    }
}
