package com.webengage.sdk.android.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.webengage.sdk.android.Logger;
import com.webengage.sdk.android.utils.m.f;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class g {

    public static class b extends InputStream {
        private final InputStream a;
        private int b;

        private b(InputStream inputStream) {
            this.a = inputStream;
            this.b = 0;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            int i = this.a.read();
            if (i != -1) {
                return i;
            }
            int i2 = this.b;
            if (i2 > 0) {
                return 217;
            }
            this.b = i2 + 1;
            return 255;
        }
    }

    public static int a(BitmapFactory.Options options, int i, int i2) {
        int i3 = options.outHeight;
        int i4 = options.outWidth;
        int i5 = 1;
        if (i3 > i2 || i4 > i) {
            int i6 = i3 / 2;
            int i7 = i4 / 2;
            while (i6 / i5 > i2 && i7 / i5 > i) {
                i5 *= 2;
            }
        }
        return i5;
    }

    private static Bitmap a(BitmapFactory.Options options, File file, int i, int i2) {
        if (options.inSampleSize > 32) {
            throw new OutOfMemoryError();
        }
        try {
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(file.getAbsolutePath(), options);
            if (bitmapDecodeFile == null) {
                FileInputStream fileInputStream = new FileInputStream(file.getAbsolutePath());
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(new b(fileInputStream));
                try {
                    fileInputStream.close();
                } catch (IOException unused) {
                }
                return bitmapDecodeStream;
            }
            int width = bitmapDecodeFile.getWidth();
            int height = bitmapDecodeFile.getHeight();
            double d = width;
            double d2 = height;
            Double.isNaN(d);
            Double.isNaN(d2);
            double d3 = d / d2;
            double d4 = i;
            double d5 = i2;
            Double.isNaN(d4);
            Double.isNaN(d5);
            return (d3 != d4 / d5 || width < i || height < i2) ? bitmapDecodeFile : Bitmap.createScaledBitmap(bitmapDecodeFile, i, i2, false);
        } catch (Exception unused2) {
            return null;
        } catch (OutOfMemoryError unused3) {
            options.inSampleSize *= 2;
            return a(options, file, i, i2);
        }
    }

    public static Bitmap a(com.webengage.sdk.android.utils.m.g gVar, float f, float f2, Context context) {
        return a(gVar, l.a(f, context.getApplicationContext()), l.a(f2, context.getApplicationContext()), context);
    }

    public static Bitmap a(com.webengage.sdk.android.utils.m.g gVar, float f, Context context) {
        return a(gVar, l.d(context.getApplicationContext()).widthPixels, l.a(f, context.getApplicationContext()), context);
    }

    private static Bitmap a(com.webengage.sdk.android.utils.m.g gVar, int i, int i2, Context context) throws Throwable {
        File fileCreateTempFile;
        FileOutputStream fileOutputStream;
        byte[] bArr;
        InputStream inputStreamH = gVar.h();
        FileOutputStream fileOutputStream2 = null;
        if (inputStreamH == null) {
            return null;
        }
        long jLongValue = 0;
        Map<String, List<String>> mapJ = gVar.j();
        if (mapJ != null && mapJ.containsKey("content-length") && mapJ.get("content-length") != null && mapJ.get("content-length").size() > 0) {
            try {
                jLongValue = Long.valueOf(mapJ.get("content-length").get(0)).longValue();
            } catch (NumberFormatException unused) {
            }
        }
        try {
            try {
                fileCreateTempFile = File.createTempFile("image__", ".temp", context.getCacheDir());
                try {
                    fileOutputStream = new FileOutputStream(fileCreateTempFile);
                } catch (Exception unused2) {
                    fileOutputStream = null;
                }
            } catch (Exception unused3) {
                fileCreateTempFile = null;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            bArr = new byte[1024];
        } catch (Exception unused4) {
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            try {
                inputStreamH.close();
                fileOutputStream2.close();
            } catch (Exception unused5) {
            }
            throw th;
        }
        while (true) {
            int i3 = inputStreamH.read(bArr);
            if (i3 != -1) {
                fileOutputStream.write(bArr, 0, i3);
            }
            try {
                break;
            } catch (Exception unused6) {
            }
        }
        inputStreamH.close();
        fileOutputStream.close();
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            if (fileCreateTempFile == null) {
                return null;
            }
            double d = jLongValue;
            Double.isNaN(d);
            if (fileCreateTempFile.length() >= d * 0.98d) {
                BitmapFactory.decodeFile(fileCreateTempFile.getAbsolutePath(), options);
                options.inSampleSize = a(options, i, i2);
                options.inJustDecodeBounds = false;
                return a(options, fileCreateTempFile, i, i2);
            }
            Logger.e("WebEngage", "Incomplete image downloaded [url: " + gVar.m() + ", total image size: " + jLongValue + " bytes, downloaded image size: " + fileCreateTempFile.length() + " bytes]");
            return null;
        } finally {
            fileCreateTempFile.delete();
        }
    }

    public static String a(InputStream inputStream) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        StringBuilder sb = new StringBuilder();
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line == null) {
                    inputStream.close();
                    return sb.toString();
                }
                sb.append(line);
            } catch (Exception unused) {
                return null;
            }
        }
    }

    public static Map<String, Object> a(InputStream inputStream, boolean z) {
        return new e(inputStream, z).b();
    }

    public static void a(Set<String> set, Context context) {
        if (set == null || set.size() == 0) {
            return;
        }
        for (String str : set) {
            if (!str.isEmpty()) {
                com.webengage.sdk.android.utils.a.a(new f.b(str, com.webengage.sdk.android.utils.m.e.GET, context.getApplicationContext()).a(2).a());
            }
        }
    }
}
