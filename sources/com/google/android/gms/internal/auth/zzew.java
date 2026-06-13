package com.google.android.gms.internal.auth;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzew extends IOException {
    public zzfq a;

    public zzew(IOException iOException) {
        super(iOException.getMessage(), iOException);
    }

    public static zzew a() {
        return new zzew("Protocol message had invalid UTF-8.");
    }

    public static zzew b() {
        return new zzew("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static zzew c() {
        return new zzew("Failed to parse the message.");
    }

    public static zzew d() {
        return new zzew("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public final zzew zze(zzfq zzfqVar) {
        this.a = zzfqVar;
        return this;
    }

    public zzew(String str) {
        super(str);
    }
}
