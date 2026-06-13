package defpackage;

import java.io.OutputStream;
import java.nio.channels.WritableByteChannel;

/* JADX INFO: loaded from: classes3.dex */
public interface is extends dc3, WritableByteChannel {
    is C(String str);

    is G(kt ktVar);

    is H(long j);

    is S(long j);

    OutputStream T();

    @Override // defpackage.dc3, java.io.Flushable
    void flush();

    fs h();

    is m();

    is n(int i);

    is o(int i);

    is r(int i);

    long v(hd3 hd3Var);

    is w();

    is write(byte[] bArr);

    is write(byte[] bArr, int i, int i2);
}
