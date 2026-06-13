package defpackage;

import java.lang.reflect.Field;
import java.util.Locale;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ay0 implements by0 {
    public static final a a;
    public static final b b;
    public static final c c;
    public static final d d;
    public static final e e;
    public static final f f;
    public static final /* synthetic */ ay0[] g;

    public enum a extends ay0 {
        public a() {
            super("IDENTITY", 0, null);
        }

        @Override // defpackage.by0
        public final String a(Field field) {
            return field.getName();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [ay0$b] */
    /* JADX WARN: Type inference failed for: r3v0, types: [ay0$c] */
    /* JADX WARN: Type inference failed for: r5v0, types: [ay0$d] */
    /* JADX WARN: Type inference failed for: r7v0, types: [ay0$e] */
    /* JADX WARN: Type inference failed for: r9v0, types: [ay0$f] */
    static {
        a aVar = new a();
        a = aVar;
        ?? r1 = new ay0() { // from class: ay0.b
            @Override // defpackage.by0
            public final String a(Field field) {
                return ay0.c(field.getName());
            }
        };
        b = r1;
        ?? r3 = new ay0() { // from class: ay0.c
            @Override // defpackage.by0
            public final String a(Field field) {
                return ay0.c(ay0.b(field.getName(), " "));
            }
        };
        c = r3;
        ?? r5 = new ay0() { // from class: ay0.d
            @Override // defpackage.by0
            public final String a(Field field) {
                return ay0.b(field.getName(), "_").toLowerCase(Locale.ENGLISH);
            }
        };
        d = r5;
        ?? r7 = new ay0() { // from class: ay0.e
            @Override // defpackage.by0
            public final String a(Field field) {
                return ay0.b(field.getName(), "-").toLowerCase(Locale.ENGLISH);
            }
        };
        e = r7;
        ?? r9 = new ay0() { // from class: ay0.f
            @Override // defpackage.by0
            public final String a(Field field) {
                return ay0.b(field.getName(), ".").toLowerCase(Locale.ENGLISH);
            }
        };
        f = r9;
        g = new ay0[]{aVar, r1, r3, r5, r7, r9};
    }

    public ay0(String str, int i, a aVar) {
    }

    public static String b(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Character.isUpperCase(cCharAt) && sb.length() != 0) {
                sb.append(str2);
            }
            sb.append(cCharAt);
        }
        return sb.toString();
    }

    public static String c(String str) {
        int length = str.length() - 1;
        int i = 0;
        while (!Character.isLetter(str.charAt(i)) && i < length) {
            i++;
        }
        char cCharAt = str.charAt(i);
        if (Character.isUpperCase(cCharAt)) {
            return str;
        }
        char upperCase = Character.toUpperCase(cCharAt);
        if (i == 0) {
            return upperCase + str.substring(1);
        }
        return str.substring(0, i) + upperCase + str.substring(i + 1);
    }

    public static ay0 valueOf(String str) {
        return (ay0) Enum.valueOf(ay0.class, str);
    }

    public static ay0[] values() {
        return (ay0[]) g.clone();
    }
}
