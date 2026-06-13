package defpackage;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class jg3 {
    public static Map<String, ej3> c;
    public static Map<String, ej3> d;
    public qc2 a;
    public ea0 b;

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public jg3(ea0 ea0Var) {
        this.b = ea0Var;
        this.a = new qc2(ea0Var);
        if (d == null) {
            d = new HashMap();
        }
        if (c == null) {
            HashMap map = new HashMap();
            c = map;
            map.put(TtmlNode.ATTR_TTS_COLOR, new l50());
            c.put("background-color", new vh());
            c.put("text-align", new c5());
            c.put("vertical-align", new it3());
            c.put("font-size", new y11());
            c.put("direction", new y92());
            c.put("highlight", new b43());
            c.put("href", new lt1());
        }
    }
}
