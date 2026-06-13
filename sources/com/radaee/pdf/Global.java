package com.radaee.pdf;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Bitmap;
import com.radaee.viewlib.R;
import ir.mservices.mybook.BuildConfig;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public class Global {
    public static int annotTransparencyColor = 536887551;
    public static boolean cacheEnabled = true;
    public static boolean dark_mode = false;
    public static boolean debug_mode = true;
    public static int def_view = 0;
    public static int ellipse_annot_color = -2130771968;
    public static int ellipse_annot_fill_color = -2147483393;
    public static float ellipse_annot_width = 3.0f;
    public static int findPrimaryColor = 1073742079;
    public static int findSecondaryColor = 1077952576;
    public static boolean fit_different_page_size = false;
    public static float fling_dis = 1.0f;
    public static float fling_speed = 0.2f;
    public static boolean g_annot_lock = true;
    public static boolean g_annot_readonly = true;
    public static boolean g_auto_launch_link = true;
    public static boolean g_case_sensitive = false;
    public static boolean g_match_whole_word = false;
    public static boolean g_save_doc = false;
    public static int g_thumbview_label_color = -2147483393;
    public static boolean highlight_annotation = true;
    public static int highlight_color = -256;
    public static int inkColor = -2143272896;
    public static float inkWidth = 4.0f;
    public static float layoutZoomLevel = 11.0f;
    public static float layoutZoomLevelClip = 2.5f;
    public static int line_annot_color = -2130771968;
    public static int line_annot_fill_color = -2147483393;
    public static int line_annot_style1 = 1;
    public static int line_annot_style2 = 0;
    public static float line_annot_width = 3.0f;
    public static String mCompany = "radaee";
    public static String mEmail = "radaee_com@yahoo.cn";
    public static String mKey = "LNJFDN-C89QFX-9ZOU9E-OQ31K2-FADG6Z-XEBCAO";
    public static int mLicenseType = 2;
    private static boolean ms_init = false;
    public static int navigationMode = 1;
    public static int readerViewBgColor = -3355444;
    public static int rect_annot_color = -2130771968;
    public static int rect_annot_fill_color = -2147483393;
    public static float rect_annot_width = 3.0f;
    public static int render_mode = 2;
    public static boolean rtol = false;
    public static String sAnnotAuthor = null;
    public static boolean sEnableGraphicalSignature = true;
    public static boolean sExecuteAnnotJS = true;
    public static boolean save_thumb_in_cache = true;
    public static int selColor = 1073742016;
    public static boolean selRTOL = false;
    public static int squiggle_color = -16728064;
    public static int strikeout_color = -4194304;
    public static int thumbGridBgColor = -3355444;
    public static int thumbGridElementGap = 10;
    public static int thumbGridElementHeight = 150;
    public static int thumbGridViewMode = 0;
    public static int thumbViewBgColor = 1087163596;
    public static int thumbViewHeight = 100;
    public static String tmp_path = null;
    public static int underline_color = -16777024;
    public static boolean useSelIcons = true;
    public static float zoomLevel = 3.0f;
    public static float zoomStep = 1.0f;

    public static class RadaeeContext extends ContextWrapper {
        public RadaeeContext(Context context) {
            super(context);
        }

        @Override // android.content.ContextWrapper, android.content.Context
        public String getPackageName() {
            return BuildConfig.APPLICATION_ID;
        }
    }

    public static void DrawScroll(Bitmap bitmap, DIB dib, DIB dib2, int i, int i2, int i3, int i4) {
        drawScroll(bitmap, dib.hand, dib2.hand, i, i2, i3, i4);
    }

    public static boolean Init(Context context) {
        return Init((RadaeeContext) context, mLicenseType, mCompany, mEmail, mKey);
    }

    public static void RemoveTmp() {
        try {
            File[] fileArrListFiles = new File(tmp_path).listFiles();
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    file.delete();
                }
            }
        } catch (Exception unused) {
        }
    }

    public static void ToDIBPoint(Matrix matrix, float[] fArr, float[] fArr2) {
        toDIBPoint(matrix.hand, fArr, fArr2);
    }

    public static void ToDIBRect(Matrix matrix, float[] fArr, float[] fArr2) {
        toDIBRect(matrix.hand, fArr, fArr2);
    }

    public static void ToPDFPoint(Matrix matrix, float[] fArr, float[] fArr2) {
        toPDFPoint(matrix.hand, fArr, fArr2);
    }

    public static void ToPDFRect(Matrix matrix, float[] fArr, float[] fArr2) {
        toPDFRect(matrix.hand, fArr, fArr2);
    }

    private static native boolean activePremium(ContextWrapper contextWrapper, String str, String str2, String str3);

    private static native boolean activePremiumForVer(ContextWrapper contextWrapper, String str, String str2, String str3);

    private static native boolean activePremiumTitanium(ContextWrapper contextWrapper, String str, String str2, String str3);

    private static native boolean activeProfessional(ContextWrapper contextWrapper, String str, String str2, String str3);

    private static native boolean activeProfessionalForVer(ContextWrapper contextWrapper, String str, String str2, String str3);

    private static native boolean activeProfessionalTitanium(ContextWrapper contextWrapper, String str, String str2, String str3);

    private static native boolean activeStandard(ContextWrapper contextWrapper, String str, String str2, String str3);

    private static native boolean activeStandardForVer(ContextWrapper contextWrapper, String str, String str2, String str3);

    private static native boolean activeStandardTitanium(ContextWrapper contextWrapper, String str, String str2, String str3);

    private static native boolean activeTime(ContextWrapper contextWrapper, String str, String str2, String str3, String str4, String str5);

    public static void default_config() {
        selColor = 1073742016;
        findPrimaryColor = 1073742079;
        findSecondaryColor = 1077952576;
        fling_dis = 1.0f;
        fling_speed = 0.1f;
        def_view = 0;
        render_mode = recommandedRenderMode();
        dark_mode = false;
        zoomLevel = 3.0f;
        setAnnotTransparency(annotTransparencyColor);
    }

    public static native boolean drawAnnotIcon(int i, int i2, Bitmap bitmap);

    private static native void drawScroll(Bitmap bitmap, long j, long j2, int i, int i2, int i3, int i4);

    private static native void fontfileListAdd(String str);

    private static native void fontfileListEnd();

    private static native void fontfileListStart();

    private static native boolean fontfileMapping(String str, String str2);

    private static native int getFaceCount();

    private static native String getFaceName(int i);

    private static native String getVersion();

    public static native void hideAnnots(boolean z);

    public static boolean isLicenseActivated() {
        return ms_init;
    }

    private static native void loadStdFont(int i, String str);

    private static void load_cmaps(Resources resources, int i, File file, int i2, File file2) {
        load_file(resources, i, file);
        load_file(resources, i2, file2);
        setCMapsPath(file.getPath(), file2.getPath());
    }

    private static boolean load_cmyk_icc(Resources resources, int i, File file) {
        load_file(resources, i, file);
        return setCMYKICCPath(file.getPath());
    }

    private static void load_file(Resources resources, int i, File file) {
        if (file.exists()) {
            return;
        }
        try {
            byte[] bArr = new byte[4096];
            InputStream inputStreamOpenRawResource = resources.openRawResource(i);
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            while (true) {
                int i2 = inputStreamOpenRawResource.read(bArr);
                if (i2 <= 0) {
                    fileOutputStream.close();
                    inputStreamOpenRawResource.close();
                    return;
                }
                fileOutputStream.write(bArr, 0, i2);
            }
        } catch (Exception unused) {
        }
    }

    private static void load_std_font(Resources resources, int i, int i2, File file) {
        load_file(resources, i, file);
        loadStdFont(i2, file.getPath());
    }

    private static void load_truetype_font(Resources resources, int i, File file) {
        load_file(resources, i, file);
        fontfileListAdd(file.getPath());
    }

    private static native int recommandedRenderMode();

    private static void save_font(String str, String str2) {
        File file = new File(str);
        if (!file.exists()) {
            return;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            FileOutputStream fileOutputStream = new FileOutputStream(str2);
            byte[] bArr = new byte[4096];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i <= 0) {
                    fileOutputStream.close();
                    fileInputStream.close();
                    return;
                }
                fileOutputStream.write(bArr, 0, i);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static native boolean setAnnotFont(String str);

    public static native void setAnnotTransparency(int i);

    private static native boolean setCMYKICCPath(String str);

    private static native void setCMapsPath(String str, String str2);

    private static native boolean setDefaultFont(String str, String str2, boolean z);

    public static native float sqrtf(float f);

    private static native void toDIBPoint(long j, float[] fArr, float[] fArr2);

    private static native void toDIBRect(long j, float[] fArr, float[] fArr2);

    private static native void toPDFPoint(long j, float[] fArr, float[] fArr2);

    private static native void toPDFRect(long j, float[] fArr, float[] fArr2);

    public static boolean Init(RadaeeContext radaeeContext, int i, String str, String str2, String str3) {
        if (ms_init) {
            return true;
        }
        if (radaeeContext == null) {
            return false;
        }
        System.loadLibrary("rdpdf");
        File file = new File(radaeeContext.getFilesDir(), "rdres");
        if (!file.exists()) {
            file.mkdir();
        }
        Resources resources = radaeeContext.getResources();
        load_std_font(resources, R.raw.rdf013, 13, new File(file, "rdf013"));
        load_cmyk_icc(resources, R.raw.cmyk_rgb, new File(file, "cmyk_rgb"));
        load_cmaps(resources, R.raw.cmaps, new File(file, "cmaps"), R.raw.umaps, new File(file, "umaps"));
        File externalFilesDir = radaeeContext.getExternalFilesDir("");
        File file2 = externalFilesDir != null ? new File(externalFilesDir, "rdtmp") : new File(radaeeContext.getFilesDir(), "rdtmp");
        if (!file2.exists()) {
            file2.mkdir();
        }
        tmp_path = file2.getPath();
        if (i == 1) {
            ms_init = activeProfessional(new RadaeeContext(radaeeContext), str, str2, str3);
        } else if (i != 2) {
            ms_init = activeStandard(new RadaeeContext(radaeeContext), str, str2, str3);
        } else {
            ms_init = activePremium(new RadaeeContext(radaeeContext), str, str2, str3);
        }
        fontfileListStart();
        fontfileListAdd("/system/fonts/DroidSans.ttf");
        fontfileListAdd("/system/fonts/Roboto-Regular.ttf");
        fontfileListAdd("/system/fonts/DroidSansFallback.ttf");
        fontfileListAdd("/system/fonts/DroidSansChinese.ttf");
        fontfileListAdd("/system/fonts/NotoSansSC-Regular.otf");
        fontfileListAdd("/system/fonts/NotoSansTC-Regular.otf");
        fontfileListAdd("/system/fonts/NotoSansJP-Regular.otf");
        fontfileListAdd("/system/fonts/NotoSansKR-Regular.otf");
        fontfileListAdd("/system/fonts/NotoSansCJK-Regular.ttc");
        load_truetype_font(resources, R.raw.arimo, new File(file, "arimo.ttf"));
        load_truetype_font(resources, R.raw.arimob, new File(file, "arimob.ttf"));
        load_truetype_font(resources, R.raw.arimoi, new File(file, "arimoi.ttf"));
        load_truetype_font(resources, R.raw.arimobi, new File(file, "arimobi.ttf"));
        load_truetype_font(resources, R.raw.texgy, new File(file, "texgy.otf"));
        load_truetype_font(resources, R.raw.texgyb, new File(file, "texgyb.otf"));
        load_truetype_font(resources, R.raw.texgyi, new File(file, "texgyi.otf"));
        load_truetype_font(resources, R.raw.texgybi, new File(file, "texgybi.otf"));
        load_truetype_font(resources, R.raw.cousine, new File(file, "cousine.ttf"));
        load_truetype_font(resources, R.raw.cousineb, new File(file, "cousineb.ttf"));
        load_truetype_font(resources, R.raw.cousinei, new File(file, "cousinei.ttf"));
        load_truetype_font(resources, R.raw.cousinebi, new File(file, "cousinebi.ttf"));
        load_truetype_font(resources, R.raw.symbol, new File(file, "symbol.ttf"));
        load_truetype_font(resources, R.raw.amiri_regular, new File(file, "amiriRegular.ttf"));
        fontfileListEnd();
        fontfileMapping("Arial", "Arimo");
        fontfileMapping("Arial Bold", "Arimo Bold");
        fontfileMapping("Arial BoldItalic", "Arimo Bold Italic");
        fontfileMapping("Arial Italic", "Arimo Italic");
        fontfileMapping("Arial,Bold", "Arimo Bold");
        fontfileMapping("Arial,BoldItalic", "Arimo Bold Italic");
        fontfileMapping("Arial,Italic", "Arimo Italic");
        fontfileMapping("Arial-Bold", "Arimo Bold");
        fontfileMapping("Arial-BoldItalic", "Arimo Bold Italic");
        fontfileMapping("Arial-Italic", "Arimo Italic");
        fontfileMapping("ArialMT", "Arimo");
        fontfileMapping("Calibri", "Arimo");
        fontfileMapping("Calibri Bold", "Arimo Bold");
        fontfileMapping("Calibri BoldItalic", "Arimo Bold Italic");
        fontfileMapping("Calibri Italic", "Arimo Italic");
        fontfileMapping("Calibri,Bold", "Arimo Bold");
        fontfileMapping("Calibri,BoldItalic", "Arimo Bold Italic");
        fontfileMapping("Calibri,Italic", "Arimo Italic");
        fontfileMapping("Calibri-Bold", "Arimo Bold");
        fontfileMapping("Calibri-BoldItalic", "Arimo Bold Italic");
        fontfileMapping("Calibri-Italic", "Arimo Italic");
        fontfileMapping("Helvetica", "Arimo");
        fontfileMapping("Helvetica Bold", "Arimo Bold");
        fontfileMapping("Helvetica BoldItalic", "Arimo Bold Italic");
        fontfileMapping("Helvetica Italic", "Arimo Italic");
        fontfileMapping("Helvetica,Bold", "Arimo,Bold");
        fontfileMapping("Helvetica,BoldItalic", "Arimo Bold Italic");
        fontfileMapping("Helvetica,Italic", "Arimo Italic");
        fontfileMapping("Helvetica-Bold", "Arimo Bold");
        fontfileMapping("Helvetica-BoldItalic", "Arimo Bold Italic");
        fontfileMapping("Helvetica-Italic", "Arimo Italic");
        fontfileMapping("Garamond", "TeXGyreTermes-Regular");
        fontfileMapping("Garamond,Bold", "TeXGyreTermes-Bold");
        fontfileMapping("Garamond,BoldItalic", "TeXGyreTermes-BoldItalic");
        fontfileMapping("Garamond,Italic", "TeXGyreTermes-Italic");
        fontfileMapping("Garamond-Bold", "TeXGyreTermes-Bold");
        fontfileMapping("Garamond-BoldItalic", "TeXGyreTermes-BoldItalic");
        fontfileMapping("Garamond-Italic", "TeXGyreTermes-Italic");
        fontfileMapping("Times", "TeXGyreTermes-Regular");
        fontfileMapping("Times,Bold", "TeXGyreTermes-Bold");
        fontfileMapping("Times,BoldItalic", "TeXGyreTermes-BoldItalic");
        fontfileMapping("Times,Italic", "TeXGyreTermes-Italic");
        fontfileMapping("Times-Bold", "TeXGyreTermes-Bold");
        fontfileMapping("Times-BoldItalic", "TeXGyreTermes-BoldItalic");
        fontfileMapping("Times-Italic", "TeXGyreTermes-Italic");
        fontfileMapping("Times-Roman", "TeXGyreTermes-Regular");
        fontfileMapping("Times New Roman", "TeXGyreTermes-Regular");
        fontfileMapping("Times New Roman,Bold", "TeXGyreTermes-Bold");
        fontfileMapping("Times New Roman,BoldItalic", "TeXGyreTermes-BoldItalic");
        fontfileMapping("Times New Roman,Italic", "TeXGyreTermes-Italic");
        fontfileMapping("Times New Roman-Bold", "TeXGyreTermes-Bold");
        fontfileMapping("Times New Roman-BoldItalic", "TeXGyreTermes-BoldItalic");
        fontfileMapping("Times New Roman-Italic", "TeXGyreTermes-Italic");
        fontfileMapping("TimesNewRoman", "TeXGyreTermes-Regular");
        fontfileMapping("TimesNewRoman,Bold", "TeXGyreTermes-Bold");
        fontfileMapping("TimesNewRoman,BoldItalic", "TeXGyreTermes-BoldItalic");
        fontfileMapping("TimesNewRoman,Italic", "TeXGyreTermes-Italic");
        fontfileMapping("TimesNewRoman-Bold", "TeXGyreTermes-Bold");
        fontfileMapping("TimesNewRoman-BoldItalic", "TeXGyreTermes-BoldItalic");
        fontfileMapping("TimesNewRoman-Italic", "TeXGyreTermes-Italic");
        fontfileMapping("TimesNewRomanPS", "TeXGyreTermes-Regular");
        fontfileMapping("TimesNewRomanPS,Bold", "TeXGyreTermes-Bold");
        fontfileMapping("TimesNewRomanPS,BoldItalic", "TeXGyreTermes-BoldItalic");
        fontfileMapping("TimesNewRomanPS,Italic", "TeXGyreTermes-Italic");
        fontfileMapping("TimesNewRomanPS-Bold", "TeXGyreTermes-Bold");
        fontfileMapping("TimesNewRomanPS-BoldItalic", "TeXGyreTermes-BoldItalic");
        fontfileMapping("TimesNewRomanPS-Italic", "TeXGyreTermes-Italic");
        fontfileMapping("TimesNewRomanPSMT", "TeXGyreTermes-Regular");
        fontfileMapping("TimesNewRomanPSMT,Bold", "TeXGyreTermes-Bold");
        fontfileMapping("TimesNewRomanPSMT,BoldItalic", "TeXGyreTermes-BoldItalic");
        fontfileMapping("TimesNewRomanPSMT,Italic", "TeXGyreTermes-Italic");
        fontfileMapping("TimesNewRomanPSMT-Bold", "TeXGyreTermes-Bold");
        fontfileMapping("TimesNewRomanPSMT-BoldItalic", "TeXGyreTermes-BoldItalic");
        fontfileMapping("TimesNewRomanPSMT-Italic", "TeXGyreTermes-Italic");
        fontfileMapping("Courier", "Cousine");
        fontfileMapping("Courier Bold", "Cousine Bold");
        fontfileMapping("Courier BoldItalic", "Cousine Bold Italic");
        fontfileMapping("Courier Italic", "Cousine Italic");
        fontfileMapping("Courier,Bold", "Cousine Bold");
        fontfileMapping("Courier,BoldItalic", "Cousine Bold Italic");
        fontfileMapping("Courier,Italic", "Cousine Italic");
        fontfileMapping("Courier-Bold", "Cousine Bold");
        fontfileMapping("Courier-BoldItalic", "Cousine Bold Italic");
        fontfileMapping("Courier-Italic", "Cousine Italic");
        fontfileMapping("Courier New", "Cousine");
        fontfileMapping("Courier New Bold", "Cousine Bold");
        fontfileMapping("Courier New BoldItalic", "Cousine Bold Italic");
        fontfileMapping("Courier New Italic", "Cousine Italic");
        fontfileMapping("Courier New,Bold", "Cousine Bold");
        fontfileMapping("Courier New,BoldItalic", "Cousine Bold Italic");
        fontfileMapping("Courier New,Italic", "Cousine Italic");
        fontfileMapping("Courier New-Bold", "Cousine Bold");
        fontfileMapping("Courier New-BoldItalic", "Cousine Bold Italic");
        fontfileMapping("Courier New-Italic", "Cousine Italic");
        fontfileMapping("CourierNew", "Cousine");
        fontfileMapping("CourierNew Bold", "Cousine Bold");
        fontfileMapping("CourierNew BoldItalic", "Cousine Bold Italic");
        fontfileMapping("CourierNew Italic", "Cousine Italic");
        fontfileMapping("CourierNew,Bold", "Cousine Bold");
        fontfileMapping("CourierNew,BoldItalic", "Cousine Bold Italic");
        fontfileMapping("CourierNew,Italic", "Cousine Italic");
        fontfileMapping("CourierNew-Bold", "Cousine Bold");
        fontfileMapping("CourierNew-BoldItalic", "Cousine Bold Italic");
        fontfileMapping("CourierNew-Italic", "Cousine Italic");
        fontfileMapping("Symbol", "Symbol Neu for Powerline");
        fontfileMapping("Symbol,Bold", "Symbol Neu for Powerline");
        fontfileMapping("Symbol,BoldItalic", "Symbol Neu for Powerline");
        fontfileMapping("Symbol,Italic", "Symbol Neu for Powerline");
        int faceCount = getFaceCount();
        String faceName = null;
        for (int i2 = 0; i2 < faceCount; i2++) {
            faceName = getFaceName(i2);
            if (faceName != null) {
                break;
            }
        }
        if (!setDefaultFont(null, "Arimo", true) && !setDefaultFont(null, "DroidSansFallback", true) && faceName != null) {
            setDefaultFont(null, faceName, true);
        }
        if (!setDefaultFont(null, "Arimo", false) && !setDefaultFont(null, "DroidSansFallback", false) && faceName != null) {
            setDefaultFont(null, faceName, false);
        }
        if (!setDefaultFont("GB1", "DroidSansFallback", true) && !setDefaultFont("GB1", "Noto Sans CJK SC Regular", true) && !setDefaultFont("GB1", "DroidSansChinese", true) && !setDefaultFont("GB1", "Noto Sans SC Regular", true) && faceName != null) {
            setDefaultFont("GB1", faceName, true);
        }
        if (!setDefaultFont("GB1", "DroidSansFallback", false) && !setDefaultFont("GB1", "Noto Sans CJK SC Regular", false) && !setDefaultFont("GB1", "Noto Sans SC Regular", false) && faceName != null) {
            setDefaultFont("GB1", faceName, false);
        }
        if (!setDefaultFont("CNS1", "DroidSansFallback", true) && !setDefaultFont("GB1", "Noto Sans CJK TC Regular", true) && !setDefaultFont("CNS1", "Noto Sans TC Regular", true) && faceName != null) {
            setDefaultFont("CNS1", faceName, true);
        }
        if (!setDefaultFont("CNS1", "DroidSansFallback", false) && !setDefaultFont("GB1", "Noto Sans CJK TC Regular", false) && !setDefaultFont("CNS1", "Noto Sans TC Regular", false) && faceName != null) {
            setDefaultFont("CNS1", faceName, false);
        }
        if (!setDefaultFont("Japan1", "DroidSansFallback", true) && !setDefaultFont("GB1", "Noto Sans CJK JP Regular", true) && !setDefaultFont("Japan1", "Noto Sans JP Regular", true) && faceName != null) {
            setDefaultFont("Japan1", faceName, true);
        }
        if (!setDefaultFont("Japan1", "DroidSansFallback", false) && !setDefaultFont("GB1", "Noto Sans CJK JP Regular", false) && !setDefaultFont("Japan1", "Noto Sans JP Regular", false) && faceName != null) {
            setDefaultFont("Japan1", faceName, false);
        }
        if (!setDefaultFont("Korea1", "DroidSansFallback", true) && !setDefaultFont("GB1", "Noto Sans CJK KR Regular", true) && !setDefaultFont("Korea1", "Noto Sans KR Regular", true) && faceName != null) {
            setDefaultFont("Korea1", faceName, true);
        }
        if (!setDefaultFont("Korea1", "DroidSansFallback", false) && !setDefaultFont("GB1", "Noto Sans CJK KR Regular", false) && !setDefaultFont("Korea1", "Noto Sans KR Regular", false) && faceName != null) {
            setDefaultFont("Korea1", faceName, false);
        }
        if (!setAnnotFont("Arimo") && faceName != null) {
            setAnnotFont(faceName);
        }
        default_config();
        return ms_init;
    }

    public static void ToDIBPoint(float f, int i, float[] fArr, float[] fArr2) {
        fArr2[0] = fArr[0] * f;
        fArr2[1] = i - (fArr[1] * f);
    }

    public static void ToDIBRect(float f, int i, float[] fArr, float[] fArr2) {
        fArr2[0] = fArr[0] * f;
        float f2 = i;
        fArr2[1] = f2 - (fArr[3] * f);
        fArr2[2] = fArr[2] * f;
        fArr2[3] = f2 - (fArr[1] * f);
    }

    public static void ToPDFPoint(float f, int i, float[] fArr, float[] fArr2) {
        fArr2[0] = fArr[0] / f;
        fArr2[1] = (i - fArr[1]) / f;
    }

    public static void ToPDFRect(float f, int i, float[] fArr, float[] fArr2) {
        fArr2[0] = fArr[0] / f;
        float f2 = i;
        fArr2[1] = (f2 - fArr[3]) / f;
        fArr2[2] = fArr[2] / f;
        fArr2[3] = (f2 - fArr[1]) / f;
    }
}
