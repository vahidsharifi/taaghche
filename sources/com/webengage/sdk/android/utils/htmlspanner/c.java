package com.webengage.sdk.android.utils.htmlspanner;

import android.graphics.Paint;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.webengage.sdk.android.utils.htmlspanner.l.i;
import com.webengage.sdk.android.utils.htmlspanner.l.j;
import com.webengage.sdk.android.utils.htmlspanner.l.k;
import com.webengage.sdk.android.utils.htmlspanner.l.l;
import com.webengage.sdk.android.utils.htmlspanner.l.m;
import com.webengage.sdk.android.utils.htmlspanner.n.a;
import com.webengage.sdk.android.utils.htmlspanner.n.c;
import defpackage.aj3;
import defpackage.cj3;
import defpackage.d40;
import defpackage.e40;
import defpackage.je1;
import defpackage.t90;
import io.adtrace.sdk.Constants;
import java.io.IOException;
import java.io.StringReader;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import org.htmlcleaner.HtmlCleanerException;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    public static int a = 5;
    public static int b = 3;
    public static int c = 10;
    private static Map<String, String> d;
    private Map<String, g> e;
    private boolean f;
    private je1 g;
    private b h;
    private int i;
    private int j;
    private float k;
    private Boolean l;
    private boolean m;
    private boolean n;

    public interface a {
        boolean a();
    }

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        d = linkedHashMap;
        linkedHashMap.put("\r\n", "\n");
        d.put("\r", "\n");
        d.put("\n", "<br>");
        d.put("&gt;", ">");
        d.put("&lt;", "<");
        d.put("&bull;", "•");
        d.put("&#39;", "'");
        d.put("&euro;", "€");
        d.put("&#36;", "$");
        d.put("&nbsp;", " ");
        d.put("&rsquo;", "'");
        d.put("&lsquo;", "'");
        d.put("&ldquo;", "\"");
        d.put("&rdquo;", "\"");
        d.put("&ndash;", "-");
        d.put("&#95;", "_");
        d.put("&copy;", "&#169;");
        d.put("&divide;", "&#247;");
        d.put("&micro;", "&#181;");
        d.put("&middot;", "&#183;");
        d.put("&para;", "&#182;");
        d.put("&plusmn;", "&#177;");
        d.put("&reg;", "&#174;");
        d.put("&sect;", "&#167;");
        d.put("&trade;", "&#153;");
        d.put("&yen;", "&#165;");
        d.put("&pound;", "£");
        d.put("&raquo;", ">>");
        d.put("&laquo;", "<<");
        d.put("&hellip;", "...");
        d.put("&agrave;", "à");
        d.put("&egrave;", "è");
        d.put("&igrave;", "ì");
        d.put("&ograve;", "ò");
        d.put("&ugrave;", "ù");
        d.put("&aacute;", "á");
        d.put("&eacute;", "é");
        d.put("&iacute;", "í");
        d.put("&oacute;", "ó");
        d.put("&uacute;", "ú");
        d.put("&Agrave;", "À");
        d.put("&Egrave;", "È");
        d.put("&Igrave;", "Ì");
        d.put("&Ograve;", "Ò");
        d.put("&Ugrave;", "Ù");
        d.put("&Aacute;", "Á");
        d.put("&Eacute;", "É");
        d.put("&Iacute;", "Í");
        d.put("&Oacute;", "Ó");
        d.put("&Uacute;", "Ú");
        d.put("<h1>", "<h1 style=\"font-weight:bold\">");
        d.put("<h2>", "<h2 style=\"font-weight:bold\">");
    }

    public c(int i, float f) {
        this(a(), new f(), i, f);
    }

    public c(je1 je1Var, b bVar, int i, float f) {
        this.f = false;
        this.l = null;
        this.m = true;
        this.n = true;
        a(je1Var, bVar);
        b(i);
        b(f);
        a(f);
        g();
    }

    private static i a(i iVar) {
        return new com.webengage.sdk.android.utils.htmlspanner.l.o.d(new com.webengage.sdk.android.utils.htmlspanner.l.o.a(iVar));
    }

    private void a(float f) {
        Paint paint = new Paint();
        paint.setTextSize(f);
        a = Math.round(paint.measureText("4."));
        b = Math.round(paint.measureText("•"));
        c = Math.round(paint.measureText(" "));
    }

    private void a(SpannableStringBuilder spannableStringBuilder, Object obj, e eVar, a aVar) {
        a(aVar);
        String strA = h.a(((t90) obj).b().toString(), false);
        if (e()) {
            strA = strA.replace((char) 160, ' ');
        }
        if (strA.length() > 0) {
            spannableStringBuilder.append((CharSequence) strA);
        }
    }

    private void a(a aVar) {
        if (aVar != null && aVar.a()) {
            throw new com.webengage.sdk.android.utils.htmlspanner.k.a();
        }
    }

    private void a(je1 je1Var, b bVar) {
        this.e = new HashMap();
        this.g = je1Var;
        this.h = bVar;
    }

    public static String c(String str) {
        if (str == null) {
            return null;
        }
        for (Map.Entry<String, String> entry : d.entrySet()) {
            str = str.replace(entry.getKey(), entry.getValue()).replace(entry.getKey().toUpperCase(), entry.getValue());
        }
        return str;
    }

    private void g() {
        g iVar = new i(new com.webengage.sdk.android.utils.htmlspanner.n.a().a(a.c.ITALIC));
        a("i", iVar);
        a("em", iVar);
        a("cite", iVar);
        a("dfn", iVar);
        g iVar2 = new i(new com.webengage.sdk.android.utils.htmlspanner.n.a().a(a.d.BOLD));
        a("b", iVar2);
        a(TtmlNode.BOLD, iVar2);
        a("strong", iVar2);
        a("u", new m());
        com.webengage.sdk.android.utils.htmlspanner.n.a aVar = new com.webengage.sdk.android.utils.htmlspanner.n.a();
        c.a aVar2 = c.a.EM;
        a("blockquote", new i(aVar.e(new com.webengage.sdk.android.utils.htmlspanner.n.c(2.0f, aVar2))));
        com.webengage.sdk.android.utils.htmlspanner.n.a aVar3 = new com.webengage.sdk.android.utils.htmlspanner.n.a();
        a.b bVar = a.b.BLOCK;
        g bVar2 = new com.webengage.sdk.android.utils.htmlspanner.l.o.b(a(new i(aVar3.a(bVar))));
        a("ul", bVar2);
        a("ol", bVar2);
        g gVarA = a(new com.webengage.sdk.android.utils.htmlspanner.l.e());
        a(TtmlNode.TAG_TT, gVarA);
        a("code", gVarA);
        a(TtmlNode.TAG_STYLE, new com.webengage.sdk.android.utils.htmlspanner.l.h());
        g fVar = new com.webengage.sdk.android.utils.htmlspanner.l.f(1, a(new i()));
        a(TtmlNode.TAG_BR, fVar);
        a("br/", fVar);
        a.EnumC0112a enumC0112aValueOf = a.EnumC0112a.valueOf("solid".toUpperCase());
        a("hr", new com.webengage.sdk.android.utils.htmlspanner.l.o.c(a(new i(new com.webengage.sdk.android.utils.htmlspanner.n.a().a(bVar)))));
        g bVar3 = new com.webengage.sdk.android.utils.htmlspanner.l.o.b(a(new i(new com.webengage.sdk.android.utils.htmlspanner.n.a().a(bVar).d(new com.webengage.sdk.android.utils.htmlspanner.n.c(4)).a(enumC0112aValueOf).b(Integer.valueOf(this.i)))));
        com.webengage.sdk.android.utils.htmlspanner.n.a aVarD = new com.webengage.sdk.android.utils.htmlspanner.n.a().a(a.b.INLINE).d(new com.webengage.sdk.android.utils.htmlspanner.n.c(1.0f, aVar2));
        g bVar4 = new com.webengage.sdk.android.utils.htmlspanner.l.o.b(a(new i(aVarD)));
        a(TtmlNode.TAG_P, bVar3);
        a(TtmlNode.TAG_DIV, bVar3);
        a(TtmlNode.TAG_SPAN, bVar4);
        l lVar = new l();
        lVar.a(this.k * 0.83f);
        lVar.a(this.j);
        Boolean bool = this.l;
        if (bool != null) {
            lVar.a(bool.booleanValue());
        }
        a("table", lVar);
        a("h1", a(new com.webengage.sdk.android.utils.htmlspanner.l.b(2.0f, 0.5f)));
        a("h2", a(new com.webengage.sdk.android.utils.htmlspanner.l.b(1.5f, 0.6f)));
        a("h3", a(new com.webengage.sdk.android.utils.htmlspanner.l.b(1.17f, 0.7f)));
        a("h4", a(new com.webengage.sdk.android.utils.htmlspanner.l.b(1.12f, 0.8f)));
        a("h5", a(new com.webengage.sdk.android.utils.htmlspanner.l.b(0.83f, 0.9f)));
        a("h6", a(new com.webengage.sdk.android.utils.htmlspanner.l.b(0.75f, 1.0f)));
        a("pre", new com.webengage.sdk.android.utils.htmlspanner.l.g());
        a("big", new i(new com.webengage.sdk.android.utils.htmlspanner.n.a().b(new com.webengage.sdk.android.utils.htmlspanner.n.c(1.25f, aVar2))));
        a(Constants.SMALL, new i(new com.webengage.sdk.android.utils.htmlspanner.n.a().b(new com.webengage.sdk.android.utils.htmlspanner.n.c(0.8f, aVar2))));
        a("sub", new j());
        a("sup", new k());
        a(TtmlNode.CENTER, new i(new com.webengage.sdk.android.utils.htmlspanner.n.a().a(a.e.CENTER)));
        a("li", new com.webengage.sdk.android.utils.htmlspanner.l.d(a(new i(aVarD))));
        a("a", new com.webengage.sdk.android.utils.htmlspanner.l.c());
        a("font", new com.webengage.sdk.android.utils.htmlspanner.l.a());
    }

    public Spannable a(aj3 aj3Var, a aVar) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        e eVar = new e();
        a(spannableStringBuilder, aj3Var, eVar, aVar);
        eVar.a(this, spannableStringBuilder);
        return spannableStringBuilder;
    }

    public Spannable a(String str) {
        if (str != null && !TextUtils.isEmpty(str)) {
            str = c(str);
        }
        je1 je1Var = this.g;
        je1Var.getClass();
        try {
            return a(je1Var.c(new StringReader(str), new d40()), (a) null);
        } catch (IOException e) {
            throw new HtmlCleanerException(e);
        }
    }

    public void a(int i) {
        this.i = i;
    }

    public void a(String str, g gVar) {
        this.e.put(str, gVar);
        gVar.a(this);
    }

    public com.webengage.sdk.android.utils.htmlspanner.a b(String str) {
        return this.h.a(str);
    }

    public b b() {
        return this.h;
    }

    public void b(float f) {
        this.k = f;
    }

    public void b(int i) {
        this.j = i;
    }

    public float c() {
        return this.k;
    }

    public boolean d() {
        return this.m;
    }

    public boolean e() {
        return this.f;
    }

    public boolean f() {
        return this.n;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.ArrayList, java.util.List<jk>] */
    private void a(SpannableStringBuilder spannableStringBuilder, aj3 aj3Var, e eVar, a aVar) {
        a(aVar);
        g iVar = this.e.get(aj3Var.c());
        if (iVar == null) {
            iVar = new i();
            iVar.a(this);
        }
        g gVar = iVar;
        int length = spannableStringBuilder.length();
        gVar.a(aj3Var, spannableStringBuilder, eVar);
        if (!gVar.b()) {
            for (Object obj : aj3Var.d) {
                if (obj instanceof t90) {
                    a(spannableStringBuilder, obj, eVar, aVar);
                } else if (obj instanceof aj3) {
                    a(spannableStringBuilder, (aj3) obj, eVar, aVar);
                }
            }
        }
        gVar.a(aj3Var, spannableStringBuilder, length, spannableStringBuilder.length(), eVar);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    private static je1 a() {
        je1 je1Var = new je1();
        e40 e40Var = je1Var.a;
        e40Var.getClass();
        e40Var.i = true;
        e40Var.c = true;
        e40Var.g = true;
        e40Var.n.clear();
        e40Var.n.add(cj3.a);
        e40Var.d(e40Var.n);
        return je1Var;
    }
}
