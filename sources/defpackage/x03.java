package defpackage;

import android.graphics.Matrix;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.caverock.androidsvg.SVGParseException;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import defpackage.pt;
import defpackage.sk2;
import defpackage.v03;
import io.adtrace.sdk.Constants;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.zip.GZIPInputStream;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import org.xml.sax.ext.DefaultHandler2;

/* JADX INFO: loaded from: classes.dex */
public final class x03 extends DefaultHandler2 {
    public static HashMap<String, Integer> j;
    public static HashMap<String, v03.n> k;
    public static HashMap<String, Integer> l;
    public static HashMap<String, sk2.a> m;
    public int d;
    public v03 a = null;
    public v03.h0 b = null;
    public boolean c = false;
    public boolean e = false;
    public b f = null;
    public StringBuilder g = null;
    public boolean h = false;
    public StringBuilder i = null;

    public enum a {
        CLASS,
        clip,
        clip_path,
        clipPathUnits,
        clip_rule,
        color,
        cx,
        cy,
        direction,
        dx,
        dy,
        fx,
        fy,
        d,
        display,
        fill,
        fill_rule,
        fill_opacity,
        font,
        font_family,
        font_size,
        font_weight,
        font_style,
        gradientTransform,
        gradientUnits,
        height,
        href,
        /* JADX INFO: Fake field, exist only in values array */
        id,
        marker,
        marker_start,
        marker_mid,
        marker_end,
        markerHeight,
        markerUnits,
        markerWidth,
        mask,
        maskContentUnits,
        maskUnits,
        media,
        offset,
        opacity,
        orient,
        overflow,
        pathLength,
        patternContentUnits,
        patternTransform,
        patternUnits,
        points,
        preserveAspectRatio,
        r,
        refX,
        refY,
        requiredFeatures,
        requiredExtensions,
        requiredFormats,
        requiredFonts,
        rx,
        ry,
        solid_color,
        solid_opacity,
        spreadMethod,
        startOffset,
        stop_color,
        stop_opacity,
        stroke,
        stroke_dasharray,
        stroke_dashoffset,
        stroke_linecap,
        stroke_linejoin,
        stroke_miterlimit,
        stroke_opacity,
        stroke_width,
        style,
        systemLanguage,
        text_anchor,
        text_decoration,
        transform,
        type,
        vector_effect,
        version,
        viewBox,
        width,
        x,
        y,
        x1,
        y1,
        x2,
        y2,
        viewport_fill,
        viewport_fill_opacity,
        visibility,
        UNSUPPORTED;

        public static HashMap<String, a> S0 = new HashMap<>();

        public static a a(String str) {
            a aVar = UNSUPPORTED;
            a aVar2 = CLASS;
            a aVar3 = S0.get(str);
            if (aVar3 != null) {
                return aVar3;
            }
            if (str.equals("class")) {
                S0.put(str, aVar2);
                return aVar2;
            }
            if (str.indexOf(95) != -1) {
                S0.put(str, aVar);
                return aVar;
            }
            try {
                a aVarValueOf = valueOf(str.replace('-', '_'));
                if (aVarValueOf != aVar2) {
                    S0.put(str, aVarValueOf);
                    return aVarValueOf;
                }
            } catch (IllegalArgumentException unused) {
            }
            S0.put(str, aVar);
            return aVar;
        }
    }

    public enum b {
        svg,
        a,
        circle,
        clipPath,
        defs,
        desc,
        ellipse,
        g,
        image,
        line,
        linearGradient,
        marker,
        mask,
        path,
        pattern,
        polygon,
        polyline,
        radialGradient,
        rect,
        solidColor,
        stop,
        style,
        SWITCH,
        symbol,
        text,
        textPath,
        title,
        tref,
        tspan,
        use,
        view,
        UNSUPPORTED;

        public static HashMap<String, b> L = new HashMap<>();

        public static b a(String str) {
            b bVar = SWITCH;
            b bVar2 = L.get(str);
            if (bVar2 != null) {
                return bVar2;
            }
            if (str.equals("switch")) {
                L.put(str, bVar);
                return bVar;
            }
            try {
                b bVarValueOf = valueOf(str);
                if (bVarValueOf != bVar) {
                    L.put(str, bVarValueOf);
                    return bVarValueOf;
                }
            } catch (IllegalArgumentException unused) {
            }
            HashMap<String, b> map = L;
            b bVar3 = UNSUPPORTED;
            map.put(str, bVar3);
            return bVar3;
        }
    }

    public static class c {
        public String a;
        public int c;
        public int b = 0;
        public ia2 d = new ia2();

        public c(String str) {
            this.c = 0;
            String strTrim = str.trim();
            this.a = strTrim;
            this.c = strTrim.length();
        }

        public final int a() {
            int i = this.b;
            int i2 = this.c;
            if (i == i2) {
                return -1;
            }
            int i3 = i + 1;
            this.b = i3;
            if (i3 < i2) {
                return this.a.charAt(i3);
            }
            return -1;
        }

        public final Boolean b(Object obj) {
            if (obj == null) {
                return null;
            }
            q();
            int i = this.b;
            if (i == this.c) {
                return null;
            }
            char cCharAt = this.a.charAt(i);
            if (cCharAt != '0' && cCharAt != '1') {
                return null;
            }
            this.b++;
            return Boolean.valueOf(cCharAt == '1');
        }

        public final float c(float f) {
            if (f == Float.NaN) {
                return Float.NaN;
            }
            q();
            return j();
        }

        public final boolean d(char c) {
            int i = this.b;
            boolean z = i < this.c && this.a.charAt(i) == c;
            if (z) {
                this.b++;
            }
            return z;
        }

        public final boolean e(String str) {
            int length = str.length();
            int i = this.b;
            boolean z = i <= this.c - length && this.a.substring(i, i + length).equals(str);
            if (z) {
                this.b += length;
            }
            return z;
        }

        public final boolean f() {
            return this.b == this.c;
        }

        public final boolean g(int i) {
            return i == 32 || i == 10 || i == 13 || i == 9;
        }

        public final Integer h() {
            int i = this.b;
            if (i == this.c) {
                return null;
            }
            String str = this.a;
            this.b = i + 1;
            return Integer.valueOf(str.charAt(i));
        }

        public final Float i() {
            ja2 ja2VarA = ja2.a(this.a, this.b, this.c);
            if (ja2VarA == null) {
                return null;
            }
            this.b = ja2VarA.a;
            return Float.valueOf(ja2VarA.b());
        }

