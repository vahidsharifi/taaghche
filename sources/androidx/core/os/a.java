package androidx.core.os;

import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import defpackage.it1;
import defpackage.p12;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class a implements LocaleListInterface {
    public static final Locale[] c = new Locale[0];
    public static final Locale d = new Locale("en", "XA");
    public static final Locale e = new Locale("ar", "XB");
    public final Locale[] a;

    @NonNull
    public final String b;

    /* JADX INFO: renamed from: androidx.core.os.a$a, reason: collision with other inner class name */
    @RequiresApi(21)
    public static class C0018a {
        @DoNotInline
        public static String a(Locale locale) {
            return locale.getScript();
        }
    }

    static {
        LocaleListCompat.forLanguageTagCompat("en-Latn");
    }

    public a(@NonNull Locale... localeArr) {
        if (localeArr.length == 0) {
            this.a = c;
            this.b = "";
            return;
        }
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < localeArr.length; i++) {
            Locale locale = localeArr[i];
            if (locale == null) {
                throw new NullPointerException(it1.a("list[", i, "] is null"));
            }
            if (!hashSet.contains(locale)) {
                Locale locale2 = (Locale) locale.clone();
                arrayList.add(locale2);
                sb.append(locale2.getLanguage());
                String country = locale2.getCountry();
                if (country != null && !country.isEmpty()) {
                    sb.append('-');
                    sb.append(locale2.getCountry());
                }
                if (i < localeArr.length - 1) {
                    sb.append(',');
                }
                hashSet.add(locale2);
            }
        }
        this.a = (Locale[]) arrayList.toArray(new Locale[0]);
        this.b = sb.toString();
    }

    public static boolean b(Locale locale) {
        return d.equals(locale) || e.equals(locale);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005c  */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.util.Locale] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int a(java.util.Locale r10) {
        /*
            r9 = this;
            r0 = 0
            r1 = 0
        L2:
            java.util.Locale[] r2 = r9.a
            int r3 = r2.length
            if (r1 >= r3) goto L75
            r2 = r2[r1]
            boolean r3 = r10.equals(r2)
            r4 = 1
            if (r3 == 0) goto L11
            goto L6f
        L11:
            java.lang.String r3 = r10.getLanguage()
            java.lang.String r5 = r2.getLanguage()
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L20
            goto L5c
        L20:
            boolean r3 = b(r10)
            if (r3 != 0) goto L5c
            boolean r3 = b(r2)
            if (r3 == 0) goto L2d
            goto L5c
        L2d:
            int r3 = android.os.Build.VERSION.SDK_INT
            r5 = 21
            java.lang.String r6 = ""
            if (r3 < r5) goto L40
            java.lang.String r7 = androidx.core.os.a.C0018a.a(r10)
            boolean r8 = r7.isEmpty()
            if (r8 != 0) goto L40
            goto L41
        L40:
            r7 = r6
        L41:
            boolean r8 = r7.isEmpty()
            if (r8 == 0) goto L5e
            java.lang.String r3 = r10.getCountry()
            boolean r5 = r3.isEmpty()
            if (r5 != 0) goto L6f
            java.lang.String r2 = r2.getCountry()
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L5c
            goto L6f
        L5c:
            r4 = 0
            goto L6f
        L5e:
            if (r3 < r5) goto L6b
            java.lang.String r2 = androidx.core.os.a.C0018a.a(r2)
            boolean r3 = r2.isEmpty()
            if (r3 != 0) goto L6b
            r6 = r2
        L6b:
            boolean r4 = r7.equals(r6)
        L6f:
            if (r4 <= 0) goto L72
            return r1
        L72:
            int r1 = r1 + 1
            goto L2
        L75:
            r10 = 2147483647(0x7fffffff, float:NaN)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.os.a.a(java.util.Locale):int");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        Locale[] localeArr = ((a) obj).a;
        if (this.a.length != localeArr.length) {
            return false;
        }
        int i = 0;
        while (true) {
            Locale[] localeArr2 = this.a;
            if (i >= localeArr2.length) {
                return true;
            }
            if (!localeArr2[i].equals(localeArr[i])) {
                return false;
            }
            i++;
        }
    }

    @Override // androidx.core.os.LocaleListInterface
    public final Locale get(int i) {
        if (i >= 0) {
            Locale[] localeArr = this.a;
            if (i < localeArr.length) {
                return localeArr[i];
            }
        }
        return null;
    }

    @Override // androidx.core.os.LocaleListInterface
    public final Locale getFirstMatch(@NonNull String[] strArr) {
        List listAsList = Arrays.asList(strArr);
        Locale[] localeArr = this.a;
        int i = 0;
        if (localeArr.length != 1) {
            if (localeArr.length == 0) {
                i = -1;
            } else {
                Iterator it = listAsList.iterator();
                int i2 = Integer.MAX_VALUE;
                while (true) {
                    if (it.hasNext()) {
                        int iA = a(LocaleListCompat.forLanguageTagCompat((String) it.next()));
                        if (iA == 0) {
                            break;
                        }
                        if (iA < i2) {
                            i2 = iA;
                        }
                    } else if (i2 != Integer.MAX_VALUE) {
                        i = i2;
                    }
                }
            }
        }
        if (i == -1) {
            return null;
        }
        return this.a[i];
    }

    @Override // androidx.core.os.LocaleListInterface
    @Nullable
    public final Object getLocaleList() {
        return null;
    }

    public final int hashCode() {
        int iHashCode = 1;
        for (Locale locale : this.a) {
            iHashCode = (iHashCode * 31) + locale.hashCode();
        }
        return iHashCode;
    }

    @Override // androidx.core.os.LocaleListInterface
    public final int indexOf(Locale locale) {
        int i = 0;
        while (true) {
            Locale[] localeArr = this.a;
            if (i >= localeArr.length) {
                return -1;
            }
            if (localeArr[i].equals(locale)) {
                return i;
            }
            i++;
        }
    }

    @Override // androidx.core.os.LocaleListInterface
    public final boolean isEmpty() {
        return this.a.length == 0;
    }

    @Override // androidx.core.os.LocaleListInterface
    public final int size() {
        return this.a.length;
    }

    @Override // androidx.core.os.LocaleListInterface
    public final String toLanguageTags() {
        return this.b;
    }

    @NonNull
    public final String toString() {
        StringBuilder sbA = p12.a("[");
        int i = 0;
        while (true) {
            Locale[] localeArr = this.a;
            if (i >= localeArr.length) {
                sbA.append("]");
                return sbA.toString();
            }
            sbA.append(localeArr[i]);
            if (i < this.a.length - 1) {
                sbA.append(',');
            }
            i++;
        }
    }
}
