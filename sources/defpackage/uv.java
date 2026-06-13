package defpackage;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.util.Xml;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.collection.LongSparseArray;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class uv extends Resources {
    public final Object a;
    public final Map<String, Class<? extends Drawable>> b;
    public final LongSparseArray<WeakReference<Drawable.ConstantState>> c;
    public final LongSparseArray<WeakReference<Drawable.ConstantState>> d;
    public final a e;
    public final Context f;

    public static class a implements b {
        @Override // uv.b
        public void a(Drawable drawable, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
            if (drawable instanceof uw1) {
                ((uw1) drawable).inflate(resources, xmlPullParser, attributeSet, theme);
            } else {
                drawable.inflate(resources, xmlPullParser, attributeSet);
            }
        }
    }

    public interface b {
        void a(Drawable drawable, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme);
    }

    @TargetApi(21)
    public static class c extends a {
        @Override // uv.a, uv.b
        public final void a(Drawable drawable, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
        }
    }

    public uv(Context context, AssetManager assetManager, DisplayMetrics displayMetrics, Configuration configuration) {
        super(assetManager, displayMetrics, configuration);
        this.a = new Object();
        HashMap map = new HashMap();
        this.b = map;
        this.c = new LongSparseArray<>();
        this.d = new LongSparseArray<>();
        this.f = context;
        map.put("ripple", wy2.class);
        if (hv.a) {
            this.e = new c();
        } else {
            this.e = new a();
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.Class<? extends android.graphics.drawable.Drawable>>] */
    public final Drawable a(XmlPullParser xmlPullParser, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlPullParser);
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xmlPullParser.getName();
        try {
            Class cls = (Class) this.b.get(name);
            Drawable drawableCreateFromXmlInner = cls != null ? (Drawable) cls.newInstance() : name.indexOf(46) > 0 ? (Drawable) Class.forName(name).newInstance() : null;
            if (drawableCreateFromXmlInner == null) {
                drawableCreateFromXmlInner = hv.a ? Drawable.createFromXmlInner(this, xmlPullParser, attributeSetAsAttributeSet, theme) : Drawable.createFromXmlInner(this, xmlPullParser, attributeSetAsAttributeSet);
            } else {
                this.e.a(drawableCreateFromXmlInner, this, xmlPullParser, attributeSetAsAttributeSet, theme);
            }
            if (drawableCreateFromXmlInner != null) {
                return drawableCreateFromXmlInner;
            }
            StringBuilder sbA = p12.a("Unknown initial tag: ");
            sbA.append(xmlPullParser.getName());
            throw new RuntimeException(sbA.toString());
        } catch (Exception e) {
            throw new XmlPullParserException("Error while inflating drawable resource", xmlPullParser, e);
        }
    }

    public final Drawable b(TypedValue typedValue, Resources.Theme theme) {
        boolean z;
        LongSparseArray<WeakReference<Drawable.ConstantState>> longSparseArray;
        long j;
        Drawable drawableNewDrawable;
        Drawable drawable;
        Drawable drawableA = null;
        if (typedValue.resourceId == 0) {
            return null;
        }
        int i = typedValue.type;
        if (i < 28 || i > 31) {
            z = false;
            longSparseArray = this.c;
            j = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        } else {
            z = true;
            longSparseArray = this.d;
            j = typedValue.data;
        }
        synchronized (this.a) {
            WeakReference<Drawable.ConstantState> weakReference = longSparseArray.get(j);
            if (weakReference == null) {
                drawableNewDrawable = null;
            } else {
                Drawable.ConstantState constantState = weakReference.get();
                if (constantState != null) {
                    drawableNewDrawable = constantState.newDrawable(this);
                } else {
                    longSparseArray.delete(j);
                    drawableNewDrawable = null;
                }
            }
        }
        if (drawableNewDrawable != null) {
            return drawableNewDrawable;
        }
        if (z) {
            drawable = new ColorDrawable(typedValue.data);
        } else {
            int i2 = typedValue.resourceId;
            CharSequence charSequence = typedValue.string;
            if (charSequence == null) {
                StringBuilder sbA = p12.a("Resource \"");
                sbA.append(getResourceName(i2));
                sbA.append("\" (");
                sbA.append(Integer.toHexString(i2));
                sbA.append(")  is not a Drawable (color or path): ");
                sbA.append(typedValue);
                throw new Resources.NotFoundException(sbA.toString());
            }
            String string = charSequence.toString();
            if (string.endsWith(".xml")) {
                try {
                    try {
                        XmlResourceParser xmlResourceParserOpenXmlResourceParser = getAssets().openXmlResourceParser(typedValue.assetCookie, string);
                        drawableA = a(xmlResourceParserOpenXmlResourceParser, theme);
                        xmlResourceParserOpenXmlResourceParser.close();
                    } catch (Exception unused) {
                    }
                    drawable = drawableA;
                } catch (Exception unused2) {
                    drawable = AppCompatResources.getDrawable(this.f.getApplicationContext(), i2);
                }
            } else {
                try {
                    try {
                        FileInputStream fileInputStreamCreateInputStream = getAssets().openNonAssetFd(typedValue.assetCookie, string).createInputStream();
                        drawableA = Drawable.createFromResourceStream(this, typedValue, fileInputStreamCreateInputStream, string, null);
                        fileInputStreamCreateInputStream.close();
                    } catch (Exception unused3) {
                        drawable = AppCompatResources.getDrawable(this.f.getApplicationContext(), i2);
                    }
                } catch (Exception unused4) {
                }
                drawable = drawableA;
            }
        }
        if (drawable != null) {
            drawable.setChangingConfigurations(typedValue.changingConfigurations);
            Drawable.ConstantState constantState2 = drawable.getConstantState();
            if (constantState2 != null) {
                synchronized (this.a) {
                    longSparseArray.put(j, new WeakReference<>(constantState2));
                }
            }
        }
        return drawable;
    }

    @Override // android.content.res.Resources
    public final Drawable getDrawable(int i, Resources.Theme theme) {
        if (i != 0 && getResourceTypeName(i).equals("raw")) {
            return new dt3(this, i);
        }
        TypedValue typedValue = new TypedValue();
        getValue(i, typedValue, true);
        return b(typedValue, theme);
    }

    @Override // android.content.res.Resources
    @Nullable
    @TargetApi(21)
    public final Drawable getDrawableForDensity(int i, int i2, Resources.Theme theme) {
        return (i == 0 || !getResourceTypeName(i).equals("raw")) ? super.getDrawableForDensity(i, i2, theme) : new dt3(this, i);
    }

    @Override // android.content.res.Resources
    @Nullable
    @TargetApi(21)
    public final Drawable getDrawableForDensity(int i, int i2) {
        if (i != 0 && getResourceTypeName(i).equals("raw")) {
            return new dt3(this, i);
        }
        return super.getDrawableForDensity(i, i2);
    }

    @Override // android.content.res.Resources
    public final Drawable getDrawable(int i) {
        if (i != 0 && getResourceTypeName(i).equals("raw")) {
            return new dt3(this, i);
        }
        TypedValue typedValue = new TypedValue();
        getValue(i, typedValue, true);
        return b(typedValue, null);
    }
}