        /* JADX WARN: Code restructure failed: missing block: B:78:0x00fa, code lost:
        
            if (r1.a != r7) goto L80;
         */
        /* JADX WARN: Code restructure failed: missing block: B:80:0x00fe, code lost:
        
            if (r6 == false) goto L82;
         */
        /* JADX WARN: Code restructure failed: missing block: B:81:0x0100, code lost:
        
            r14 = r14 - r9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:82:0x0102, code lost:
        
            r14 = r14 + r9;
         */
        /* JADX WARN: Removed duplicated region for block: B:102:0x0141  */
        /* JADX WARN: Removed duplicated region for block: B:110:0x008d A[EDGE_INSN: B:110:0x008d->B:40:0x008d BREAK  A[LOOP:0: B:13:0x0036->B:39:0x0083], SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0043  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x0097  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x0099  */
        /* JADX WARN: Removed duplicated region for block: B:48:0x009e A[PHI: r13
          0x009e: PHI (r13v2 int) = (r13v1 int), (r13v4 int) binds: [B:44:0x0097, B:47:0x009d] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:49:0x00a0  */
        /* JADX WARN: Removed duplicated region for block: B:4:0x000e A[EDGE_INSN: B:111:0x000e->B:4:0x000e BREAK  A[LOOP:0: B:13:0x0036->B:39:0x0083, LOOP_LABEL: LOOP:0: B:13:0x0036->B:39:0x0083], EDGE_INSN: B:112:0x000e->B:4:0x000e BREAK  A[LOOP:0: B:13:0x0036->B:39:0x0083], EDGE_INSN: B:107:0x000e->B:4:0x000e BREAK  A[LOOP:0: B:13:0x0036->B:39:0x0083], EDGE_INSN: B:121:0x000e->B:4:0x000e BREAK  A[LOOP:2: B:68:0x00d6->B:76:0x00eb]] */
        /* JADX WARN: Removed duplicated region for block: B:83:0x0103 A[PHI: r14
          0x0103: PHI (r14v3 int) = (r14v2 int), (r14v4 int), (r14v5 int), (r14v2 int) binds: [B:51:0x00a6, B:82:0x0102, B:81:0x0100, B:55:0x00b2] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final float j() {
            /*
                Method dump skipped, instruction units count: 335
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: x03.c.j():float");
        }

        public final v03.n k() {
            Float fI = i();
            if (fI == null) {
                return null;
            }
            int iO = o();
            return iO == 0 ? new v03.n(fI.floatValue(), 1) : new v03.n(fI.floatValue(), iO);
        }

        public final String l() {
            if (f()) {
                return null;
            }
            int i = this.b;
            char cCharAt = this.a.charAt(i);
            if (cCharAt != '\'' && cCharAt != '\"') {
                return null;
            }
            int iA = a();
            while (iA != -1 && iA != cCharAt) {
                iA = a();
            }
            if (iA == -1) {
                this.b = i;
                return null;
            }
            int i2 = this.b + 1;
            this.b = i2;
            return this.a.substring(i + 1, i2 - 1);
        }

        public final String m() {
            return n(' ');
        }

        public final String n(char c) {
            if (f()) {
                return null;
            }
            char cCharAt = this.a.charAt(this.b);
            if (g(cCharAt) || cCharAt == c) {
                return null;
            }
            int i = this.b;
            int iA = a();
            while (iA != -1 && iA != c && !g(iA)) {
                iA = a();
            }
            return this.a.substring(i, this.b);
        }

        public final int o() {
            if (f()) {
                return 0;
            }
            if (this.a.charAt(this.b) == '%') {
                this.b++;
                return 9;
            }
            int i = this.b;
            if (i > this.c - 2) {
                return 0;
            }
            try {
                int iG = jt0.g(this.a.substring(i, i + 2).toLowerCase(Locale.US));
                this.b += 2;
                return iG;
            } catch (IllegalArgumentException unused) {
                return 0;
            }
        }

        public final Float p() {
            q();
            ja2 ja2VarA = ja2.a(this.a, this.b, this.c);
            if (ja2VarA == null) {
                return null;
            }
            this.b = ja2VarA.a;
            return Float.valueOf(ja2VarA.b());
        }

        public final boolean q() {
            r();
            int i = this.b;
            if (i == this.c || this.a.charAt(i) != ',') {
                return false;
            }
            this.b++;
            r();
            return true;
        }

        public final void r() {
            while (true) {
                int i = this.b;
                if (i >= this.c || !g(this.a.charAt(i))) {
                    return;
                } else {
                    this.b++;
                }
            }
        }
    }

    public static v03.m0 A(String str, String str2) throws SAXException {
        if (!str.startsWith("url(")) {
            return p(str);
        }
        int iIndexOf = str.indexOf(")");
        if (iIndexOf == -1) {
            throw new SAXException(ze.d("Bad ", str2, " attribute. Unterminated url() reference"));
        }
        String strTrim = str.substring(4, iIndexOf).trim();
        String strTrim2 = str.substring(iIndexOf + 1).trim();
        return new v03.s(strTrim, strTrim2.length() > 0 ? p(strTrim2) : null);
    }

    public static void B(v03.n0 n0Var, String str) throws SAXException {
        int i;
        if (m == null) {
            synchronized (x03.class) {
                HashMap<String, sk2.a> map = new HashMap<>(10);
                m = map;
                map.put("none", sk2.a.None);
                m.put("xMinYMin", sk2.a.XMinYMin);
                m.put("xMidYMin", sk2.a.XMidYMin);
                m.put("xMaxYMin", sk2.a.XMaxYMin);
                m.put("xMinYMid", sk2.a.XMinYMid);
                m.put("xMidYMid", sk2.a.XMidYMid);
                m.put("xMaxYMid", sk2.a.XMaxYMid);
                m.put("xMinYMax", sk2.a.XMinYMax);
                m.put("xMidYMax", sk2.a.XMidYMax);
                m.put("xMaxYMax", sk2.a.XMaxYMax);
            }
        }
        c cVar = new c(str);
        cVar.r();
        String strM = cVar.m();
        if ("defer".equals(strM)) {
            cVar.r();
            strM = cVar.m();
        }
        sk2.a aVar = m.get(strM);
        cVar.r();
        if (cVar.f()) {
            i = 0;
        } else {
            String strM2 = cVar.m();
            if (strM2.equals("meet")) {
                i = 1;
            } else {
                if (!strM2.equals("slice")) {
                    throw new SAXException(th3.a("Invalid preserveAspectRatio definition: ", str));
                }
                i = 2;
            }
        }
        n0Var.n = new sk2(aVar, i);
    }

    public static void D(v03.c0 c0Var, String str, String str2) throws SAXException {
        Boolean bool;
        String strN;
        v03.n nVarK;
        if (str2.length() == 0 || str2.equals("inherit")) {
            return;
        }
        int iOrdinal = a.a(str).ordinal();
        v03.b bVar = null;
        nVarArr = null;
        nVarArr = null;
        v03.n[] nVarArr = null;
        String strSubstring = null;
        int i = 5;
        if (iOrdinal == 1) {
            if (!TtmlNode.TEXT_EMPHASIS_AUTO.equals(str2)) {
                if (!str2.toLowerCase(Locale.US).startsWith("rect(")) {
                    throw new SAXException("Invalid clip attribute shape. Only rect() is supported.");
                }
                c cVar = new c(str2.substring(5));
                cVar.r();
                v03.n nVarY = y(cVar);
                cVar.q();
                v03.n nVarY2 = y(cVar);
                cVar.q();
                v03.n nVarY3 = y(cVar);
                cVar.q();
                v03.n nVarY4 = y(cVar);
                cVar.r();
                if (!cVar.d(')')) {
                    throw new SAXException(th3.a("Bad rect() clip definition: ", str2));
                }
                bVar = new v03.b(nVarY, nVarY2, nVarY3, nVarY4);
            }
            c0Var.B = bVar;
            c0Var.a |= 1048576;
            return;
        }
        if (iOrdinal == 2) {
            c0Var.J = v(str2, str);
            c0Var.a |= 268435456;
            return;
        }
        if (iOrdinal == 4) {
            c0Var.K = q(str2);
            c0Var.a |= 536870912;
            return;
        }
        if (iOrdinal == 5) {
            c0Var.n = n(str2);
            c0Var.a |= 4096;
            return;
        }
        if (iOrdinal == 8) {
            if (!"ltr".equals(str2)) {
                if (!"rtl".equals(str2)) {
                    throw new SAXException(th3.a("Invalid direction property: ", str2));
                }
                i = 2;
            }
            c0Var.y = i;
            c0Var.a |= 68719476736L;
            return;
        }
        if (iOrdinal == 35) {
            c0Var.L = v(str2, str);
            c0Var.a |= 1073741824;
            return;
        }
        if (iOrdinal == 40) {
            c0Var.m = z(str2);
            c0Var.a |= 2048;
            return;
        }
        if (iOrdinal == 42) {
            if ("visible".equals(str2) || TtmlNode.TEXT_EMPHASIS_AUTO.equals(str2)) {
                bool = Boolean.TRUE;
            } else {
                if (!"hidden".equals(str2) && !"scroll".equals(str2)) {
                    throw new SAXException(th3.a("Invalid toverflow property: ", str2));
                }
                bool = Boolean.FALSE;
            }
            c0Var.A = bool;
            c0Var.a |= 524288;
            return;
        }
        if (iOrdinal == 78) {
            if (!"none".equals(str2)) {
                if (!"non-scaling-stroke".equals(str2)) {
                    throw new SAXException(th3.a("Invalid vector-effect property: ", str2));
                }
                i = 2;
            }
            c0Var.Q = i;
            c0Var.a |= 34359738368L;
            return;
        }
        if (iOrdinal == 58) {
            if (str2.equals("currentColor")) {
                c0Var.M = v03.f.a;
            } else {
                c0Var.M = n(str2);
            }
            c0Var.a |= 2147483648L;
            return;
        }
        if (iOrdinal == 59) {
            c0Var.N = z(str2);
            c0Var.a |= 4294967296L;
            return;
        }
        if (iOrdinal == 74) {
            if (!TtmlNode.START.equals(str2)) {
                if ("middle".equals(str2)) {
                    i = 2;
                } else {
                    if (!TtmlNode.END.equals(str2)) {
                        throw new SAXException(th3.a("Invalid text-anchor property: ", str2));
                    }
                    i = 3;
                }
            }
            c0Var.z = i;
            c0Var.a |= 262144;
            return;
        }
        if (iOrdinal == 75) {
            if ("none".equals(str2)) {
                i = 1;
            } else if (TtmlNode.UNDERLINE.equals(str2)) {
                i = 2;
            } else if ("overline".equals(str2)) {
                i = 3;
            } else if ("line-through".equals(str2)) {
                i = 4;
            } else if (!"blink".equals(str2)) {
                throw new SAXException(th3.a("Invalid text-decoration property: ", str2));
            }
            c0Var.s = i;
            c0Var.a |= 131072;
            return;
        }
        switch (iOrdinal) {
            case 14:
                if (str2.indexOf(124) < 0) {
                    if ("|inline|block|list-item|run-in|compact|marker|table|inline-table|table-row-group|table-header-group|table-footer-group|table-row|table-column-group|table-column|table-cell|table-caption|none|".indexOf('|' + str2 + '|') != -1) {
                        c0Var.F = Boolean.valueOf(!str2.equals("none"));
                        c0Var.a |= 16777216;
                        return;
                    }
                }
                throw new SAXException(th3.a("Invalid value for \"display\" attribute: ", str2));
            case 15:
                c0Var.b = A(str2, "fill");
                c0Var.a |= 1;
                return;
            case 16:
                c0Var.c = q(str2);
                c0Var.a |= 2;
                return;
            case 17:
                c0Var.d = z(str2);
                c0Var.a |= 4;
                return;
            case 18:
                if ("|caption|icon|menu|message-box|small-caption|status-bar|".indexOf('|' + str2 + '|') != -1) {
                    return;
                }
                c cVar2 = new c(str2);
                int iA = 0;
                Integer num = null;
                String str3 = null;
                while (true) {
                    strN = cVar2.n('/');
                    cVar2.r();
                    if (strN == null) {
                        throw new SAXException("Invalid font style attribute: missing font size and family");
                    }
                    if (num == null || iA == 0) {
                        if (!strN.equals(Constants.NORMAL) && (num != null || (num = l.get(strN)) == null)) {
                            if (iA != 0 || (iA = a(strN)) == 0) {
                                if (str3 == null && strN.equals("small-caps")) {
                                    str3 = strN;
                                }
                            }
                        }
                    }
                }
                v03.n nVarU = u(strN);
                if (cVar2.d('/')) {
                    cVar2.r();
                    String strM = cVar2.m();
                    if (strM == null) {
                        throw new SAXException("Invalid font style attribute: missing line-height");
                    }
                    w(strM);
                    cVar2.r();
                }
                if (!cVar2.f()) {
                    int i2 = cVar2.b;
                    cVar2.b = cVar2.c;
                    strSubstring = cVar2.a.substring(i2);
                }
                c0Var.o = t(strSubstring);
                c0Var.p = nVarU;
                c0Var.q = Integer.valueOf(num != null ? num.intValue() : 400);
                c0Var.r = iA != 0 ? iA : 1;
                c0Var.a |= 122880;
                return;
            case 19:
                c0Var.o = t(str2);
                c0Var.a |= 8192;
                return;
            case 20:
                c0Var.p = u(str2);
                c0Var.a |= 16384;
                return;
            case 21:
                if (l == null) {
                    synchronized (x03.class) {
                        HashMap<String, Integer> map = new HashMap<>(13);
                        l = map;
                        map.put(Constants.NORMAL, 400);
                        l.put(TtmlNode.BOLD, Integer.valueOf(com.google.firebase.perf.util.Constants.FROZEN_FRAME_TIME));
                        l.put("bolder", 1);
                        l.put("lighter", -1);
                        l.put("100", 100);
                        l.put("200", 200);
                        l.put("300", 300);
                        l.put("400", 400);
                        l.put("500", 500);
                        l.put("600", 600);
                        l.put("700", Integer.valueOf(com.google.firebase.perf.util.Constants.FROZEN_FRAME_TIME));
                        l.put("800", 800);
                        l.put("900", 900);
                    }
                }
                Integer num2 = l.get(str2);
                if (num2 == null) {
                    throw new SAXException(th3.a("Invalid font-weight property: ", str2));
                }
                c0Var.q = num2;
                c0Var.a |= 32768;
                return;
            case 22:
                int iA2 = a(str2);
                if (iA2 == 0) {
                    throw new SAXException(th3.a("Invalid font-style property: ", str2));
                }
                c0Var.r = iA2;
                c0Var.a |= 65536;
                return;
            default:
                switch (iOrdinal) {
                    case 28:
                        String strV = v(str2, str);
                        c0Var.C = strV;
                        c0Var.D = strV;
                        c0Var.E = strV;
                        c0Var.a |= 14680064;
                        return;
                    case 29:
                        c0Var.C = v(str2, str);
                        c0Var.a |= 2097152;
                        return;
                    case 30:
                        c0Var.D = v(str2, str);
                        c0Var.a |= 4194304;
                        return;
                    case 31:
                        c0Var.E = v(str2, str);
                        c0Var.a |= 8388608;
                        return;
                    default:
                        switch (iOrdinal) {
                            case 62:
                                if (str2.equals("currentColor")) {
                                    c0Var.H = v03.f.a;
                                } else {
                                    c0Var.H = n(str2);
                                }
                                c0Var.a |= 67108864;
                                return;
                            case 63:
                                c0Var.I = z(str2);
                                c0Var.a |= 134217728;
                                return;
                            case 64:
                                c0Var.e = A(str2, "stroke");
                                c0Var.a |= 8;
                                return;
                            case 65:
                                if ("none".equals(str2)) {
                                    c0Var.k = null;
                                } else {
                                    c cVar3 = new c(str2);
                                    cVar3.r();
                                    if (!cVar3.f() && (nVarK = cVar3.k()) != null) {
                                        if (nVarK.f()) {
                                            throw new SAXException(th3.a("Invalid stroke-dasharray. Dash segemnts cannot be negative: ", str2));
                                        }
                                        float f = nVarK.a;
                                        ArrayList arrayList = new ArrayList();
                                        arrayList.add(nVarK);
                                        while (!cVar3.f()) {
                                            cVar3.q();
                                            v03.n nVarK2 = cVar3.k();
                                            if (nVarK2 == null) {
                                                throw new SAXException(th3.a("Invalid stroke-dasharray. Non-Length content found: ", str2));
                                            }
                                            if (nVarK2.f()) {
                                                throw new SAXException(th3.a("Invalid stroke-dasharray. Dash segemnts cannot be negative: ", str2));
                                            }
                                            arrayList.add(nVarK2);
                                            f += nVarK2.a;
                                        }
                                        if (f != 0.0f) {
                                            nVarArr = (v03.n[]) arrayList.toArray(new v03.n[arrayList.size()]);
                                        }
                                    }
                                    c0Var.k = nVarArr;
                                }
                                c0Var.a |= 512;
                                return;
                            case 66:
                                c0Var.l = w(str2);
                                c0Var.a |= 1024;
                                return;
                            case 67:
                                if (!"butt".equals(str2)) {
                                    if ("round".equals(str2)) {
                                        i = 2;
                                    } else {
                                        if (!"square".equals(str2)) {
                                            throw new SAXException(th3.a("Invalid stroke-linecap property: ", str2));
                                        }
                                        i = 3;
                                    }
                                }
                                c0Var.h = i;
                                c0Var.a |= 64;
                                return;
                            case 68:
                                if (!"miter".equals(str2)) {
                                    if ("round".equals(str2)) {
                                        i = 2;
                                    } else {
                                        if (!"bevel".equals(str2)) {
                                            throw new SAXException(th3.a("Invalid stroke-linejoin property: ", str2));
                                        }
                                        i = 3;
                                    }
                                }
                                c0Var.i = i;
                                c0Var.a |= 128;
                                return;
                            case 69:
                                c0Var.j = r(str2);
                                c0Var.a |= 256;
                                return;
                            case 70:
                                c0Var.f = z(str2);
                                c0Var.a |= 16;
                                return;
                            case 71:
                                c0Var.g = w(str2);
                                c0Var.a |= 32;
                                return;
                            default:
                                switch (iOrdinal) {
                                    case 88:
                                        if (str2.equals("currentColor")) {
                                            c0Var.O = v03.f.a;
                                        } else {
                                            c0Var.O = n(str2);
                                        }
                                        c0Var.a |= 8589934592L;
                                        return;
                                    case 89:
                                        c0Var.P = Float.valueOf(z(str2));
                                        c0Var.a |= 17179869184L;
                                        return;
                                    case 90:
                                        if (str2.indexOf(124) < 0) {
                                            if ("|visible|hidden|collapse|".indexOf('|' + str2 + '|') != -1) {
                                                c0Var.G = Boolean.valueOf(str2.equals("visible"));
                                                c0Var.a |= 33554432;
                                                return;
                                            }
                                        }
                                        throw new SAXException(th3.a("Invalid value for \"visibility\" attribute: ", str2));
                                    default:
                                        return;
                                }
                        }
                }
        }
    }

    public static int a(String str) {
        if (TtmlNode.ITALIC.equals(str)) {
            return 2;
        }
        if (Constants.NORMAL.equals(str)) {
            return 1;
        }
        return "oblique".equals(str) ? 3 : 0;
    }

    public static synchronized void c() {
        HashMap<String, Integer> map = new HashMap<>();
        j = map;
        map.put("aliceblue", 15792383);
        j.put("antiquewhite", 16444375);
        j.put("aqua", 65535);
        j.put("aquamarine", 8388564);
        j.put("azure", 15794175);
        j.put("beige", 16119260);
        j.put("bisque", 16770244);
        j.put("black", 0);
        j.put("blanchedalmond", 16772045);
        j.put("blue", 255);
        j.put("blueviolet", 9055202);
        j.put("brown", 10824234);
        j.put("burlywood", 14596231);
        j.put("cadetblue", 6266528);
        j.put("chartreuse", 8388352);
        j.put("chocolate", 13789470);
        j.put("coral", 16744272);
        j.put("cornflowerblue", 6591981);
        j.put("cornsilk", 16775388);
        j.put("crimson", 14423100);
        j.put("cyan", 65535);
        j.put("darkblue", 139);
        j.put("darkcyan", 35723);
        j.put("darkgoldenrod", 12092939);
        j.put("darkgray", 11119017);
        j.put("darkgreen", 25600);
        j.put("darkgrey", 11119017);
        j.put("darkkhaki", 12433259);
        j.put("darkmagenta", 9109643);
        j.put("darkolivegreen", 5597999);
        j.put("darkorange", 16747520);
        j.put("darkorchid", 10040012);
        j.put("darkred", 9109504);
        j.put("darksalmon", 15308410);
        j.put("darkseagreen", 9419919);
        j.put("darkslateblue", 4734347);
        j.put("darkslategray", 3100495);
        j.put("darkslategrey", 3100495);
        j.put("darkturquoise", 52945);
        j.put("darkviolet", 9699539);
        j.put("deeppink", 16716947);
        j.put("deepskyblue", 49151);
        j.put("dimgray", 6908265);
        j.put("dimgrey", 6908265);
        j.put("dodgerblue", 2003199);
        j.put("firebrick", 11674146);
        j.put("floralwhite", 16775920);
        j.put("forestgreen", 2263842);
        j.put("fuchsia", 16711935);
        j.put("gainsboro", 14474460);
        j.put("ghostwhite", 16316671);
        j.put("gold", 16766720);
        j.put("goldenrod", 14329120);
        j.put("gray", 8421504);
        j.put("green", 32768);
        j.put("greenyellow", 11403055);
        j.put("grey", 8421504);
        j.put("honeydew", 15794160);
        j.put("hotpink", 16738740);
        j.put("indianred", 13458524);
        j.put("indigo", 4915330);
        j.put("ivory", 16777200);
        j.put("khaki", 15787660);
        j.put("lavender", 15132410);
        j.put("lavenderblush", 16773365);
        j.put("lawngreen", 8190976);
        j.put("lemonchiffon", 16775885);
        j.put("lightblue", 11393254);
        j.put("lightcoral", 15761536);
        j.put("lightcyan", 14745599);
        j.put("lightgoldenrodyellow", 16448210);
        j.put("lightgray", 13882323);
        j.put("lightgreen", 9498256);
        j.put("lightgrey", 13882323);
        j.put("lightpink", 16758465);
        j.put("lightsalmon", 16752762);
        j.put("lightseagreen", 2142890);
        j.put("lightskyblue", 8900346);
        j.put("lightslategray", 7833753);
        j.put("lightslategrey", 7833753);
        j.put("lightsteelblue", 11584734);
        j.put("lightyellow", 16777184);
        j.put("lime", 65280);
        j.put("limegreen", 3329330);
        j.put("linen", 16445670);
        j.put("magenta", 16711935);
        j.put("maroon", 8388608);
        j.put("mediumaquamarine", 6737322);
        j.put("mediumblue", 205);
        j.put("mediumorchid", 12211667);
        j.put("mediumpurple", 9662683);
        j.put("mediumseagreen", 3978097);
        j.put("mediumslateblue", 8087790);
        j.put("mediumspringgreen", 64154);
        j.put("mediumturquoise", 4772300);
        j.put("mediumvioletred", 13047173);
        j.put("midnightblue", 1644912);
        j.put("mintcream", 16121850);
        j.put("mistyrose", 16770273);
        j.put("moccasin", 16770229);
        j.put("navajowhite", 16768685);
        j.put("navy", 128);
        j.put("oldlace", 16643558);
        j.put("olive", 8421376);
        j.put("olivedrab", 7048739);
        j.put("orange", 16753920);
        j.put("orangered", 16729344);
        j.put("orchid", 14315734);
        j.put("palegoldenrod", 15657130);
        j.put("palegreen", 10025880);
        j.put("paleturquoise", 11529966);
        j.put("palevioletred", 14381203);
        j.put("papayawhip", 16773077);
        j.put("peachpuff", 16767673);
        j.put("peru", 13468991);
        j.put("pink", 16761035);
        j.put("plum", 14524637);
        j.put("powderblue", 11591910);
        j.put("purple", 8388736);
        j.put("red", Integer.valueOf(ItemTouchHelper.ACTION_MODE_DRAG_MASK));
        j.put("rosybrown", 12357519);
        j.put("royalblue", 4286945);
        j.put("saddlebrown", 9127187);
        j.put("salmon", 16416882);
        j.put("sandybrown", 16032864);
        j.put("seagreen", 3050327);
        j.put("seashell", 16774638);
        j.put("sienna", 10506797);
        j.put("silver", 12632256);
        j.put("skyblue", 8900331);
        j.put("slateblue", 6970061);
        j.put("slategray", 7372944);
        j.put("slategrey", 7372944);
        j.put("snow", 16775930);
        j.put("springgreen", 65407);
        j.put("steelblue", 4620980);
        j.put("tan", 13808780);
        j.put("teal", 32896);
        j.put("thistle", 14204888);
        j.put("tomato", 16737095);
        j.put("turquoise", 4251856);
        j.put("violet", 15631086);
        j.put("wheat", 16113331);
        j.put("white", Integer.valueOf(ViewCompat.MEASURED_SIZE_MASK));
        j.put("whitesmoke", 16119285);
        j.put("yellow", 16776960);
        j.put("yellowgreen", 10145074);
    }

    public static v03.e n(String str) throws SAXException {
        long j2;
        int i;
        if (str.charAt(0) != '#') {
            Locale locale = Locale.US;
            if (!str.toLowerCase(locale).startsWith("rgb(")) {
                if (j == null) {
                    c();
                }
                Integer num = j.get(str.toLowerCase(locale));
                if (num != null) {
                    return new v03.e(num.intValue());
                }
                throw new SAXException(th3.a("Invalid colour keyword: ", str));
            }
            c cVar = new c(str.substring(4));
            cVar.r();
            int iO = o(cVar);
            cVar.q();
            int iO2 = o(cVar);
            cVar.q();
            int iO3 = o(cVar);
            cVar.r();
            if (cVar.d(')')) {
                return new v03.e((iO << 16) | (iO2 << 8) | iO3);
            }
            throw new SAXException(th3.a("Bad rgb() colour value: ", str));
        }
        int length = str.length();
        mj1 mj1Var = null;
        if (1 < length) {
            long j3 = 0;
            int i2 = 1;
            while (i2 < length) {
                char cCharAt = str.charAt(i2);
                if (cCharAt < '0' || cCharAt > '9') {
                    if (cCharAt >= 'A' && cCharAt <= 'F') {
                        j2 = j3 * 16;
                        i = cCharAt - 'A';
                    } else {
                        if (cCharAt < 'a' || cCharAt > 'f') {
                            break;
                        }
                        j2 = j3 * 16;
                        i = cCharAt - 'a';
                    }
                    j3 = j2 + ((long) i) + 10;
                } else {
                    j3 = (j3 * 16) + ((long) (cCharAt - '0'));
                }
                if (j3 > 4294967295L) {
                    break;
                }
                i2++;
            }
            if (i2 != 1) {
                mj1Var = new mj1(j3, i2);
            }
        }
        if (mj1Var == null) {
            throw new SAXException(th3.a("Bad hex colour value: ", str));
        }
        int i3 = mj1Var.a;
        if (i3 == 7) {
            return new v03.e((int) mj1Var.b);
        }
        if (i3 != 4) {
            throw new SAXException(th3.a("Bad hex colour value: ", str));
        }
        int i4 = (int) mj1Var.b;
        int i5 = i4 & 3840;
        int i6 = i4 & PsExtractor.VIDEO_STREAM_MASK;
        int i7 = i4 & 15;
        return new v03.e(i7 | (i5 << 12) | (i5 << 16) | (i6 << 8) | (i6 << 4) | (i7 << 4));
    }

    public static int o(c cVar) {
        float fFloatValue = cVar.i().floatValue();
        if (cVar.d('%')) {
            fFloatValue = (fFloatValue * 256.0f) / 100.0f;
        }
        if (fFloatValue < 0.0f) {
            return 0;
        }
        if (fFloatValue > 255.0f) {
            return 255;
        }
        return (int) fFloatValue;
    }

    public static v03.m0 p(String str) {
        if (str.equals("none")) {
            return null;
        }
        return str.equals("currentColor") ? v03.f.a : n(str);
    }

    public static int q(String str) throws SAXException {
        if ("nonzero".equals(str)) {
            return 1;
        }
        if ("evenodd".equals(str)) {
            return 2;
        }
        throw new SAXException(th3.a("Invalid fill-rule property: ", str));
    }

    public static float r(String str) throws SAXException {
        int length = str.length();
        if (length != 0) {
            return s(str, length);
        }
        throw new SAXException("Invalid float value (empty string)");
    }

    public static float s(String str, int i) throws SAXException {
        ja2 ja2VarA = ja2.a(str, 0, i);
        if (ja2VarA != null) {
            return ja2VarA.b();
        }
        throw new SAXException(th3.a("Invalid float value: ", str));
    }

    public static List<String> t(String str) {
        c cVar = new c(str);
        ArrayList arrayList = null;
        do {
            String strL = cVar.l();
            if (strL == null) {
                strL = cVar.n(',');
            }
            if (strL == null) {
                break;
            }
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            arrayList.add(strL);
            cVar.q();
        } while (!cVar.f());
        return arrayList;
    }

    public static v03.n u(String str) {
        if (k == null) {
            synchronized (x03.class) {
                HashMap<String, v03.n> map = new HashMap<>(9);
                k = map;
                map.put("xx-small", new v03.n(0.694f, 7));
                k.put("x-small", new v03.n(0.833f, 7));
                k.put(Constants.SMALL, new v03.n(10.0f, 7));
                k.put("medium", new v03.n(12.0f, 7));
                k.put(Constants.LARGE, new v03.n(14.4f, 7));
                k.put("x-large", new v03.n(17.3f, 7));
                k.put("xx-large", new v03.n(20.7f, 7));
                k.put("smaller", new v03.n(83.33f, 9));
                k.put("larger", new v03.n(120.0f, 9));
            }
        }
        v03.n nVar = k.get(str);
        return nVar == null ? w(str) : nVar;
    }

    public static String v(String str, String str2) throws SAXException {
        if (str.equals("none")) {
            return null;
        }
        if (str.startsWith("url(") && str.endsWith(")")) {
            return str.substring(4, str.length() - 1).trim();
        }
        throw new SAXException(ze.d("Bad ", str2, " attribute. Expected \"none\" or \"url()\" format"));
    }

    public static v03.n w(String str) throws SAXException {
        if (str.length() == 0) {
            throw new SAXException("Invalid length value (empty string)");
        }
        int length = str.length();
        int iG = 1;
        int i = length - 1;
        char cCharAt = str.charAt(i);
        if (cCharAt == '%') {
            length = i;
            iG = 9;
        } else if (length > 2 && Character.isLetter(cCharAt)) {
            int i2 = length - 2;
            if (Character.isLetter(str.charAt(i2))) {
                try {
                    iG = jt0.g(str.substring(i2).toLowerCase(Locale.US));
                    length = i2;
                } catch (IllegalArgumentException unused) {
                    throw new SAXException(th3.a("Invalid length unit specifier: ", str));
                }
            }
        }
        try {
            return new v03.n(s(str, length), iG);
        } catch (NumberFormatException e) {
            throw new SAXException(th3.a("Invalid length value: ", str), e);
        }
    }

    public static List<v03.n> x(String str) throws SAXException {
        if (str.length() == 0) {
            throw new SAXException("Invalid length list (empty string)");
        }
        ArrayList arrayList = new ArrayList(1);
        c cVar = new c(str);
        cVar.r();
        while (!cVar.f()) {
            Float fI = cVar.i();
            if (fI == null) {
                StringBuilder sbA = p12.a("Invalid length list value: ");
                int i = cVar.b;
                while (!cVar.f() && !cVar.g(cVar.a.charAt(cVar.b))) {
                    cVar.b++;
                }
                String strSubstring = cVar.a.substring(i, cVar.b);
                cVar.b = i;
                sbA.append(strSubstring);
                throw new SAXException(sbA.toString());
            }
            int iO = cVar.o();
            if (iO == 0) {
                iO = 1;
            }
            arrayList.add(new v03.n(fI.floatValue(), iO));
            cVar.q();
        }
        return arrayList;
    }

    public static v03.n y(c cVar) {
        return cVar.e(TtmlNode.TEXT_EMPHASIS_AUTO) ? new v03.n(0.0f) : cVar.k();
    }

    public static float z(String str) throws SAXException {
        float fR = r(str);
        if (fR < 0.0f) {
            return 0.0f;
        }
        if (fR > 1.0f) {
            return 1.0f;
        }
        return fR;
    }

    public final Matrix C(String str) throws SAXException {
        Matrix matrix = new Matrix();
        c cVar = new c(str);
        cVar.r();
        while (!cVar.f()) {
            String strSubstring = null;
            if (!cVar.f()) {
                int i = cVar.b;
                int iCharAt = cVar.a.charAt(i);
                while (true) {
                    if ((iCharAt < 97 || iCharAt > 122) && (iCharAt < 65 || iCharAt > 90)) {
                        break;
                    }
                    iCharAt = cVar.a();
                }
                int i2 = cVar.b;
                while (cVar.g(iCharAt)) {
                    iCharAt = cVar.a();
                }
                if (iCharAt == 40) {
                    cVar.b++;
                    strSubstring = cVar.a.substring(i, i2);
                } else {
                    cVar.b = i;
                }
            }
            if (strSubstring == null) {
                throw new SAXException(th3.a("Bad transform function encountered in transform list: ", str));
            }
            if (strSubstring.equals("matrix")) {
                cVar.r();
                Float fI = cVar.i();
                cVar.q();
                Float fI2 = cVar.i();
                cVar.q();
                Float fI3 = cVar.i();
                cVar.q();
                Float fI4 = cVar.i();
                cVar.q();
                Float fI5 = cVar.i();
                cVar.q();
                Float fI6 = cVar.i();
                cVar.r();
                if (fI6 == null || !cVar.d(')')) {
                    throw new SAXException(th3.a("Invalid transform list: ", str));
                }
                Matrix matrix2 = new Matrix();
                matrix2.setValues(new float[]{fI.floatValue(), fI3.floatValue(), fI5.floatValue(), fI2.floatValue(), fI4.floatValue(), fI6.floatValue(), 0.0f, 0.0f, 1.0f});
                matrix.preConcat(matrix2);
            } else if (strSubstring.equals("translate")) {
                cVar.r();
                Float fI7 = cVar.i();
                Float fP = cVar.p();
                cVar.r();
                if (fI7 == null || !cVar.d(')')) {
                    throw new SAXException(th3.a("Invalid transform list: ", str));
                }
                if (fP == null) {
                    matrix.preTranslate(fI7.floatValue(), 0.0f);
                } else {
                    matrix.preTranslate(fI7.floatValue(), fP.floatValue());
                }
            } else if (strSubstring.equals("scale")) {
                cVar.r();
                Float fI8 = cVar.i();
                Float fP2 = cVar.p();
                cVar.r();
                if (fI8 == null || !cVar.d(')')) {
                    throw new SAXException(th3.a("Invalid transform list: ", str));
                }
                if (fP2 == null) {
                    matrix.preScale(fI8.floatValue(), fI8.floatValue());
                } else {
                    matrix.preScale(fI8.floatValue(), fP2.floatValue());
                }
            } else if (strSubstring.equals("rotate")) {
                cVar.r();
                Float fI9 = cVar.i();
                Float fP3 = cVar.p();
                Float fP4 = cVar.p();
                cVar.r();
                if (fI9 == null || !cVar.d(')')) {
                    throw new SAXException(th3.a("Invalid transform list: ", str));
                }
                if (fP3 == null) {
                    matrix.preRotate(fI9.floatValue());
                } else {
                    if (fP4 == null) {
                        throw new SAXException(th3.a("Invalid transform list: ", str));
                    }
                    matrix.preRotate(fI9.floatValue(), fP3.floatValue(), fP4.floatValue());
                }
            } else if (strSubstring.equals("skewX")) {
                cVar.r();
                Float fI10 = cVar.i();
                cVar.r();
                if (fI10 == null || !cVar.d(')')) {
                    throw new SAXException(th3.a("Invalid transform list: ", str));
                }
                matrix.preSkew((float) Math.tan(Math.toRadians(fI10.floatValue())), 0.0f);
            } else {
                if (!strSubstring.equals("skewY")) {
                    throw new SAXException(ze.d("Invalid transform list fn: ", strSubstring, ")"));
                }
                cVar.r();
                Float fI11 = cVar.i();
                cVar.r();
                if (fI11 == null || !cVar.d(')')) {
                    throw new SAXException(th3.a("Invalid transform list: ", str));
                }
                matrix.preSkew(0.0f, (float) Math.tan(Math.toRadians(fI11.floatValue())));
            }
            if (cVar.f()) {
                break;
            }
            cVar.q();
        }
        return matrix;
    }

    public final void E(Attributes attributes) throws SAXException {
        v03.h0 h0Var = this.b;
        if (h0Var == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        v03.a0 a0Var = new v03.a0();
        a0Var.a = this.a;
        a0Var.b = h0Var;
        g(a0Var, attributes);
        j(a0Var, attributes);
        this.b.h(a0Var);
        this.b = a0Var;
    }

    public final void F(Attributes attributes) throws SAXException {
        if (this.b == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        String str = TtmlNode.COMBINE_ALL;
        boolean zEquals = true;
        for (int i = 0; i < attributes.getLength(); i++) {
            String strTrim = attributes.getValue(i).trim();
            int iB = i0.b(attributes, i);
            if (iB == 38) {
                str = strTrim;
            } else if (iB == 77) {
                zEquals = strTrim.equals("text/css");
            }
        }
        if (zEquals) {
            pt.c cVar = pt.c.screen;
            pt.b bVar = new pt.b(str);
            bVar.r();
            List<pt.c> listC = pt.c(bVar);
            if (!bVar.f()) {
                throw new SAXException("Invalid @media type list");
            }
            if (pt.b(listC, cVar)) {
                this.h = true;
                return;
            }
        }
        this.c = true;
        this.d = 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0083, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(org.xml.sax.Attributes r6) throws org.xml.sax.SAXException {
        /*
            r5 = this;
            v03$h0 r0 = r5.b
            if (r0 == 0) goto L96
            v03$m r0 = new v03$m
            r0.<init>()
            v03 r1 = r5.a
            r0.a = r1
            v03$h0 r1 = r5.b
            r0.b = r1
            r5.g(r0, r6)
            r5.j(r0, r6)
            r5.l(r0, r6)
            r5.f(r0, r6)
            r1 = 0
        L1e:
            int r2 = r6.getLength()
            if (r1 >= r2) goto L8e
            java.lang.String r2 = r6.getValue(r1)
            java.lang.String r2 = r2.trim()
            int r3 = defpackage.i0.b(r6, r1)
            r4 = 25
            if (r3 == r4) goto L77
            r4 = 26
            if (r3 == r4) goto L67
            r4 = 48
            if (r3 == r4) goto L63
            switch(r3) {
                case 81: goto L4e;
                case 82: goto L47;
                case 83: goto L40;
                default: goto L3f;
            }
        L3f:
            goto L83
        L40:
            v03$n r2 = w(r2)
            r0.q = r2
            goto L83
        L47:
            v03$n r2 = w(r2)
            r0.p = r2
            goto L83
        L4e:
            v03$n r2 = w(r2)
            r0.r = r2
            boolean r2 = r2.f()
            if (r2 != 0) goto L5b
            goto L83
        L5b:
            org.xml.sax.SAXException r6 = new org.xml.sax.SAXException
            java.lang.String r0 = "Invalid <use> element. width cannot be negative"
            r6.<init>(r0)
            throw r6
        L63:
            B(r0, r2)
            goto L83
        L67:
            java.lang.String r3 = r6.getURI(r1)
            java.lang.String r4 = "http://www.w3.org/1999/xlink"
            boolean r3 = r4.equals(r3)
            if (r3 != 0) goto L74
            goto L83
        L74:
            r0.o = r2
            goto L83
        L77:
            v03$n r2 = w(r2)
            r0.s = r2
            boolean r2 = r2.f()
            if (r2 != 0) goto L86
        L83:
            int r1 = r1 + 1
            goto L1e
        L86:
            org.xml.sax.SAXException r6 = new org.xml.sax.SAXException
            java.lang.String r0 = "Invalid <use> element. height cannot be negative"
            r6.<init>(r0)
            throw r6
        L8e:
            v03$h0 r6 = r5.b
            r6.h(r0)
            r5.b = r0
            return
        L96:
            org.xml.sax.SAXException r6 = new org.xml.sax.SAXException
            java.lang.String r0 = "Invalid document. Root element must be <svg>"
            r6.<init>(r0)
            goto L9f
        L9e:
            throw r6
        L9f:
            goto L9e
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x03.b(org.xml.sax.Attributes):void");
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public final void characters(char[] cArr, int i, int i2) {
        if (this.c) {
            return;
        }
        if (this.e) {
            if (this.g == null) {
                this.g = new StringBuilder(i2);
            }
            this.g.append(cArr, i, i2);
            return;
        }
        if (this.h) {
            if (this.i == null) {
                this.i = new StringBuilder(i2);
            }
            this.i.append(cArr, i, i2);
            return;
        }
        v03.h0 h0Var = this.b;
        if (h0Var instanceof v03.w0) {
            v03.f0 f0Var = (v03.f0) h0Var;
            int size = f0Var.i.size();
            v03.l0 l0Var = size == 0 ? null : f0Var.i.get(size - 1);
            if (!(l0Var instanceof v03.a1)) {
                ((v03.f0) this.b).h(new v03.a1(new String(cArr, i, i2)));
                return;
            }
            StringBuilder sb = new StringBuilder();
            v03.a1 a1Var = (v03.a1) l0Var;
            sb.append(a1Var.c);
            sb.append(new String(cArr, i, i2));
            a1Var.c = sb.toString();
        }
    }

    @Override // org.xml.sax.ext.DefaultHandler2, org.xml.sax.ext.LexicalHandler
    public final void comment(char[] cArr, int i, int i2) {
        if (!this.c && this.h) {
            if (this.i == null) {
                this.i = new StringBuilder(i2);
            }
            this.i.append(cArr, i, i2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x00ad, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(org.xml.sax.Attributes r8) throws org.xml.sax.SAXException {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x03.d(org.xml.sax.Attributes):void");
    }

    public final v03 e(InputStream inputStream) {
        if (!inputStream.markSupported()) {
            inputStream = new BufferedInputStream(inputStream);
        }
        try {
            inputStream.mark(3);
            int i = inputStream.read() + (inputStream.read() << 8);
            inputStream.reset();
            if (i == 35615) {
                inputStream = new GZIPInputStream(inputStream);
            }
        } catch (IOException unused) {
        }
        try {
            try {
                try {
                    XMLReader xMLReader = SAXParserFactory.newInstance().newSAXParser().getXMLReader();
                    xMLReader.setContentHandler(this);
                    xMLReader.setProperty("http://xml.org/sax/properties/lexical-handler", this);
                    xMLReader.parse(new InputSource(inputStream));
                    return this.a;
                } catch (SAXException e) {
                    throw new SVGParseException("SVG parse error: " + e.getMessage(), e);
                }
            } catch (IOException e2) {
                throw new SVGParseException("File error", e2);
            } catch (ParserConfigurationException e3) {
                throw new SVGParseException("XML Parser problem", e3);
            }
        } finally {
            try {
                inputStream.close();
            } catch (IOException unused2) {
            }
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public final void endDocument() {
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public final void endElement(String str, String str2, String str3) {
        if (this.c) {
            int i = this.d - 1;
            this.d = i;
            if (i == 0) {
                this.c = false;
            }
        }
        if ("http://www.w3.org/2000/svg".equals(str) || "".equals(str)) {
            switch (b.a(str2)) {
                case svg:
                case clipPath:
                case defs:
                case g:
                case image:
                case linearGradient:
                case marker:
                case mask:
                case pattern:
                case radialGradient:
                case solidColor:
                case stop:
                case SWITCH:
                case symbol:
                case text:
                case textPath:
                case tspan:
                case use:
                case view:
                    this.b = ((v03.l0) this.b).b;
                    break;
                case desc:
                case title:
                    this.e = false;
                    b bVar = this.f;
                    if (bVar == b.title) {
                        v03 v03Var = this.a;
                        this.g.getClass();
                        v03Var.getClass();
                    } else if (bVar == b.desc) {
                        v03 v03Var2 = this.a;
                        this.g.getClass();
                        v03Var2.getClass();
                    }
                    this.g.setLength(0);
                    break;
                case style:
                    StringBuilder sb = this.i;
                    if (sb != null) {
                        this.h = false;
                        String string = sb.toString();
                        pt ptVar = new pt();
                        v03 v03Var3 = this.a;
                        pt.b bVar2 = new pt.b(string);
                        bVar2.r();
                        v03Var3.b.a(ptVar.d(bVar2));
                        this.i.setLength(0);
                    }
                    break;
            }
        }
    }

    public final void f(v03.e0 e0Var, Attributes attributes) {
        for (int i = 0; i < attributes.getLength(); i++) {
            String strTrim = attributes.getValue(i).trim();
            int iB = i0.b(attributes, i);
            if (iB != 73) {
                switch (iB) {
                    case 52:
                        c cVar = new c(strTrim);
                        HashSet hashSet = new HashSet();
                        while (!cVar.f()) {
                            String strM = cVar.m();
                            if (strM.startsWith("http://www.w3.org/TR/SVG11/feature#")) {
                                hashSet.add(strM.substring(35));
                            } else {
                                hashSet.add("UNSUPPORTED");
                            }
                            cVar.r();
                        }
                        e0Var.g(hashSet);
                        break;
                    case 53:
                        e0Var.i(strTrim);
                        break;
                    case 54:
                        c cVar2 = new c(strTrim);
                        HashSet hashSet2 = new HashSet();
                        while (!cVar2.f()) {
                            hashSet2.add(cVar2.m());
                            cVar2.r();
                        }
                        e0Var.c(hashSet2);
                        break;
                    case 55:
                        List<String> listT = t(strTrim);
                        e0Var.e(listT != null ? new HashSet(listT) : new HashSet(0));
                        break;
                }
            } else {
                c cVar3 = new c(strTrim);
                HashSet hashSet3 = new HashSet();
                while (!cVar3.f()) {
                    String strM2 = cVar3.m();
                    int iIndexOf = strM2.indexOf(45);
                    if (iIndexOf != -1) {
                        strM2 = strM2.substring(0, iIndexOf);
                    }
                    hashSet3.add(new Locale(strM2, "", "").getLanguage());
                    cVar3.r();
                }
                e0Var.k(hashSet3);
            }
        }
    }

    public final void g(v03.j0 j0Var, Attributes attributes) throws SAXException {
        for (int i = 0; i < attributes.getLength(); i++) {
            String qName = attributes.getQName(i);
            if (qName.equals("id") || qName.equals("xml:id")) {
                j0Var.c = attributes.getValue(i).trim();
                return;
            }
            if (qName.equals("xml:space")) {
                String strTrim = attributes.getValue(i).trim();
                if ("default".equals(strTrim)) {
                    j0Var.d = Boolean.FALSE;
                    return;
                } else {
                    if (!"preserve".equals(strTrim)) {
                        throw new SAXException(th3.a("Invalid value for \"xml:space\" attribute: ", strTrim));
                    }
                    j0Var.d = Boolean.TRUE;
                    return;
                }
            }
        }
    }

    public final void h(v03.i iVar, Attributes attributes) throws SAXException {
        for (int i = 0; i < attributes.getLength(); i++) {
            String strTrim = attributes.getValue(i).trim();
            int iB = i0.b(attributes, i);
            if (iB == 23) {
                iVar.j = C(strTrim);
            } else if (iB != 24) {
                if (iB != 26) {
                    if (iB != 60) {
                        continue;
                    } else {
                        try {
                            iVar.k = lx.d(strTrim);
                        } catch (IllegalArgumentException unused) {
                            throw new SAXException(ze.d("Invalid spreadMethod attribute. \"", strTrim, "\" is not a valid value."));
                        }
                    }
                } else if ("http://www.w3.org/1999/xlink".equals(attributes.getURI(i))) {
                    iVar.l = strTrim;
                }
            } else if ("objectBoundingBox".equals(strTrim)) {
                iVar.i = Boolean.FALSE;
            } else {
                if (!"userSpaceOnUse".equals(strTrim)) {
                    throw new SAXException("Invalid value for attribute gradientUnits");
                }
                iVar.i = Boolean.TRUE;
            }
        }
    }

    public final void i(v03.x xVar, Attributes attributes, String str) throws SAXException {
        for (int i = 0; i < attributes.getLength(); i++) {
            if (a.a(attributes.getLocalName(i)) == a.points) {
                c cVar = new c(attributes.getValue(i));
                ArrayList arrayList = new ArrayList();
                cVar.r();
                while (!cVar.f()) {
                    Float fI = cVar.i();
                    if (fI == null) {
                        throw new SAXException(ze.d("Invalid <", str, "> points attribute. Non-coordinate content found in list."));
                    }
                    cVar.q();
                    Float fI2 = cVar.i();
                    if (fI2 == null) {
                        throw new SAXException(ze.d("Invalid <", str, "> points attribute. There should be an even number of coordinates."));
                    }
                    cVar.q();
                    arrayList.add(fI);
                    arrayList.add(fI2);
                }
                xVar.o = new float[arrayList.size()];
                Iterator it = arrayList.iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    xVar.o[i2] = ((Float) it.next()).floatValue();
                    i2++;
                }
            }
        }
    }

    public final void j(v03.j0 j0Var, Attributes attributes) throws SAXException {
        for (int i = 0; i < attributes.getLength(); i++) {
            String strTrim = attributes.getValue(i).trim();
            if (strTrim.length() != 0) {
                int iB = i0.b(attributes, i);
                if (iB == 0) {
                    pt.b bVar = new pt.b(strTrim);
                    ArrayList arrayList = null;
                    while (!bVar.f()) {
                        String strS = bVar.s();
                        if (strS == null) {
                            throw new SAXException(th3.a("Invalid value for \"class\" attribute: ", strTrim));
                        }
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(strS);
                        bVar.r();
                    }
                    j0Var.g = arrayList;
                } else if (iB != 72) {
                    if (j0Var.e == null) {
                        j0Var.e = new v03.c0();
                    }
                    D(j0Var.e, attributes.getLocalName(i), attributes.getValue(i).trim());
                } else {
                    c cVar = new c(strTrim.replaceAll("/\\*.*?\\*/", ""));
                    while (true) {
                        String strN = cVar.n(':');
                        cVar.r();
                        if (!cVar.d(':')) {
                            break;
                        }
                        cVar.r();
                        String strN2 = cVar.n(';');
                        if (strN2 == null) {
                            break;
                        }
                        cVar.r();
                        if (cVar.f() || cVar.d(';')) {
                            if (j0Var.f == null) {
                                j0Var.f = new v03.c0();
                            }
                            D(j0Var.f, strN, strN2);
                            cVar.r();
                        }
                    }
                }
            }
        }
    }

    public final void k(v03.y0 y0Var, Attributes attributes) {
        for (int i = 0; i < attributes.getLength(); i++) {
            String strTrim = attributes.getValue(i).trim();
            int iB = i0.b(attributes, i);
            if (iB == 9) {
                y0Var.p = (ArrayList) x(strTrim);
            } else if (iB == 10) {
                y0Var.q = (ArrayList) x(strTrim);
            } else if (iB == 82) {
                y0Var.n = (ArrayList) x(strTrim);
            } else if (iB == 83) {
                y0Var.o = (ArrayList) x(strTrim);
            }
        }
    }

    public final void l(v03.l lVar, Attributes attributes) {
        for (int i = 0; i < attributes.getLength(); i++) {
            if (a.a(attributes.getLocalName(i)) == a.transform) {
                lVar.j(C(attributes.getValue(i)));
            }
        }
    }

    public final void m(v03.p0 p0Var, Attributes attributes) throws SAXException {
        for (int i = 0; i < attributes.getLength(); i++) {
            String strTrim = attributes.getValue(i).trim();
            int iB = i0.b(attributes, i);
            if (iB == 48) {
                B(p0Var, strTrim);
            } else if (iB != 80) {
                continue;
            } else {
                c cVar = new c(strTrim);
                cVar.r();
                Float fI = cVar.i();
                cVar.q();
                Float fI2 = cVar.i();
                cVar.q();
                Float fI3 = cVar.i();
                cVar.q();
                Float fI4 = cVar.i();
                if (fI == null || fI2 == null || fI3 == null || fI4 == null) {
                    throw new SAXException("Invalid viewBox definition - should have four numbers");
                }
                if (fI3.floatValue() < 0.0f) {
                    throw new SAXException("Invalid viewBox. width cannot be negative");
                }
                if (fI4.floatValue() < 0.0f) {
                    throw new SAXException("Invalid viewBox. height cannot be negative");
                }
                p0Var.o = new v03.a(fI.floatValue(), fI2.floatValue(), fI3.floatValue(), fI4.floatValue());
            }
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public final void startDocument() {
        this.a = new v03();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:611:0x00e7, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:635:0x03e2, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:661:0x0592, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:728:0x0bea, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0610  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x07fb  */
    /* JADX WARN: Removed duplicated region for block: B:680:0x082f A[SYNTHETIC] */
    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void startElement(java.lang.String r23, java.lang.String r24, java.lang.String r25, org.xml.sax.Attributes r26) throws org.xml.sax.SAXException {
        /*
            Method dump skipped, instruction units count: 3308
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x03.startElement(java.lang.String, java.lang.String, java.lang.String, org.xml.sax.Attributes):void");
    }
}
