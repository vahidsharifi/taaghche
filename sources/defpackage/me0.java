package defpackage;

import androidx.exifinterface.media.ExifInterface;
import androidx.webkit.ProxyConfig;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes3.dex */
public final class me0 extends InputStream {
    public File a;
    public ev2 b;
    public InputStream c;
    public long d;
    public long e;
    public SecretKeySpec f;
    public Cipher g;
    public long h;
    public long i;
    public byte[] j;
    public long k;
    public byte[] l = new byte[65536];
    public int m = 16;

    public me0(String str, byte[] bArr) throws IOException {
        try {
            byte[] bArr2 = st0.a;
            int i = bArr2[1929] & ExifInterface.MARKER;
            int i2 = bArr2[1930] & ExifInterface.MARKER;
            int i3 = i >> 1;
            int i4 = (i3 / 19) + 0;
            int i5 = i2 + 4;
            int i6 = ((i2 >> 3) / 3) + 0;
            this.f = new SecretKeySpec(bArr, new String(new char[]{(char) (((i4 << 2) * 5) + 3 + i6), (char) (i4 + i5), (char) ((i3 - 6) + ((i6 << 1) * 8) + 0)}));
            b();
            if (str.startsWith(ProxyConfig.MATCH_HTTP)) {
                ev2 ev2Var = new ev2(str);
                this.b = ev2Var;
                this.i = ev2Var.c;
                this.c = ev2Var;
            } else {
                File file = new File(str);
                this.a = file;
                this.i = file.length();
                this.c = new FileInputStream(this.a);
            }
            this.d = 0L;
            this.e = 0L;
            g(this.i - ((long) (this.m * 2)));
            byte[] bArr3 = new byte[this.m * 2];
            this.h = this.i - ((long) (this.c.read(bArr3) - this.g.doFinal(bArr3).length));
            g(0L);
        } catch (Exception e) {
            throw new IOException(e.getMessage());
        }
    }

    public static String x() {
        byte[] bArr = st0.a;
        int i = bArr[6403] & ExifInterface.MARKER;
        int i2 = bArr[6404] & ExifInterface.MARKER;
        int i3 = i2 >> 2;
        int i4 = i3 + 14;
        int i5 = i4 - 2;
        int i6 = (i5 << 1) - 7;
        int i7 = (i5 / 9) + 0;
        int i8 = (i2 / 2) - 9;
        int i9 = i >> 1;
        int i10 = i9 - 58;
        int i11 = (i9 / 9) + 0;
        int i12 = (i7 << 5) - 25;
        int i13 = i7 << 3;
        int i14 = i13 + 3;
        int i15 = (i13 * 2) + 10;
        int i16 = i14 - 11;
        int i17 = (i12 >> 1) - 2;
        int i18 = (i17 >> 2) + 6;
        int i19 = (i2 >> 1) + 22;
        int i20 = i6 - 21;
        int i21 = (i12 >> 2) + 5;
        int i22 = i11 - 5;
        int i23 = i10 - 29;
        int i24 = i18 - 6;
        int i25 = (i23 >> 1) + 9;
        return new String(new char[]{(char) (i19 + i22), (char) ((i25 - 11) + i6), (char) (i22 + (i25 << 1) + 16), (char) (i8 + i21), (char) ((i8 - 8) + ((i14 << 1) - 2)), (char) (i17 + 15 + (i17 - 14)), (char) (i24 + i15), (char) (((r45 >> 1) - 3) + i20 + 11), (char) ((i11 << 2) + 13 + ((r31 / 5) - 1)), (char) (i18 + (i21 << 1) + 17), (char) (i14 + i23), (char) (i11 + i10), (char) (i3 + 6 + i20), (char) ((i22 << 1) + 10 + (i16 * 3) + 4), (char) ((i24 << 3) + 17 + i16), (char) (((i7 << 2) * 5) + 11 + i5), (char) (i12 + i25), (char) (i19 + 18 + i4), (char) (i12 + 6 + i17), (char) (i15 + 42 + i7)});
    }

    public final int a(byte[] bArr, int i) {
        byte[] bArr2 = this.j;
        if (bArr2.length == 0) {
            return 0;
        }
        long j = this.k;
        if (j != 0) {
            this.j = Arrays.copyOfRange(bArr2, (int) j, bArr2.length);
            this.k = 0L;
        }
        try {
            int length = bArr.length - i;
            byte[] bArr3 = this.j;
            if (bArr3.length >= length) {
                System.arraycopy(bArr3, 0, bArr, i, length);
                byte[] bArr4 = this.j;
                this.j = Arrays.copyOfRange(bArr4, length, bArr4.length);
                return length;
            }
            int length2 = bArr3.length;
            System.arraycopy(bArr3, 0, bArr, i, length2);
            this.j = new byte[0];
            return length2;
        } catch (Exception e) {
            e.getMessage();
            return 0;
        }
    }

    @Override // java.io.InputStream
    public final int available() {
        return (int) (((long) this.j.length) - this.k);
    }

    public final void b() throws IOException {
        try {
            Cipher cipher = Cipher.getInstance(x());
            this.g = cipher;
            cipher.init(2, this.f);
            this.j = new byte[0];
            this.k = 0L;
        } catch (Exception e) {
            throw new IOException(e.getMessage());
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.c.close();
    }

    public final void g(long j) throws IOException {
        if (j == this.d) {
            return;
        }
        long j2 = j % ((long) this.m);
        try {
            long j3 = this.e;
            if (j > j3) {
                this.c.skip((j - j2) - j3);
            } else if (this.a != null) {
                this.c.close();
                FileInputStream fileInputStream = new FileInputStream(this.a);
                this.c = fileInputStream;
                fileInputStream.skip(j - j2);
            } else {
                this.b.a(j - j2);
            }
            b();
            this.k = j2;
            this.d = j;
            this.e = j - j2;
        } catch (Exception e) {
            throw new IOException(e.getMessage());
        }
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = new byte[1];
        if (read(bArr) < 1) {
            return -1;
        }
        return bArr[0];
    }

    @Override // java.io.InputStream
    public final long skip(long j) throws IOException {
        g(this.d + j);
        return j;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        if (bArr.length != 0 && this.d != this.h) {
            try {
                int iA = a(bArr, 0);
                while (true) {
                    if (iA == bArr.length) {
                        break;
                    }
                    long jMin = Math.min((this.k + ((long) bArr.length)) - ((long) iA), 65520L);
                    int i = this.m;
                    int i2 = this.c.read(this.l, 0, (int) ((((jMin + ((long) i)) - 1) / ((long) i)) * ((long) i)));
                    if (i2 <= 0) {
                        this.j = this.g.doFinal();
                        iA += a(bArr, iA);
                        this.e = this.i;
                        break;
                    }
                    this.j = this.g.update(this.l, 0, i2);
                    iA += a(bArr, iA);
                    this.e = i2 != -1 ? ((long) i2) + this.e : this.e;
                }
                this.d += (long) iA;
                if (iA == 0) {
                    return -1;
                }
                return iA;
            } catch (Exception e) {
                if (e.getMessage() != null) {
                    e.getMessage();
                }
            }
        }
        return -1;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        if (i >= 0 && i2 >= 0 && i + i2 <= bArr.length) {
            byte[] bArr2 = new byte[i2];
            int i3 = read(bArr2);
            System.arraycopy(bArr2, 0, bArr, i, i3);
            return i3;
        }
        throw new IndexOutOfBoundsException();
    }
}
