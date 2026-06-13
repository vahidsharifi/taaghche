package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.audio.MpegAudioUtil;
import com.google.firebase.encoders.DataEncoder;
import com.google.firebase.encoders.json.JsonDataEncoderBuilder;
import defpackage.l40;
import defpackage.l82;
import defpackage.xg;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class iy implements lo3 {
    public final ConnectivityManager b;
    public final Context c;
    public final m40 e;
    public final m40 f;
    public final DataEncoder a = new JsonDataEncoderBuilder().configureWith(cg.a).ignoreNullValues(true).build();
    public final URL d = c(mt.c);
    public final int g = MpegAudioUtil.MAX_RATE_BYTES_PER_SECOND;

    public static final class a {
        public final URL a;
        public final bl b;

        @Nullable
        public final String c;

        public a(URL url, bl blVar, @Nullable String str) {
            this.a = url;
            this.b = blVar;
            this.c = str;
        }
    }

    public static final class b {
        public final int a;

        @Nullable
        public final URL b;
        public final long c;

        public b(int i, @Nullable URL url, long j) {
            this.a = i;
            this.b = url;
            this.c = j;
        }
    }

    public iy(Context context, m40 m40Var, m40 m40Var2) {
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.e = m40Var2;
        this.f = m40Var;
    }

    public static URL c(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(th3.a("Invalid url: ", str), e);
        }
    }

    @Override // defpackage.lo3
    public final uh a(sh shVar) {
        Integer numValueOf;
        String str;
        xg.a aVar;
        HashMap map = new HashMap();
        pg pgVar = (pg) shVar;
        for (vt0 vt0Var : pgVar.a) {
            String strG = vt0Var.g();
            if (map.containsKey(strG)) {
                ((List) map.get(strG)).add(vt0Var);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(vt0Var);
                map.put(strG, arrayList);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = map.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                rg rgVar = new rg(arrayList2);
                URL urlC = this.d;
                if (pgVar.b != null) {
                    try {
                        mt mtVarA = mt.a(((pg) shVar).b);
                        String str2 = mtVarA.b;
                        str = str2 != null ? str2 : null;
                        String str3 = mtVarA.a;
                        if (str3 != null) {
                            urlC = c(str3);
                        }
                    } catch (IllegalArgumentException unused) {
                        return uh.a();
                    }
                }
                try {
                    b bVar = (b) t81.s(new a(urlC, rgVar, str), new lb(this));
                    int i = bVar.a;
                    if (i == 200) {
                        return new qg(1, bVar.c);
                    }
                    if (i < 500 && i != 404) {
                        return uh.a();
                    }
                    return new qg(2, -1L);
                } catch (IOException unused2) {
                    ky0.i("CctTransportBackend");
                    return new qg(2, -1L);
                }
            }
            Map.Entry entry = (Map.Entry) it.next();
            vt0 vt0Var2 = (vt0) ((List) entry.getValue()).get(0);
            wm2 wm2Var = wm2.DEFAULT;
            Long lValueOf = Long.valueOf(this.f.a());
            Long lValueOf2 = Long.valueOf(this.e.a());
            sg sgVar = new sg(l40.a.ANDROID_FIREBASE, new og(Integer.valueOf(vt0Var2.f("sdk-version")), vt0Var2.a("model"), vt0Var2.a("hardware"), vt0Var2.a("device"), vt0Var2.a("product"), vt0Var2.a("os-uild"), vt0Var2.a("manufacturer"), vt0Var2.a("fingerprint"), vt0Var2.a("locale"), vt0Var2.a("country"), vt0Var2.a("mcc_mnc"), vt0Var2.a("application_build")));
            try {
                str = null;
                numValueOf = Integer.valueOf(Integer.parseInt((String) entry.getKey()));
            } catch (NumberFormatException unused3) {
                numValueOf = null;
                str = (String) entry.getKey();
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = ((List) entry.getValue()).iterator();
            while (it2.hasNext()) {
                vt0 vt0Var3 = (vt0) it2.next();
                kq0 kq0VarD = vt0Var3.d();
                Iterator it3 = it;
                nq0 nq0Var = kq0VarD.a;
                Iterator it4 = it2;
                if (nq0Var.equals(new nq0("proto"))) {
                    byte[] bArr = kq0VarD.b;
                    aVar = new xg.a();
                    aVar.d = bArr;
                } else if (nq0Var.equals(new nq0("json"))) {
                    String str4 = new String(kq0VarD.b, Charset.forName("UTF-8"));
                    aVar = new xg.a();
                    aVar.e = str4;
                } else {
                    ky0.i("CctTransportBackend");
                    String.format("Received event of unsupported encoding %s. Skipping...", nq0Var);
                    it2 = it4;
                    it = it3;
                }
                aVar.a = Long.valueOf(vt0Var3.e());
                aVar.c = Long.valueOf(vt0Var3.h());
                String str5 = vt0Var3.b().get("tz-offset");
                aVar.f = Long.valueOf(str5 == null ? 0L : Long.valueOf(str5).longValue());
                aVar.g = new ah(l82.b.b.get(vt0Var3.f("net-type")), l82.a.d.get(vt0Var3.f("mobile-subtype")));
                if (vt0Var3.c() != null) {
                    aVar.b = vt0Var3.c();
                }
                String strA = aVar.a == null ? " eventTimeMs" : "";
                if (aVar.c == null) {
                    strA = th3.a(strA, " eventUptimeMs");
                }
                if (aVar.f == null) {
                    strA = th3.a(strA, " timezoneOffsetSeconds");
                }
                if (!strA.isEmpty()) {
                    throw new IllegalStateException(th3.a("Missing required properties:", strA));
                }
                arrayList3.add(new xg(aVar.a.longValue(), aVar.b, aVar.c.longValue(), aVar.d, aVar.e, aVar.f.longValue(), aVar.g));
                it2 = it4;
                it = it3;
            }
            Iterator it5 = it;
            String strA2 = lValueOf == null ? " requestTimeMs" : "";
            if (lValueOf2 == null) {
                strA2 = th3.a(strA2, " requestUptimeMs");
            }
            if (!strA2.isEmpty()) {
                throw new IllegalStateException(th3.a("Missing required properties:", strA2));
            }
            arrayList2.add(new yg(lValueOf.longValue(), lValueOf2.longValue(), sgVar, numValueOf, str, arrayList3, wm2Var, null));
            it = it5;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|2|(1:4)(1:5)|6|(1:8)(7:9|(1:11)(2:12|(0))|16|22|17|20|21)|15|16|22|17|20|21) */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00d5, code lost:
    
        defpackage.ky0.i("CctTransportBackend");
     */
    @Override // defpackage.lo3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.vt0 b(defpackage.vt0 r5) {
        /*
            Method dump skipped, instruction units count: 232
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iy.b(vt0):vt0");
    }
}
