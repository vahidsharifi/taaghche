package com.yandex.metrica.impl.ob;

import java.io.IOException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0314d extends IOException {
    public C0314d(String str) {
        super(str);
    }

    public static C0314d a() {
        return new C0314d("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static C0314d b() {
        return new C0314d("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either than the input has been truncated or that an embedded message misreported its own length.");
    }
}
