package com.webengage.sdk.android.utils.htmlspanner.j;

import com.webengage.sdk.android.utils.htmlspanner.j.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class a {
    public static int a = 1;
    private final List<String> b;
    private String c;
    private String d;
    private String e;
    private final List<d> f;
    private g g;
    private Character h;
    private g i;

    /* JADX INFO: renamed from: com.webengage.sdk.android.utils.htmlspanner.j.a$a, reason: collision with other inner class name */
    public static /* synthetic */ class C0111a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[g.values().length];
            a = iArr;
            try {
                iArr[g.INSIDE_SELECTOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[g.INSIDE_COMMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[g.INSIDE_PROPERTY_NAME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[g.INSIDE_VALUE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[g.INSIDE_VALUE_ROUND_BRACKET.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private a() {
        a = 1;
        this.c = "";
        this.d = "";
        this.e = "";
        this.f = new ArrayList();
        this.g = g.INSIDE_SELECTOR;
        this.h = null;
        this.i = null;
        this.b = new ArrayList();
    }

    public static List<e> a(String str) throws c {
        Character chValueOf;
        Character chValueOf2;
        a aVar = new a();
        ArrayList arrayList = new ArrayList();
        if (str != null && str.trim().length() != 0) {
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (i < str.length() - 1) {
                    char cCharAt2 = str.charAt(i + 1);
                    chValueOf = Character.valueOf(cCharAt);
                    chValueOf2 = Character.valueOf(cCharAt2);
                } else {
                    chValueOf = Character.valueOf(cCharAt);
                    chValueOf2 = null;
                }
                aVar.a(arrayList, chValueOf, chValueOf2);
            }
        }
        return arrayList;
    }

    private void a(Character ch) {
        if (b.a.equals(this.h) && b.b.equals(ch)) {
            this.g = this.i;
        }
    }

    private void a(List<e> list, Character ch) throws c {
        if (b.g.equals(ch)) {
            this.g = g.INSIDE_VALUE;
            return;
        }
        if (b.h.equals(ch)) {
            throw new c(c.a.FOUND_SEMICOLON_WHEN_READING_PROPERTY_NAME, "Unexpected character '" + ch + "' for property '" + this.d.trim() + "' in the selector '" + this.c.trim() + "' should end with an ';', not with '}'.");
        }
        if (!b.f.equals(ch)) {
            this.d += ch;
            return;
        }
        e eVar = new e();
        Iterator<String> it = this.b.iterator();
        while (it.hasNext()) {
            eVar.a(new f(it.next().trim()));
        }
        this.b.clear();
        f fVar = new f(this.c.trim());
        this.c = "";
        eVar.a(fVar);
        Iterator<d> it2 = this.f.iterator();
        while (it2.hasNext()) {
            eVar.a(it2.next());
        }
        this.f.clear();
        if (!eVar.a().isEmpty()) {
            list.add(eVar);
        }
        this.g = g.INSIDE_SELECTOR;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(java.util.List<com.webengage.sdk.android.utils.htmlspanner.j.e> r4, java.lang.Character r5, java.lang.Character r6) throws com.webengage.sdk.android.utils.htmlspanner.j.c {
        /*
            r3 = this;
            char r0 = r5.charValue()
            r1 = 1
            r2 = 10
            if (r0 != r2) goto Le
            int r0 = com.webengage.sdk.android.utils.htmlspanner.j.a.a
            int r0 = r0 + r1
            com.webengage.sdk.android.utils.htmlspanner.j.a.a = r0
        Le:
            java.lang.Character r0 = com.webengage.sdk.android.utils.htmlspanner.j.b.b
            boolean r0 = r0.equals(r5)
            if (r0 == 0) goto L28
            java.lang.Character r0 = com.webengage.sdk.android.utils.htmlspanner.j.b.a
            boolean r6 = r0.equals(r6)
            if (r6 == 0) goto L28
            com.webengage.sdk.android.utils.htmlspanner.j.g r6 = r3.g
            com.webengage.sdk.android.utils.htmlspanner.j.g r0 = com.webengage.sdk.android.utils.htmlspanner.j.g.INSIDE_COMMENT
            if (r6 == r0) goto L26
            r3.i = r6
        L26:
            r3.g = r0
        L28:
            int[] r6 = com.webengage.sdk.android.utils.htmlspanner.j.a.C0111a.a
            com.webengage.sdk.android.utils.htmlspanner.j.g r0 = r3.g
            int r0 = r0.ordinal()
            r6 = r6[r0]
            if (r6 == r1) goto L54
            r0 = 2
            if (r6 == r0) goto L50
            r0 = 3
            if (r6 == r0) goto L4c
            r0 = 4
            if (r6 == r0) goto L45
            r4 = 5
            if (r6 == r4) goto L41
            goto L57
        L41:
            r3.d(r5)
            goto L57
        L45:
            r3.c(r5)
            java.lang.Character r6 = com.webengage.sdk.android.utils.htmlspanner.j.b.f
            if (r5 != r6) goto L57
        L4c:
            r3.a(r4, r5)
            goto L57
        L50:
            r3.a(r5)
            goto L57
        L54:
            r3.b(r5)
        L57:
            r3.h = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.utils.htmlspanner.j.a.a(java.util.List, java.lang.Character, java.lang.Character):void");
    }

    private void b(Character ch) throws c {
        if (b.e.equals(ch)) {
            this.g = g.INSIDE_PROPERTY_NAME;
            return;
        }
        if (b.d.equals(ch)) {
            if (this.c.trim().length() == 0) {
                throw new c(c.a.FOUND_COLON_WHEN_READING_SELECTOR_NAME, "Found an ',' in a selector name without any actual name before it.");
            }
            this.b.add(this.c.trim());
            this.c = "";
            return;
        }
        this.c += ch;
    }

    private void c(Character ch) {
        if (b.h.equals(ch) || b.f.equals(ch)) {
            this.f.add(new d(this.d.trim(), this.e.trim()));
            this.d = "";
            this.e = "";
            this.g = g.INSIDE_PROPERTY_NAME;
            return;
        }
        Character ch2 = b.i;
        if (ch2.equals(ch)) {
            this.e += ch2;
            this.g = g.INSIDE_VALUE_ROUND_BRACKET;
            return;
        }
        if (b.g.equals(ch)) {
            this.e += ch;
            return;
        }
        this.e += ch;
    }

    private void d(Character ch) {
        Character ch2 = b.j;
        if (!ch2.equals(ch)) {
            this.e += ch;
            return;
        }
        this.e += ch2;
        this.g = g.INSIDE_VALUE;
    }
}
