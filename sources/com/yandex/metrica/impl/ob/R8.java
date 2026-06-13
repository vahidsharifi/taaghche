package com.yandex.metrica.impl.ob;

import androidx.core.app.NotificationCompat;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.yandex.metrica.YandexMetrica;
import com.yandex.metrica.impl.ob.F8;
import com.yandex.metrica.impl.ob.M;
import com.yandex.metrica.impl.ob.Yf;
import defpackage.p12;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class R8 {
    public static final int a = YandexMetrica.getLibraryApiLevel();
    private static final C0771v8 b;
    private static final C0821x8 c;
    private static final C0746u8 d;

    public interface a {
        public static final List<String> a = U2.a("incremental_id", CrashlyticsController.FIREBASE_TIMESTAMP, "data");

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.R8$a$a, reason: collision with other inner class name */
        public interface InterfaceC0119a {
            public static final String a;
            public static final String b;

            static {
                Locale locale = Locale.US;
                a = String.format(locale, "CREATE TABLE IF NOT EXISTS %s (incremental_id INTEGER NOT NULL,timestamp INTEGER, data TEXT)", "lbs_dat");
                b = String.format(locale, "DROP TABLE IF EXISTS %s", "lbs_dat");
            }
        }

        public interface b {
            public static final String a;
            public static final String b;

            static {
                Locale locale = Locale.US;
                a = String.format(locale, "CREATE TABLE IF NOT EXISTS %s (incremental_id INTEGER NOT NULL,timestamp INTEGER, data TEXT)", "l_dat");
                b = String.format(locale, "DROP TABLE IF EXISTS %s", "l_dat");
            }
        }
    }

    public static final class b {
        public static final List<String> a = U2.a("data_key", "value");
    }

    public interface c {
        public static final List<String> a = U2.a("key", "value", "type");
    }

    public static final class d {
        public static final List<String> a = U2.a("id", "number", "global_number", "number_of_type", "name", "value", "type", NotificationCompat.MessagingStyle.Message.KEY_TIMESTAMP, "session_id", "wifi_network_info", "cell_info", "location_info", "error_environment", "user_info", "session_type", "app_environment", "app_environment_revision", "truncated", "connection_type", "cellular_connection_type", "custom_type", "wifi_access_point", "encrypting_mode", "profile_id", "first_occurrence_status", "battery_charge_type", "collection_mode", "has_omitted_data", "call_state", "source", "attribution_id_changed", "open_id");
        public static final String b;

        static {
            StringBuilder sbA = p12.a("CREATE TABLE IF NOT EXISTS reports (id INTEGER PRIMARY KEY,name TEXT,value TEXT,number INTEGER,global_number INTEGER,number_of_type INTEGER,type INTEGER,time INTEGER,session_id TEXT,wifi_network_info TEXT DEFAULT '',cell_info TEXT DEFAULT '',location_info TEXT DEFAULT '',error_environment TEXT,user_info TEXT,session_type INTEGER DEFAULT ");
            sbA.append(EnumC0874z6.FOREGROUND.a());
            sbA.append(",");
            sbA.append("app_environment");
            sbA.append(" TEXT DEFAULT '");
            defpackage.i0.d(sbA, "{}", "',", "app_environment_revision", " INTEGER DEFAULT ");
            sbA.append(0L);
            sbA.append(",");
            sbA.append("truncated");
            sbA.append(" INTEGER DEFAULT 0,");
            sbA.append("connection_type");
            sbA.append(" INTEGER DEFAULT ");
            sbA.append(2);
            defpackage.i0.d(sbA, ",", "cellular_connection_type", " TEXT,", "custom_type");
            defpackage.i0.d(sbA, " INTEGER DEFAULT 0, ", "wifi_access_point", " TEXT, ", "encrypting_mode");
            sbA.append(" INTEGER DEFAULT ");
            sbA.append(EnumC0637pn.NONE.a());
            sbA.append(", ");
            sbA.append("profile_id");
            sbA.append(" TEXT, ");
            sbA.append("first_occurrence_status");
            sbA.append(" INTEGER DEFAULT ");
            sbA.append(0);
            sbA.append(", ");
            sbA.append("battery_charge_type");
            sbA.append(" INTEGER DEFAULT ");
            sbA.append(M.b.a.UNKNOWN.a());
            sbA.append(", ");
            sbA.append("collection_mode");
            sbA.append(" TEXT, ");
            sbA.append("has_omitted_data");
            sbA.append(" INTEGER DEFAULT ");
            sbA.append(-1);
            sbA.append(", ");
            sbA.append("call_state");
            sbA.append(" INTEGER DEFAULT ");
            sbA.append(0);
            sbA.append(", ");
            sbA.append("source");
            sbA.append(" INTEGER DEFAULT ");
            sbA.append(0);
            sbA.append(", ");
            sbA.append("attribution_id_changed");
            sbA.append(" INTEGER DEFAULT 0, ");
            sbA.append("open_id");
            sbA.append(" INTEGER DEFAULT ");
            b = defpackage.v1.d(sbA, new Yf.d.a().x, " )");
        }
    }

    public static final class e {
        public static final List<String> a = U2.a("id", "start_time", "network_info", "report_request_parameters", "server_time_offset", "type", "obtained_before_first_sync");
        public static final String b;
        public static final String c;
        public static final String d;

        static {
            StringBuilder sbA = p12.a("CREATE TABLE IF NOT EXISTS sessions (id INTEGER,start_time INTEGER,network_info TEXT,report_request_parameters TEXT,server_time_offset INTEGER,type INTEGER DEFAULT ");
            sbA.append(EnumC0874z6.FOREGROUND.a());
            sbA.append(",");
            sbA.append("obtained_before_first_sync");
            sbA.append(" INTEGER DEFAULT 0 )");
            b = sbA.toString();
            Locale locale = Locale.US;
            c = String.format(locale, "SELECT DISTINCT %s  FROM %s WHERE %s >=0 AND (SELECT count() FROM %5$s WHERE %5$s.%6$s = %2$s.%3$s AND %5$s.%7$s = %2$s.%4$s) > 0 ORDER BY %3$s LIMIT 1", "report_request_parameters", "sessions", "id", "type", "reports", "session_id", "session_type");
            d = String.format(locale, "(select count(%s.%s) from %s where %s.%s = %s.%s) = 0 and cast(%s as integer) < ?", "reports", "id", "reports", "reports", "session_id", "sessions", "id", "id");
        }
    }

    static {
        C0771v8 c0771v8 = new C0771v8();
        b = c0771v8;
        C0821x8 c0821x8 = new C0821x8();
        c = c0821x8;
        d = new C0746u8(c0771v8, c0821x8, new F8.b());
    }

    public static C0746u8 a() {
        return d;
    }
}
