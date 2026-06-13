package defpackage;

import com.google.protobuf.Utf8;
import com.google.protobuf.r;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class jt implements Iterable<Byte>, Serializable {
    public static final h b = new h(r.b);
    public static final e c;
    public int a = 0;

    public class a extends b {
        public int a = 0;
        public final int b;

        public a() {
            this.b = jt.this.size();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.a < this.b;
        }

        @Override // jt.f
        public final byte nextByte() {
            int i = this.a;
            if (i >= this.b) {
                throw new NoSuchElementException();
            }
            this.a = i + 1;
            return jt.this.i(i);
        }
    }

    public static abstract class b implements f {
        @Override // java.util.Iterator
        public final Byte next() {
            return Byte.valueOf(nextByte());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public static final class c implements e {
        @Override // jt.e
        public final byte[] a(byte[] bArr, int i, int i2) {
            return Arrays.copyOfRange(bArr, i, i2 + i);
        }
    }

    public static final class d extends h {
        public final int e;
        public final int f;

        public d(byte[] bArr, int i, int i2) {
            super(bArr);
            jt.c(i, i + i2, bArr.length);
            this.e = i;
            this.f = i2;
        }

        private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
        }

        @Override // jt.h, defpackage.jt
        public final byte a(int i) {
            jt.b(i, this.f);
            return this.d[this.e + i];
        }

        @Override // jt.h, defpackage.jt
        public final void h(byte[] bArr, int i, int i2, int i3) {
            System.arraycopy(this.d, this.e + i, bArr, i2, i3);
        }

        @Override // jt.h, defpackage.jt
        public final byte i(int i) {
            return this.d[this.e + i];
        }

        @Override // jt.h, defpackage.jt
        public final int size() {
            return this.f;
        }

        @Override // jt.h
        public final int w0() {
            return this.e;
        }

        public Object writeReplace() {
            return new h(R());
        }
    }

    public interface e {
        byte[] a(byte[] bArr, int i, int i2);
    }

    public interface f extends Iterator<Byte> {
        byte nextByte();
    }

    public static abstract class g extends jt {
        @Override // defpackage.jt, java.lang.Iterable
        public final Iterator<Byte> iterator() {
            return new a();
        }
    }

    public static class h extends g {
        public final byte[] d;

        public h(byte[] bArr) {
            bArr.getClass();
            this.d = bArr;
        }

        @Override // defpackage.jt
        public final int E(int i, int i2, int i3) {
            byte[] bArr = this.d;
            int iW0 = w0() + i2;
            Charset charset = r.a;
            for (int i4 = iW0; i4 < iW0 + i3; i4++) {
                i = (i * 31) + bArr[i4];
            }
            return i;
        }

        @Override // defpackage.jt
        public final jt N(int i, int i2) {
            int iC = jt.c(i, i2, size());
            return iC == 0 ? jt.b : new d(this.d, w0() + i, iC);
        }

        @Override // defpackage.jt
        public final String X(Charset charset) {
            return new String(this.d, w0(), size(), charset);
        }

        @Override // defpackage.jt
        public byte a(int i) {
            return this.d[i];
        }

        @Override // defpackage.jt
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof jt) || size() != ((jt) obj).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof h)) {
                return obj.equals(this);
            }
            h hVar = (h) obj;
            int i = this.a;
            int i2 = hVar.a;
            if (i == 0 || i2 == 0 || i == i2) {
                return p0(hVar, 0, size());
            }
            return false;
        }

        @Override // defpackage.jt
        public void h(byte[] bArr, int i, int i2, int i3) {
            System.arraycopy(this.d, i, bArr, i2, i3);
        }

        @Override // defpackage.jt
        public byte i(int i) {
            return this.d[i];
        }

        @Override // defpackage.jt
        public final boolean j() {
            int iW0 = w0();
            return Utf8.g(this.d, iW0, size() + iW0);
        }

        @Override // defpackage.jt
        public final void o0(tj1 tj1Var) {
            tj1Var.g(this.d, w0(), size());
        }

        public final boolean p0(jt jtVar, int i, int i2) {
            if (i2 > jtVar.size()) {
                throw new IllegalArgumentException("Length too large: " + i2 + size());
            }
            int i3 = i + i2;
            if (i3 > jtVar.size()) {
                throw new IllegalArgumentException("Ran off end of other: " + i + ", " + i2 + ", " + jtVar.size());
            }
            if (!(jtVar instanceof h)) {
                return jtVar.N(i, i3).equals(N(0, i2));
            }
            h hVar = (h) jtVar;
            byte[] bArr = this.d;
            byte[] bArr2 = hVar.d;
            int iW0 = w0() + i2;
            int iW02 = w0();
            int iW03 = hVar.w0() + i;
            while (iW02 < iW0) {
                if (bArr[iW02] != bArr2[iW03]) {
                    return false;
                }
                iW02++;
                iW03++;
            }
            return true;
        }

        @Override // defpackage.jt
        public int size() {
            return this.d.length;
        }

        public int w0() {
            return 0;
        }

        @Override // defpackage.jt
        public final com.google.protobuf.g y() {
            return com.google.protobuf.g.h(this.d, w0(), size(), true);
        }
    }

    public static final class i implements e {
        @Override // jt.e
        public final byte[] a(byte[] bArr, int i, int i2) {
            byte[] bArr2 = new byte[i2];
            System.arraycopy(bArr, i, bArr2, 0, i2);
            return bArr2;
        }
    }

    static {
        c = m5.a() ? new i() : new c();
    }

    public static void b(int i2, int i3) {
        if (((i3 - (i2 + 1)) | i2) < 0) {
            if (i2 < 0) {
                throw new ArrayIndexOutOfBoundsException(ad0.d("Index < 0: ", i2));
            }
            throw new ArrayIndexOutOfBoundsException("Index > length: " + i2 + ", " + i3);
        }
    }

    public static int c(int i2, int i3, int i4) {
        int i5 = i3 - i2;
        if ((i2 | i3 | i5 | (i4 - i3)) >= 0) {
            return i5;
        }
        if (i2 < 0) {
            throw new IndexOutOfBoundsException(it1.a("Beginning index: ", i2, " < 0"));
        }
        if (i3 < i2) {
            throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i2 + ", " + i3);
        }
        throw new IndexOutOfBoundsException("End index: " + i3 + " >= " + i4);
    }

    public static jt d(byte[] bArr, int i2, int i3) {
        c(i2, i2 + i3, bArr.length);
        return new h(c.a(bArr, i2, i3));
    }

    public static jt g(String str) {
        return new h(str.getBytes(r.a));
    }

    public abstract int E(int i2, int i3, int i4);

    public abstract jt N(int i2, int i3);

    public final byte[] R() {
        int size = size();
        if (size == 0) {
            return r.b;
        }
        byte[] bArr = new byte[size];
        h(bArr, 0, 0, size);
        return bArr;
    }

    public abstract String X(Charset charset);

    public abstract byte a(int i2);

    public abstract boolean equals(Object obj);

    public abstract void h(byte[] bArr, int i2, int i3, int i4);

    public final int hashCode() {
        int iE = this.a;
        if (iE == 0) {
            int size = size();
            iE = E(size, 0, size);
            if (iE == 0) {
                iE = 1;
            }
            this.a = iE;
        }
        return iE;
    }

    public abstract byte i(int i2);

    public abstract boolean j();

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public f iterator() {
        return new a();
    }

    public final String n0() {
        return size() == 0 ? "" : X(r.a);
    }

    public abstract void o0(tj1 tj1Var);

    public abstract int size();

    public final String toString() {
        String strH;
        Locale locale = Locale.ROOT;
        Object[] objArr = new Object[3];
        objArr[0] = Integer.toHexString(System.identityHashCode(this));
        objArr[1] = Integer.valueOf(size());
        if (size() <= 50) {
            strH = ic.h(this);
        } else {
            strH = ic.h(N(0, 47)) + "...";
        }
        objArr[2] = strH;
        return String.format(locale, "<ByteString@%s size=%d contents=\"%s\">", objArr);
    }

    public abstract com.google.protobuf.g y();
}
