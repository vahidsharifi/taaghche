package defpackage;

import android.content.Context;
import androidx.renderscript.ScriptIntrinsicBLAS;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;

/* JADX INFO: loaded from: classes3.dex */
public final class e72 {
    public static Context a;

    static {
        f72.b("NENE");
    }

    public static String a(int i) {
        if (i == 111) {
            return "WAITING";
        }
        if (i == 121) {
            return "PAUSED";
        }
        if (i == 141) {
            return "FINISHED";
        }
        if (i == 151) {
            return "CANCELED";
        }
        if (i == 191) {
            return "NOT_DEFINED";
        }
        if (i == 1311) {
            return "FAILED_NO_CATEGORY";
        }
        if (i == 1341) {
            return "FAILED_PREPROCESS_ERROR";
        }
        if (i == 1351) {
            return "FAILED_POSTPROCESS_ERROR";
        }
        switch (i) {
            case 101:
                return "DOWNLOADING_PREPROCESS";
            case 102:
                return "DOWNLOADING_CONNECT";
            case 103:
                return "DOWNLOADING_RECEIVE";
            case 104:
                return "DOWNLOADING_POSTPROCESS";
            default:
                switch (i) {
                    case ScriptIntrinsicBLAS.NON_UNIT /* 131 */:
                        return "FAILED_ERROR";
                    case ScriptIntrinsicBLAS.UNIT /* 132 */:
                        return "FAILED_STORAGE";
                    case 133:
                        return "FAILED_NETWORK";
                    case TsExtractor.TS_STREAM_TYPE_SPLICE_INFO /* 134 */:
                        return "FAILED_PREPROCESS_NO_CATEGORY";
                    case TsExtractor.TS_STREAM_TYPE_E_AC3 /* 135 */:
                        return "FAILED_POSTPROCESS_NO_CATEGORY";
                    case 136:
                        return "FAILED_INTEGRITY";
                    case 137:
                        return "FAILED_BAD_STATUS";
                    default:
                        switch (i) {
                            case 1331:
                                return "FAILED_NETWORK_NOT_CONNECTED";
                            case 1332:
                                return "FAILED_NETWORK_UNAUTHORIZED";
                            case 1333:
                                return "FAILED_NETWORK_BAD_RESPONSE";
                            case 1334:
                                return "FAILED_NETWORK_SERVER_4xx";
                            case 1335:
                                return "FAILED_NETWORK_SERVER_5xx";
                            default:
                                return it1.a(" **ERROR detailed status = ", i, "**");
                        }
                }
        }
    }

    public static String b(int i) {
        switch (i) {
            case 200:
                return "LAST_IN_QUEUE";
            case 201:
                return "NEXT_IN_QUEUE";
            case 202:
                return "FORCE_NOW";
            case 203:
                return "PAUSED";
            default:
                return it1.a(" **ERROR priority = ", i, "**");
        }
    }

    public static String c(int i) {
        return i != 100 ? i != 110 ? i != 120 ? i != 130 ? i != 140 ? i != 150 ? i != 190 ? it1.a(" **ERROR status = ", i, "**") : "NOT_DEFINED" : "CANCELED" : "FINISHED" : "FAILED" : "PAUSED" : "WAITING" : "DOWNLOADING";
    }
}
