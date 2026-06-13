package defpackage;

import android.annotation.TargetApi;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.collection.LongSparseArray;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class vw1 {
    public static final Map<String, Class<? extends Drawable>> a;
    public static final a b;

    public static class a implements b {
        @Override // vw1.b
        public void a(Drawable drawable, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
            if (drawable instanceof uw1) {
                ((uw1) drawable).inflate(resources, xmlPullParser, attributeSet, theme);
            } else {
                drawable.inflate(resources, xmlPullParser, attributeSet);
            }
        }

        @Override // vw1.b
        public boolean b(Drawable drawable) {
            return (drawable instanceof uw1) && ((uw1) drawable).canApplyTheme();
        }

        @Override // vw1.b
        public void c(Drawable drawable, Resources.Theme theme) {
            if (drawable instanceof uw1) {
                ((uw1) drawable).applyTheme(theme);
            }
        }
    }

    public interface b {
        void a(Drawable drawable, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme);

        boolean b(Drawable drawable);

        void c(Drawable drawable, Resources.Theme theme);
    }

    @TargetApi(21)
    public static class c extends a {
        @Override // vw1.a, vw1.b
        public final void a(Drawable drawable, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
        }

        @Override // vw1.a, vw1.b
        public final boolean b(Drawable drawable) {
            return drawable.canApplyTheme();
        }

        @Override // vw1.a, vw1.b
        public final void c(Drawable drawable, Resources.Theme theme) {
            drawable.applyTheme(theme);
        }
    }

    static {
        HashMap map = new HashMap();
        a = map;
        new LongSparseArray();
        new LongSparseArray();
        map.put("ripple", wy2.class);
        if (hv.a) {
            b = new c();
        } else {
            b = new a();
        }
    }

    public static boolean a(Drawable drawable) {
        return b.b(drawable);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.Class<? extends android.graphics.drawable.Drawable>>] */
    public static Drawable b(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException {
        String name = xmlPullParser.getName();
        try {
            Class cls = (Class) a.get(name);
            Drawable drawable = cls != null ? (Drawable) cls.newInstance() : name.indexOf(46) > 0 ? (Drawable) Class.forName(name).newInstance() : null;
            if (drawable == null) {
                return hv.a ? Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet, theme) : Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet);
            }
            b.a(drawable, resources, xmlPullParser, attributeSet, theme);
            return drawable;
        } catch (Exception e) {
            throw new XmlPullParserException("Error while inflating drawable resource", xmlPullParser, e);
        }
    }
}
