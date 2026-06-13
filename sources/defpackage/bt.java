package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class bt implements ed<byte[]> {
    @Override // defpackage.ed
    public final String e() {
        return "ByteArrayPool";
    }

    @Override // defpackage.ed
    public final int f() {
        return 1;
    }

    @Override // defpackage.ed
    public final int g(byte[] bArr) {
        return bArr.length;
    }

    @Override // defpackage.ed
    public final byte[] newArray(int i) {
        return new byte[i];
    }
}
