package defpackage;

import android.widget.Toast;
import androidx.core.os.EnvironmentCompat;
import androidx.recyclerview.widget.RecyclerView;
import ir.mservices.mybook.reader.epub.EpubReaderActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class th {
    public static int a(int i) {
        for (int i2 : c()) {
            if (d(i2) == i) {
                return i2;
            }
        }
        return 1;
    }

    public static final String b(int i) {
        if (i == 0) {
            throw null;
        }
        switch (i - 1) {
            case 1:
                return "CoreKit";
            case 2:
                return "AppEvents";
            case 3:
                return "CodelessEvents";
            case 4:
                return "RestrictiveDataFiltering";
            case 5:
                return "AAM";
            case 6:
                return "PrivacyProtection";
            case 7:
                return "SuggestedEvents";
            case 8:
                return "PIIFiltering";
            case 9:
                return "EventDeactivation";
            case 10:
                return "Instrument";
            case 11:
                return "CrashReport";
            case 12:
                return "ErrorReport";
            case 13:
                return "LoginKit";
            case 14:
                return "ShareKit";
            case 15:
                return "PlacesKit";
            default:
                return EnvironmentCompat.MEDIA_UNKNOWN;
        }
    }

    public static int[] c() {
        return t6.c(16);
    }

    public static /* synthetic */ int d(int i) {
        if (i == 1) {
            return -1;
        }
        if (i == 2) {
            return 0;
        }
        if (i == 3) {
            return 65536;
        }
        if (i == 4) {
            return 65792;
        }
        if (i == 5) {
            return 66048;
        }
        if (i == 6) {
            return 66304;
        }
        if (i == 7) {
            return 66560;
        }
        if (i == 8) {
            return 66561;
        }
        if (i == 9) {
            return 66562;
        }
        if (i == 10) {
            return 66816;
        }
        if (i == 11) {
            return 131072;
        }
        if (i == 12) {
            return 131328;
        }
        if (i == 13) {
            return 131584;
        }
        if (i == 14) {
            return 16777216;
        }
        if (i == 15) {
            return 33554432;
        }
        if (i == 16) {
            return 50331648;
        }
        throw null;
    }

    public static /* synthetic */ int e(int i) {
        if (i == 1) {
            return 1;
        }
        if (i == 2) {
            return 2;
        }
        throw null;
    }

    public static String f(RecyclerView recyclerView, StringBuilder sb) {
        sb.append(recyclerView.exceptionLabel());
        return sb.toString();
    }

    public static String g(StringBuilder sb, String str, String str2, String str3) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        return sb.toString();
    }

    public static void h(EpubReaderActivity epubReaderActivity, int i, EpubReaderActivity epubReaderActivity2, int i2) {
        Toast.makeText(epubReaderActivity2, epubReaderActivity.getString(i), i2).show();
    }

    public static /* synthetic */ String i(int i) {
        return i == 1 ? "OK" : i == 2 ? "TRANSIENT_ERROR" : i == 3 ? "FATAL_ERROR" : "null";
    }
}
