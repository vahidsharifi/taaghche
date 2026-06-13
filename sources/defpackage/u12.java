package defpackage;

import com.google.android.exoplayer2.util.MimeTypes;
import fi.iki.elonen.NanoHTTPD;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.util.HashMap;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public final class u12 extends NanoHTTPD {
    public static final /* synthetic */ int q = 0;
    public String l;
    public byte[] m;
    public String n;
    public int o;
    public me0 p;

    public u12(int i, String str, byte[] bArr) {
        super(i);
        this.p = null;
        this.l = str;
        this.m = bArr;
        this.n = UUID.randomUUID().toString();
        this.o = i;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.String>] */
    @Override // fi.iki.elonen.NanoHTTPD
    public final NanoHTTPD.m f(NanoHTTPD.l lVar) {
        long j;
        NanoHTTPD.m mVarC;
        String strSubstring;
        int iIndexOf;
        NanoHTTPD.m.d dVar = NanoHTTPD.m.d.BAD_REQUEST;
        NanoHTTPD.k kVar = (NanoHTTPD.k) lVar;
        if (((HashMap) kVar.g()).get("mprm") == null || !((String) ((HashMap) kVar.g()).get("mprm")).equals(this.n)) {
            return NanoHTTPD.d(dVar, MimeTypes.AUDIO_MPEG, "");
        }
        long j2 = -1;
        String str = (String) kVar.h.get("range");
        if (str == null || !str.startsWith("bytes=") || (iIndexOf = (strSubstring = str.substring(6)).indexOf(45)) <= 0) {
            j = 0;
        } else {
            try {
                j = Long.parseLong(strSubstring.substring(0, iIndexOf));
                try {
                    j2 = Long.parseLong(strSubstring.substring(iIndexOf + 1));
                } catch (NumberFormatException unused) {
                }
            } catch (NumberFormatException unused2) {
                j = 0;
            }
        }
        try {
            me0 me0Var = this.p;
            if (me0Var != null) {
                me0Var.close();
            }
            me0 me0Var2 = new me0(this.l, this.m);
            this.p = me0Var2;
            long j3 = me0Var2.h;
            if (j2 < 0) {
                j2 = j3 - 1;
            }
            long j4 = (j2 - j) + 1;
            long j5 = j4 >= 0 ? j4 : 0L;
            try {
                me0Var2.g(j);
                if (str == null) {
                    mVarC = NanoHTTPD.c(NanoHTTPD.m.d.OK, MimeTypes.AUDIO_MPEG, this.p, j5);
                    mVarC.a("Content-Length", j3 + "");
                } else {
                    mVarC = NanoHTTPD.c(NanoHTTPD.m.d.PARTIAL_CONTENT, MimeTypes.AUDIO_MPEG, this.p, j5);
                    mVarC.a("Content-Length", "" + j5);
                    mVarC.a("Content-Range", "bytes " + j + "-" + j2 + "/" + j3);
                }
                mVarC.a("Connection", "Keep-Alive");
                mVarC.a("Accept-Ranges", "bytes");
                return mVarC;
            } catch (IOException e) {
                e.printStackTrace();
                return NanoHTTPD.d(dVar, MimeTypes.AUDIO_MPEG, "");
            }
        } catch (IOException | InvalidKeyException e2) {
            e2.printStackTrace();
            return NanoHTTPD.d(NanoHTTPD.m.d.NOT_FOUND, MimeTypes.AUDIO_MPEG, "");
        }
    }

    public final String h() {
        StringBuilder sbA = p12.a("http://localhost:");
        sbA.append(this.o);
        sbA.append("/?");
        sbA.append("mprm");
        sbA.append("=");
        sbA.append(this.n);
        return sbA.toString();
    }
}
