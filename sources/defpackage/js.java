package defpackage;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes3.dex */
public interface js extends hd3, ReadableByteChannel {
    String A(long j);

    long D(dc3 dc3Var);

    String F(Charset charset);

    long J(kt ktVar);

    String K();

    void Q(long j);

    long U();

    boolean W(kt ktVar);

    InputStream Y();

    boolean c(long j);

    kt d(long j);

    @Deprecated
    fs h();

    byte[] p();

    boolean q();

    byte readByte();

    int readInt();

    short readShort();

    int s(rc2 rc2Var);

    void skip(long j);

    long z();
}
