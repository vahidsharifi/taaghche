package defpackage;

import androidx.constraintlayout.motion.widget.Key;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.android.gms.location.places.PlacesStatusCodes;
import ir.mservices.mybook.BuildConfig;
import java.util.HashMap;
import java.util.Map;
import org.htmlcleaner.HtmlCleanerException;

/* JADX INFO: loaded from: classes3.dex */
public class kd3 {
    public static final a f = new a();
    public Map<String, ld3> a = new HashMap();
    public Map<Integer, ld3> b = new HashMap();
    public boolean c = true;
    public boolean d = true;
    public int e;

    public static class a extends kd3 {
    }

    public kd3() {
        a(new ld3("null", 0, "", true));
        a(new ld3("nbsp", 160, null, true));
        a(new ld3("iexcl", 161, null, true));
        a(new ld3("cent", 162, null, true));
        a(new ld3("pound", 163, null, true));
        a(new ld3("curren", 164, null, true));
        a(new ld3("yen", 165, null, true));
        a(new ld3("brvbar", 166, null, true));
        a(new ld3("sect", 167, null, true));
        a(new ld3("uml", 168, null, true));
        a(new ld3("copy", 169, null, true));
        a(new ld3("ordf", 170, null, true));
        a(new ld3("laquo", 171, null, true));
        a(new ld3("not", TsExtractor.TS_STREAM_TYPE_AC4, null, true));
        a(new ld3("shy", 173, null, true));
        a(new ld3("reg", 174, null, true));
        a(new ld3("macr", 175, null, true));
        a(new ld3("deg", 176, null, true));
        a(new ld3("plusmn", 177, null, true));
        a(new ld3("sup2", 178, null, true));
        a(new ld3("sup3", 179, null, true));
        a(new ld3("acute", 180, null, true));
        a(new ld3("micro", 181, null, true));
        a(new ld3("para", 182, null, true));
        a(new ld3("middot", 183, null, true));
        a(new ld3("cedil", 184, null, true));
        a(new ld3("sup1", 185, null, true));
        a(new ld3("ordm", 186, null, true));
        a(new ld3("raquo", 187, null, true));
        a(new ld3("frac14", TsExtractor.TS_PACKET_SIZE, null, true));
        a(new ld3("frac12", PsExtractor.PRIVATE_STREAM_1, null, true));
        a(new ld3("frac34", 190, null, true));
        a(new ld3("iquest", 191, null, true));
        a(new ld3("Agrave", PsExtractor.AUDIO_STREAM, null, true));
        a(new ld3("Aacute", 193, null, true));
        a(new ld3("Acirc", 194, null, true));
        a(new ld3("Atilde", 195, null, true));
        a(new ld3("Auml", 196, null, true));
        a(new ld3("Aring", 197, null, true));
        a(new ld3("AElig", 198, null, true));
        a(new ld3("Ccedil", 199, null, true));
        a(new ld3("Egrave", 200, null, true));
        a(new ld3("Eacute", 201, null, true));
        a(new ld3("Ecirc", 202, null, true));
        a(new ld3("Euml", 203, null, true));
        a(new ld3("Igrave", 204, null, true));
        a(new ld3("Iacute", 205, null, true));
        a(new ld3("Icirc", 206, null, true));
        a(new ld3("Iuml", 207, null, true));
        a(new ld3("ETH", 208, null, true));
        a(new ld3("Ntilde", 209, null, true));
        a(new ld3("Ograve", 210, null, true));
        a(new ld3("Oacute", 211, null, true));
        a(new ld3("Ocirc", 212, null, true));
        a(new ld3("Otilde", 213, null, true));
        a(new ld3("Ouml", 214, null, true));
        a(new ld3("times", 215, null, true));
        a(new ld3("Oslash", 216, null, true));
        a(new ld3("Ugrave", 217, null, true));
        a(new ld3("Uacute", 218, null, true));
        a(new ld3("Ucirc", 219, null, true));
        a(new ld3("Uuml", 220, null, true));
        a(new ld3("Yacute", 221, null, true));
        a(new ld3("THORN", 222, null, true));
        a(new ld3("szlig", 223, null, true));
        a(new ld3("agrave", 224, null, true));
        a(new ld3("aacute", 225, null, true));
        a(new ld3("acirc", 226, null, true));
        a(new ld3("atilde", 227, null, true));
        a(new ld3("auml", 228, null, true));
        a(new ld3("aring", 229, null, true));
        a(new ld3("aelig", 230, null, true));
        a(new ld3("ccedil", 231, null, true));
        a(new ld3("egrave", 232, null, true));
        a(new ld3("eacute", 233, null, true));
        a(new ld3("ecirc", 234, null, true));
        a(new ld3("euml", 235, null, true));
        a(new ld3("igrave", 236, null, true));
        a(new ld3("iacute", 237, null, true));
        a(new ld3("icirc", 238, null, true));
        a(new ld3("iuml", 239, null, true));
        a(new ld3("eth", PsExtractor.VIDEO_STREAM_MASK, null, true));
        a(new ld3("ntilde", 241, null, true));
        a(new ld3("ograve", 242, null, true));
        a(new ld3("oacute", 243, null, true));
        a(new ld3("ocirc", 244, null, true));
        a(new ld3("otilde", 245, null, true));
        a(new ld3("ouml", 246, null, true));
        a(new ld3("divide", 247, null, true));
        a(new ld3("oslash", 248, null, true));
        a(new ld3("ugrave", 249, null, true));
        a(new ld3("uacute", 250, null, true));
        a(new ld3("ucirc", 251, null, true));
        a(new ld3("uuml", 252, null, true));
        a(new ld3("yacute", 253, null, true));
        a(new ld3("thorn", 254, null, true));
        a(new ld3("yuml", 255, null, true));
        a(new ld3("OElig", 338, null, true));
        a(new ld3("oelig", 339, null, true));
        a(new ld3("Scaron", 352, null, true));
        a(new ld3("scaron", 353, null, true));
        a(new ld3("Yuml", 376, null, true));
        a(new ld3("fnof", 402, null, true));
        a(new ld3("circ", 710, null, true));
        a(new ld3("tilde", 732, null, true));
        if (this.c) {
            a(new ld3("Alpha", 913, null, true));
            a(new ld3("Beta", 914, null, true));
            a(new ld3(ExifInterface.TAG_GAMMA, 915, null, true));
            a(new ld3("Delta", 916, null, true));
            a(new ld3("Epsilon", 917, null, true));
            a(new ld3("Zeta", 918, null, true));
            a(new ld3("Eta", 919, null, true));
            a(new ld3("Theta", 920, null, true));
            a(new ld3("Iota", 921, null, true));
            a(new ld3("Kappa", 922, null, true));
            a(new ld3("Lambda", 923, null, true));
            a(new ld3("Mu", 924, null, true));
            a(new ld3("Nu", 925, null, true));
            a(new ld3("Xi", 926, null, true));
            a(new ld3("Omicron", 927, null, true));
            a(new ld3("Pi", 928, null, true));
            a(new ld3("Rho", 929, null, true));
            a(new ld3("Sigma", BuildConfig.VERSION_CODE, null, true));
            a(new ld3("Tau", 932, null, true));
            a(new ld3("Upsilon", 933, null, true));
            a(new ld3("Phi", 934, null, true));
            a(new ld3("Chi", 935, null, true));
            a(new ld3("Psi", 936, null, true));
            a(new ld3("Omega", 937, null, true));
            a(new ld3(Key.ALPHA, 945, null, true));
            a(new ld3("beta", 946, null, true));
            a(new ld3("gamma", 947, null, true));
            a(new ld3("delta", 948, null, true));
            a(new ld3("epsilon", 949, null, true));
            a(new ld3("zeta", 950, null, true));
            a(new ld3("eta", 951, null, true));
            a(new ld3("theta", 952, null, true));
            a(new ld3("iota", 953, null, true));
            a(new ld3("kappa", 954, null, true));
            a(new ld3("lambda", 955, null, true));
            a(new ld3("mu", 956, null, true));
            a(new ld3("nu", 957, null, true));
            a(new ld3("xi", 958, null, true));
            a(new ld3("omicron", 959, null, true));
            a(new ld3("pi", 960, null, true));
            a(new ld3("rho", 961, null, true));
            a(new ld3("sigmaf", 962, null, true));
            a(new ld3("sigma", 963, null, true));
            a(new ld3("tau", 964, null, true));
            a(new ld3("upsilon", 965, null, true));
            a(new ld3("phi", 966, null, true));
            a(new ld3("chi", 967, null, true));
            a(new ld3("psi", 968, null, true));
            a(new ld3("omega", 969, null, true));
            a(new ld3("thetasym", 977, null, true));
            a(new ld3("upsih", 978, null, true));
            a(new ld3("piv", 982, null, true));
        }
        a(new ld3("ensp", 8194, null, true));
        a(new ld3("emsp", 8195, null, true));
        a(new ld3("thinsp", 8201, null, true));
        a(new ld3("zwnj", 8204, null, true));
        a(new ld3("zwj", 8205, null, true));
        a(new ld3("lrm", 8206, null, true));
        a(new ld3("rlm", 8207, null, true));
        a(new ld3("ndash", 8211, null, true));
        a(new ld3("mdash", 8212, null, true));
        a(new ld3("lsquo", 8216, null, true));
        a(new ld3("rsquo", 8217, null, true));
        a(new ld3("sbquo", 8218, null, true));
        a(new ld3("ldquo", 8220, null, true));
        a(new ld3("rdquo", 8221, null, true));
        a(new ld3("bdquo", 8222, null, true));
        a(new ld3("dagger", 8224, null, true));
        a(new ld3("Dagger", 8225, null, true));
        a(new ld3("bull", 8226, null, true));
        a(new ld3("hellip", 8230, null, true));
        a(new ld3("permil", 8240, null, true));
        a(new ld3("prime", 8242, null, true));
        a(new ld3("Prime", 8243, null, true));
        a(new ld3("lsaquo", 8249, null, true));
        a(new ld3("rsaquo", 8250, null, true));
        a(new ld3("oline", 8254, null, true));
        a(new ld3("frasl", 8260, null, true));
        a(new ld3("euro", 8364, null, true));
        a(new ld3("image", 8465, null, true));
        a(new ld3("weierp", 8472, null, true));
        a(new ld3("real", 8476, null, true));
        a(new ld3("trade", 8482, null, true));
        a(new ld3("alefsym", 8501, null, true));
        a(new ld3("larr", 8592, null, true));
        a(new ld3("uarr", 8593, null, true));
        a(new ld3("rarr", 8594, null, true));
        a(new ld3("darr", 8595, null, true));
        a(new ld3("harr", 8596, null, true));
        a(new ld3("crarr", 8629, null, true));
        a(new ld3("lArr", 8656, null, true));
        a(new ld3("uArr", 8657, null, true));
        a(new ld3("rArr", 8658, null, true));
        a(new ld3("dArr", 8659, null, true));
        a(new ld3("hArr", 8660, null, true));
        if (this.d) {
            a(new ld3("forall", 8704, null, true));
            a(new ld3("part", 8706, null, true));
            a(new ld3("exist", 8707, null, true));
            a(new ld3("empty", 8709, null, true));
            a(new ld3("nabla", 8711, null, true));
            a(new ld3("isin", 8712, null, true));
            a(new ld3("notin", 8713, null, true));
            a(new ld3("ni", 8715, null, true));
            a(new ld3("prod", 8719, null, true));
            a(new ld3("sum", 8721, null, true));
            a(new ld3("minus", 8722, null, true));
            a(new ld3("lowast", 8727, null, true));
            a(new ld3("radic", 8730, null, true));
            a(new ld3("prop", 8733, null, true));
            a(new ld3("infin", 8734, null, true));
            a(new ld3("ang", 8736, null, true));
            a(new ld3("and", 8743, null, true));
            a(new ld3("or", 8744, null, true));
            a(new ld3("cap", 8745, null, true));
            a(new ld3("cup", 8746, null, true));
            a(new ld3("int", 8747, null, true));
            a(new ld3("there4", 8756, null, true));
            a(new ld3("sim", 8764, null, true));
            a(new ld3("cong", 8773, null, true));
            a(new ld3("asymp", 8776, null, true));
            a(new ld3("ne", 8800, null, true));
            a(new ld3("equiv", 8801, null, true));
            a(new ld3("le", 8804, null, true));
            a(new ld3("ge", 8805, null, true));
            a(new ld3("sub", 8834, null, true));
            a(new ld3("sup", 8835, null, true));
            a(new ld3("nsub", 8836, null, true));
            a(new ld3("sube", 8838, null, true));
            a(new ld3("supe", 8839, null, true));
            a(new ld3("oplus", 8853, null, true));
            a(new ld3("otimes", 8855, null, true));
            a(new ld3("perp", 8869, null, true));
            a(new ld3("sdot", 8901, null, true));
            a(new ld3("lceil", 8968, null, true));
            a(new ld3("rceil", 8969, null, true));
            a(new ld3("lfloor", 8970, null, true));
            a(new ld3("rfloor", 8971, null, true));
            a(new ld3("lang", PlacesStatusCodes.USAGE_LIMIT_EXCEEDED, null, true));
            a(new ld3("rang", PlacesStatusCodes.KEY_INVALID, null, true));
            a(new ld3("loz", 9674, null, true));
            a(new ld3("spades", 9824, null, true));
            a(new ld3("clubs", 9827, null, true));
            a(new ld3("hearts", 9829, null, true));
            a(new ld3("diams", 9830, null, true));
        }
        a(new ld3("amp", 38, null, false));
        a(new ld3("lt", 60, null, false));
        a(new ld3("gt", 62, null, false));
        a(new ld3("quot", 34, null, false));
        a(new ld3("apos", 39, "'", false));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.HashMap, java.util.Map<java.lang.String, ld3>] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.HashMap, java.util.Map<java.lang.Integer, ld3>] */
    public final void a(ld3 ld3Var) {
        ld3 ld3Var2 = (ld3) this.a.put(ld3Var.a, ld3Var);
        if (ld3Var2 != null) {
            throw new HtmlCleanerException("replaced " + ld3Var2 + " with " + ld3Var);
        }
        ld3 ld3Var3 = (ld3) this.b.put(Integer.valueOf(ld3Var.b), ld3Var);
        if (ld3Var3 == null) {
            this.e = Math.max(this.e, ld3Var.a.length());
            return;
        }
        throw new HtmlCleanerException("replaced " + ld3Var3 + " with " + ld3Var);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.HashMap, java.util.Map<java.lang.String, ld3>] */
    public final ld3 b(String str) {
        if (str.length() == 0) {
            return null;
        }
        int i = str.charAt(0) == '&' ? 1 : 0;
        int iIndexOf = str.indexOf(59);
        return (ld3) this.a.get(iIndexOf < 0 ? str.substring(i) : str.substring(i, iIndexOf));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.HashMap, java.util.Map<java.lang.Integer, ld3>] */
    public final ld3 c(int i) {
        return (ld3) this.b.get(Integer.valueOf(i));
    }
}
