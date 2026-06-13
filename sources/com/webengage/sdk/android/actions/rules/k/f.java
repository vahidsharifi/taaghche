package com.webengage.sdk.android.actions.rules.k;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class f implements Iterator<String> {
    private String a;
    private int e;
    private List<Integer> h;
    private boolean i;
    private int b = 0;
    private char c = 0;
    private String d = "";
    private int f = 0;
    private int g = 0;

    public f(String str, boolean z) {
        this.a = null;
        this.e = 0;
        this.i = false;
        String strTrim = str.trim();
        this.a = strTrim;
        this.e = strTrim.length();
        this.h = new ArrayList();
        this.i = z;
        if (z) {
            c();
        }
    }

    private int a(int i) {
        int i2 = i + 1;
        if (i2 < this.a.length()) {
            return this.a.charAt(i2);
        }
        return -1;
    }

    private void c() {
        StringBuilder sb = new StringBuilder();
        this.g = 0;
        boolean z = false;
        int i = -1;
        while (this.g < this.a.length()) {
            sb.setLength(0);
            this.f = this.g;
            int i2 = -1;
            int length = 0;
            while (true) {
                if (this.f >= this.a.length()) {
                    break;
                }
                char cCharAt = this.a.charAt(this.f);
                this.c = cCharAt;
                sb.append(cCharAt);
                char c = this.c;
                if (c == '\"' && i == -1 && z) {
                    this.g = this.f;
                    z = false;
                    break;
                }
                if (c == '\"' && i == 1) {
                    i = -1;
                } else if (sb.toString().equals("\"") && i == -1 && !z) {
                    z = true;
                } else if (this.c == '\\' && z) {
                    i *= -1;
                } else if (!z && c.a().e(sb.toString())) {
                    length = sb.length();
                    i2 = this.f;
                }
                this.f++;
            }
            if (i2 != -1) {
                if (this.h.size() == 0) {
                    this.h.add(0);
                    this.h.add(Integer.valueOf((i2 - length) + 1));
                }
                if (this.h.size() > 0) {
                    List<Integer> list = this.h;
                    int i3 = (i2 - length) + 1;
                    if (list.get(list.size() - 1).intValue() != i3) {
                        List<Integer> list2 = this.h;
                        list2.add(list2.get(list2.size() - 1));
                        this.h.add(Integer.valueOf(i3));
                    }
                }
                this.h.add(Integer.valueOf((i2 - length) + 1));
                this.h.add(Integer.valueOf(i2 + 1));
                this.g = i2;
            }
            this.g++;
        }
        if (this.h.size() == 0) {
            this.h.add(0);
            this.h.add(Integer.valueOf(this.e));
        }
        if (this.h.size() > 0) {
            List<Integer> list3 = this.h;
            if (list3.get(list3.size() - 1).intValue() != this.e) {
                List<Integer> list4 = this.h;
                list4.add(list4.get(list4.size() - 1));
                this.h.add(Integer.valueOf(this.e));
            }
        }
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String next() {
        if (!this.i) {
            return b();
        }
        String str = this.a;
        List<Integer> list = this.h;
        int i = this.b;
        this.b = i + 1;
        int iIntValue = list.get(i).intValue();
        List<Integer> list2 = this.h;
        int i2 = this.b;
        this.b = i2 + 1;
        String strSubstring = str.substring(iIntValue, list2.get(i2).intValue());
        this.d = strSubstring;
        return strSubstring;
    }

    public int b(int i) {
        do {
            i++;
            if (i >= this.a.length()) {
                return -1;
            }
        } while (this.a.charAt(i) == ' ');
        return this.a.charAt(i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x003f, code lost:
    
        if (r3 != false) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String b() {
        /*
            Method dump skipped, instruction units count: 642
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.actions.rules.k.f.b():java.lang.String");
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.i ? this.b < this.h.size() : this.f < this.a.length();
    }

    @Override // java.util.Iterator
    public void remove() {
    }
}
