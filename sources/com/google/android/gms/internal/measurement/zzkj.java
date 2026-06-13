package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class zzkj extends IOException {
    public static final /* synthetic */ int a = 0;

    public zzkj(String str) {
        super(str);
    }

    public static zzkj a() {
        return new zzkj("Protocol message had invalid UTF-8.");
    }

    public static zzkj b() {
        return new zzkj("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static zzkj c() {
        return new zzkj("Failed to parse the message.");
    }

    public static zzkj d() {
        return new zzkj("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
