package com.webengage.sdk.android.utils;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes2.dex */
class e {
    public static int a = 24;
    public JsonReader b;
    public Object c;
    public boolean d;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[JsonToken.values().length];
            a = iArr;
            try {
                iArr[JsonToken.BEGIN_OBJECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[JsonToken.BEGIN_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[JsonToken.END_ARRAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[JsonToken.END_OBJECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[JsonToken.NAME.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[JsonToken.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[JsonToken.NUMBER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[JsonToken.NULL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[JsonToken.BOOLEAN.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public e(InputStream inputStream, boolean z) throws IOException {
        this.b = null;
        this.c = null;
        this.d = false;
        this.b = new JsonReader(new InputStreamReader(inputStream));
        this.d = z;
        this.c = c();
        this.b.close();
    }

    private Object a(String str) {
        if (!str.startsWith("~t")) {
            return (!str.startsWith("~") || str.length() <= 1) ? str : str.substring(1);
        }
        try {
            return DataType.convert(str, DataType.DATE, true);
        } catch (Exception unused) {
            return null;
        }
    }

    private Object b(String str) {
        if (str == null) {
            return null;
        }
        if (str.length() != a) {
            return str;
        }
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            return simpleDateFormat.parse(str);
        } catch (Exception unused) {
            return str;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private Object c() throws IOException {
        switch (a.a[this.b.peek().ordinal()]) {
            case 1:
                this.b.beginObject();
                HashMap map = new HashMap();
                while (this.b.hasNext()) {
                    map.put((String) c(), c());
                }
                c();
                return map;
            case 2:
                this.b.beginArray();
                ArrayList arrayList = new ArrayList();
                while (this.b.hasNext()) {
                    arrayList.add(c());
                }
                c();
                return arrayList;
            case 3:
                this.b.endArray();
                return null;
            case 4:
                this.b.endObject();
                return null;
            case 5:
                String strNextName = this.b.nextName();
                return this.d ? a(strNextName) : b(strNextName);
            case 6:
                String strNextString = this.b.nextString();
                return this.d ? a(strNextString) : b(strNextString);
            case 7:
                String strNextString2 = this.b.nextString();
                try {
                    return Long.valueOf(Long.parseLong(strNextString2));
                } catch (NumberFormatException unused) {
                    return Double.valueOf(Double.parseDouble(strNextString2));
                }
            case 8:
                this.b.nextNull();
                return null;
            case 9:
                return Boolean.valueOf(this.b.nextBoolean());
            default:
                return null;
        }
    }

    public List<Object> a() {
        Object obj = this.c;
        if (obj instanceof List) {
            return (List) obj;
        }
        return null;
    }

    public Map<String, Object> b() {
        Object obj = this.c;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }
}
