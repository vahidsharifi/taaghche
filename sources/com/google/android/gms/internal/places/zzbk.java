package com.google.android.gms.internal.places;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class zzbk extends IOException {
    public static final /* synthetic */ int b = 0;
    public zzck a;

    public zzbk(String str) {
        super(str);
    }

    public static zzbk a() {
        return new zzbk("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static zzbk b() {
        return new zzbk("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static zzbk c() {
        return new zzbk("Protocol message contained an invalid tag (zero).");
    }

    public static zzbk d() {
        return new zzbk("Failed to parse the message.");
    }

    public static zzbk g() {
        return new zzbk("Protocol message had invalid UTF-8.");
    }

    public final zzbk zzh(zzck zzckVar) {
        this.a = zzckVar;
        return this;
    }
}
