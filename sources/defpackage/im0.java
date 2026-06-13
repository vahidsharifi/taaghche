package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.DocumentsContract;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(19)
public final class im0 {
    public static boolean a(Context context, Uri uri) {
        return context.checkCallingOrSelfUriPermission(uri, 1) == 0 && !TextUtils.isEmpty(h(context, uri, "mime_type"));
    }

    public static boolean b(Context context, Uri uri) throws Throwable {
        if (context.checkCallingOrSelfUriPermission(uri, 2) != 0) {
            return false;
        }
        String strH = h(context, uri, "mime_type");
        int iG = (int) g(context, uri, "flags", 0);
        if (TextUtils.isEmpty(strH)) {
            return false;
        }
        if ((iG & 4) != 0) {
            return true;
        }
        if (!"vnd.android.document/directory".equals(strH) || (iG & 8) == 0) {
            return (TextUtils.isEmpty(strH) || (iG & 2) == 0) ? false : true;
        }
        return true;
    }

    public static void c(@Nullable AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                autoCloseable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    public static boolean d(Context context, Uri uri) {
        Cursor cursorQuery = null;
        try {
            cursorQuery = context.getContentResolver().query(uri, new String[]{"document_id"}, null, null, null);
            return cursorQuery.getCount() > 0;
        } catch (Exception e) {
            e.toString();
            return false;
        } finally {
            c(cursorQuery);
        }
    }

    public static boolean e(Context context, Uri uri) throws Throwable {
        String strH = h(context, uri, "mime_type");
        return ("vnd.android.document/directory".equals(strH) || TextUtils.isEmpty(strH)) ? false : true;
    }

    public static boolean f(Context context, Uri uri) {
        return DocumentsContract.isDocumentUri(context, uri) && (g(context, uri, "flags", 0L) & 512) != 0;
    }

    public static long g(Context context, Uri uri, String str, long j) {
        Cursor cursorQuery = null;
        try {
            cursorQuery = context.getContentResolver().query(uri, new String[]{str}, null, null, null);
            return (!cursorQuery.moveToFirst() || cursorQuery.isNull(0)) ? j : cursorQuery.getLong(0);
        } catch (Exception e) {
            e.toString();
            return j;
        } finally {
            c(cursorQuery);
        }
        c(cursorQuery);
    }

    @Nullable
    public static String h(Context context, Uri uri, String str) throws Throwable {
        Cursor cursorQuery;
        Throwable th;
        try {
            cursorQuery = context.getContentResolver().query(uri, new String[]{str}, null, null, null);
            try {
                try {
                    if (!cursorQuery.moveToFirst() || cursorQuery.isNull(0)) {
                        c(cursorQuery);
                        return null;
                    }
                    String string = cursorQuery.getString(0);
                    c(cursorQuery);
                    return string;
                } catch (Exception e) {
                    e = e;
                    e.toString();
                    c(cursorQuery);
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
            }
            th = th2;
        } catch (Exception e2) {
            e = e2;
            cursorQuery = null;
        } catch (Throwable th3) {
            cursorQuery = null;
            th = th3;
        }
        c(cursorQuery);
        throw th;
    }
}
