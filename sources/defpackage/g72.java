package defpackage;

import com.squareup.okhttp.internal.spdy.Header;
import com.squareup.okhttp.internal.spdy.Spdy3;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes2.dex */
public final class g72 {
    public final hi1 a;
    public int b;
    public final tq2 c;

    public class a extends k21 {
        public a(hd3 hd3Var) {
            super(hd3Var);
        }

        @Override // defpackage.k21, defpackage.hd3
        public final long f(fs fsVar, long j) {
            int i = g72.this.b;
            if (i == 0) {
                return -1L;
            }
            long jF = super.f(fsVar, Math.min(j, i));
            if (jF == -1) {
                return -1L;
            }
            g72 g72Var = g72.this;
            g72Var.b = (int) (((long) g72Var.b) - jF);
            return jF;
        }
    }

    public class b extends Inflater {
        @Override // java.util.zip.Inflater
        public final int inflate(byte[] bArr, int i, int i2) throws DataFormatException {
            int iInflate = super.inflate(bArr, i, i2);
            if (iInflate != 0 || !needsDictionary()) {
                return iInflate;
            }
            setDictionary(Spdy3.DICTIONARY);
            return super.inflate(bArr, i, i2);
        }
    }

    public g72(js jsVar) {
        a aVar = new a(jsVar);
        b bVar = new b();
        Logger logger = sb2.a;
        hi1 hi1Var = new hi1(new tq2(aVar), bVar);
        this.a = hi1Var;
        this.c = new tq2(hi1Var);
    }

    public final List<Header> a(int i) throws IOException {
        this.b += i;
        int i2 = this.c.readInt();
        if (i2 < 0) {
            throw new IOException(ad0.d("numberOfPairs < 0: ", i2));
        }
        if (i2 > 1024) {
            throw new IOException(ad0.d("numberOfPairs > 1024: ", i2));
        }
        ArrayList arrayList = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            kt ktVarA0 = this.c.d(this.c.readInt()).a0();
            kt ktVarD = this.c.d(this.c.readInt());
            if (ktVarA0.V() == 0) {
                throw new IOException("name.size == 0");
            }
            arrayList.add(new Header(ktVarA0, ktVarD));
        }
        if (this.b > 0) {
            this.a.a();
            if (this.b != 0) {
                StringBuilder sbA = p12.a("compressedLimit > 0: ");
                sbA.append(this.b);
                throw new IOException(sbA.toString());
            }
        }
        return arrayList;
    }
}
