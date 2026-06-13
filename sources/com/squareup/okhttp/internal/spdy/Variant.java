package com.squareup.okhttp.internal.spdy;

import com.squareup.okhttp.Protocol;
import defpackage.is;
import defpackage.js;

/* JADX INFO: loaded from: classes2.dex */
public interface Variant {
    Protocol getProtocol();

    FrameReader newReader(js jsVar, boolean z);

    FrameWriter newWriter(is isVar, boolean z);
}
