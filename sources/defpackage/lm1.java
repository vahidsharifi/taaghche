package defpackage;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public final class lm1 {
    public static final ThreadLocal<DateFormat> a = new a();

    public static class a extends ThreadLocal<DateFormat> {
        @Override // java.lang.ThreadLocal
        public final DateFormat initialValue() {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            return simpleDateFormat;
        }
    }

    public static Date a(String str) throws JSONException {
        if (str == null) {
            throw new JSONException("date cannot be null");
        }
        try {
            return a.get().parse(str);
        } catch (ParseException e) {
            throw new JSONException(e.getMessage());
        }
    }

    public static String b(Date date) throws JSONException {
        if (date != null) {
            return a.get().format(date);
        }
        throw new JSONException("date cannot be null");
    }
}
