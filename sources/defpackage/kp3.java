package defpackage;

import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import defpackage.ot1;
import java.io.IOException;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.ConcurrentModificationException;
import java.util.Currency;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* JADX INFO: loaded from: classes2.dex */
public final class kp3 {
    public static final hp3<String> A;
    public static final hp3<BigDecimal> B;
    public static final hp3<BigInteger> C;
    public static final mp3 D;
    public static final hp3<StringBuilder> E;
    public static final mp3 F;
    public static final hp3<StringBuffer> G;
    public static final mp3 H;
    public static final hp3<URL> I;
    public static final mp3 J;
    public static final hp3<URI> K;
    public static final mp3 L;
    public static final hp3<InetAddress> M;
    public static final pp3 N;
    public static final hp3<UUID> O;
    public static final mp3 P;
    public static final hp3<Currency> Q;
    public static final mp3 R;
    public static final r S;
    public static final hp3<Calendar> T;
    public static final op3 U;
    public static final hp3<Locale> V;
    public static final mp3 W;
    public static final hp3<hn1> X;
    public static final pp3 Y;
    public static final w Z;
    public static final hp3<Class> a;
    public static final mp3 b;
    public static final hp3<BitSet> c;
    public static final mp3 d;
    public static final hp3<Boolean> e;
    public static final hp3<Boolean> f;
    public static final np3 g;
    public static final hp3<Number> h;
    public static final np3 i;
    public static final hp3<Number> j;
    public static final np3 k;
    public static final hp3<Number> l;
    public static final np3 m;
    public static final hp3<AtomicInteger> n;
    public static final mp3 o;
    public static final hp3<AtomicBoolean> p;
    public static final mp3 q;
    public static final hp3<AtomicIntegerArray> r;
    public static final mp3 s;
    public static final hp3<Number> t;
    public static final hp3<Number> u;
    public static final hp3<Number> v;
    public static final hp3<Number> w;
    public static final mp3 x;
    public static final hp3<Character> y;
    public static final np3 z;

    public class a extends hp3<AtomicIntegerArray> {
        @Override // defpackage.hp3
        public final AtomicIntegerArray a(ln1 ln1Var) throws IOException {
            ArrayList arrayList = new ArrayList();
            ln1Var.a();
            while (ln1Var.N()) {
                try {
                    arrayList.add(Integer.valueOf(ln1Var.a0()));
                } catch (NumberFormatException e) {
                    throw new JsonSyntaxException(e);
                }
            }
            ln1Var.y();
            int size = arrayList.size();
            AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
            for (int i = 0; i < size; i++) {
                atomicIntegerArray.set(i, ((Integer) arrayList.get(i)).intValue());
            }
            return atomicIntegerArray;
        }

        @Override // defpackage.hp3
        public final void b(rn1 rn1Var, AtomicIntegerArray atomicIntegerArray) throws IOException {
            rn1Var.b();
            int length = atomicIntegerArray.length();
            for (int i = 0; i < length; i++) {
                rn1Var.b0(r6.get(i));
            }
            rn1Var.y();
        }
    }

    public class a0 extends hp3<Number> {
        @Override // defpackage.hp3
        public final Number a(ln1 ln1Var) throws IOException {
            if (ln1Var.i0() == 9) {
                ln1Var.e0();
                return null;
            }
            try {
                return Short.valueOf((short) ln1Var.a0());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        @Override // defpackage.hp3
        public final void b(rn1 rn1Var, Number number) throws IOException {
            rn1Var.d0(number);
        }
    }

    public class b extends hp3<Number> {
        @Override // defpackage.hp3
        public final Number a(ln1 ln1Var) throws IOException {
            if (ln1Var.i0() == 9) {
                ln1Var.e0();
                return null;
            }
            try {
                return Long.valueOf(ln1Var.b0());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        @Override // defpackage.hp3
        public final void b(rn1 rn1Var, Number number) throws IOException {
            rn1Var.d0(number);
        }
    }

    public class b0 extends hp3<Number> {
        @Override // defpackage.hp3
        public final Number a(ln1 ln1Var) throws IOException {
            if (ln1Var.i0() == 9) {
                ln1Var.e0();
                return null;
            }
            try {
                return Integer.valueOf(ln1Var.a0());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        @Override // defpackage.hp3
        public final void b(rn1 rn1Var, Number number) throws IOException {
            rn1Var.d0(number);
        }
    }

    public class c extends hp3<Number> {
        @Override // defpackage.hp3
        public final Number a(ln1 ln1Var) throws IOException {
            if (ln1Var.i0() != 9) {
                return Float.valueOf((float) ln1Var.Z());
            }
            ln1Var.e0();
            return null;
        }

        @Override // defpackage.hp3
        public final void b(rn1 rn1Var, Number number) throws IOException {
            rn1Var.d0(number);
        }
    }

    public class c0 extends hp3<AtomicInteger> {
        @Override // defpackage.hp3
        public final AtomicInteger a(ln1 ln1Var) {
            try {
                return new AtomicInteger(ln1Var.a0());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        @Override // defpackage.hp3
        public final void b(rn1 rn1Var, AtomicInteger atomicInteger) throws IOException {
            rn1Var.b0(atomicInteger.get());
        }
    }

    public class d extends hp3<Number> {
        @Override // defpackage.hp3
        public final Number a(ln1 ln1Var) throws IOException {
            if (ln1Var.i0() != 9) {
                return Double.valueOf(ln1Var.Z());
            }
            ln1Var.e0();
            return null;
        }

        @Override // defpackage.hp3
        public final void b(rn1 rn1Var, Number number) throws IOException {
            rn1Var.d0(number);
        }
    }

    public class d0 extends hp3<AtomicBoolean> {
        @Override // defpackage.hp3
        public final AtomicBoolean a(ln1 ln1Var) {
            return new AtomicBoolean(ln1Var.X());
        }

        @Override // defpackage.hp3
        public final void b(rn1 rn1Var, AtomicBoolean atomicBoolean) throws IOException {
            rn1Var.f0(atomicBoolean.get());
        }
    }

    public class e extends hp3<Number> {
        @Override // defpackage.hp3
        public final Number a(ln1 ln1Var) throws IOException {
            int iI0 = ln1Var.i0();
            int iB = t6.b(iI0);
            if (iB == 5 || iB == 6) {
                return new aq1(ln1Var.g0());
            }
            if (iB == 8) {
                ln1Var.e0();
                return null;
            }
            StringBuilder sbA = p12.a("Expecting number, got: ");
            sbA.append(b7.d(iI0));
            throw new JsonSyntaxException(sbA.toString());
        }

        @Override // defpackage.hp3
        public final void b(rn1 rn1Var, Number number) throws IOException {
            rn1Var.d0(number);
        }
    }

    public static final class e0<T extends Enum<T>> extends hp3<T> {
        public final Map<String, T> a = new HashMap();
        public final Map<T, String> b = new HashMap();

        public e0(Class<T> cls) {
            try {
                for (T t : cls.getEnumConstants()) {
                    String strName = t.name();
                    j83 j83Var = (j83) cls.getField(strName).getAnnotation(j83.class);
                    if (j83Var != null) {
                        strName = j83Var.value();
                        for (String str : j83Var.alternate()) {
                            this.a.put(str, t);
                        }
                    }
                    this.a.put(strName, t);
                    this.b.put(t, strName);
                }
            } catch (NoSuchFieldException e) {
                throw new AssertionError(e);
            }
        }

        @Override // defpackage.hp3
        public final Object a(ln1 ln1Var) throws IOException {
            if (ln1Var.i0() != 9) {
                return (Enum) this.a.get(ln1Var.g0());
            }
            ln1Var.e0();
            return null;
        }

        @Override // defpackage.hp3
        public final void b(rn1 rn1Var, Object obj) throws IOException {
            Enum r3 = (Enum) obj;
            rn1Var.e0(r3 == null ? null : (String) this.b.get(r3));
        }
    }

    public class f extends hp3<Character> {
        @Override // defpackage.hp3
        public final Character a(ln1 ln1Var) throws IOException {
            if (ln1Var.i0() == 9) {
                ln1Var.e0();
                return null;
            }
            String strG0 = ln1Var.g0();
            if (strG0.length() == 1) {
                return Character.valueOf(strG0.charAt(0));
            }
            throw new JsonSyntaxException(th3.a("Expecting character, got: ", strG0));
        }

        @Override // defpackage.hp3
        public final void b(rn1 rn1Var, Character ch) throws IOException {
            Character ch2 = ch;
            rn1Var.e0(ch2 == null ? null : String.valueOf(ch2));
        }
    }

    public class g extends hp3<String> {
        @Override // defpackage.hp3
        public final String a(ln1 ln1Var) throws IOException {
            int iI0 = ln1Var.i0();
            if (iI0 != 9) {
                return iI0 == 8 ? Boolean.toString(ln1Var.X()) : ln1Var.g0();
            }
            ln1Var.e0();
            return null;
        }

        @Override // defpackage.hp3
        public final void b(rn1 rn1Var, String str) throws IOException {
            rn1Var.e0(str);
        }
    }

    public class h extends hp3<BigDecimal> {
        @Override // defpackage.hp3
        public final BigDecimal a(ln1 ln1Var) throws IOException {
            if (ln1Var.i0() == 9) {
                ln1Var.e0();
                return null;
            }
            try {
                return new BigDecimal(ln1Var.g0());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        @Override // defpackage.hp3
        public final void b(rn1 rn1Var, BigDecimal bigDecimal) throws IOException {
            rn1Var.d0(bigDecimal);
        }
    }

    public class i extends hp3<BigInteger> {
        @Override // defpackage.hp3
        public final BigInteger a(ln1 ln1Var) throws IOException {
            if (ln1Var.i0() == 9) {
                ln1Var.e0();
                return null;
            }
            try {
                return new BigInteger(ln1Var.g0());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        @Override // defpackage.hp3
        public final void b(rn1 rn1Var, BigInteger bigInteger) throws IOException {
            rn1Var.d0(bigInteger);
        }
    }

    public class j extends hp3<StringBuilder> {
        @Override // defpackage.hp3
        public final StringBuilder a(ln1 ln1Var) throws IOException {
            if (ln1Var.i0() != 9) {
                return new StringBuilder(ln1Var.g0());
            }
            ln1Var.e0();
            return null;
        }

        @Override // defpackage.hp3
        public final void b(rn1 rn1Var, StringBuilder sb) throws IOException {
            StringBuilder sb2 = sb;
            rn1Var.e0(sb2 == null ? null : sb2.toString());
        }
    }

    public class k extends hp3<Class> {
        @Override // defpackage.hp3
        public final Class a(ln1 ln1Var) {
            throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
        }

        @Override // defpackage.hp3
        public final void b(rn1 rn1Var, Class cls) {
            StringBuilder sbA = p12.a("Attempted to serialize java.lang.Class: ");
            sbA.append(cls.getName());
            sbA.append(". Forgot to register a type adapter?");
            throw new UnsupportedOperationException(sbA.toString());
        }
    }

    public class l extends hp3<StringBuffer> {
        @Override // defpackage.hp3
        public final StringBuffer a(ln1 ln1Var) throws IOException {
            if (ln1Var.i0() != 9) {
                return new StringBuffer(ln1Var.g0());
            }
            ln1Var.e0();
            return null;
        }

        @Override // defpackage.hp3
        public final void b(rn1 rn1Var, StringBuffer stringBuffer) throws IOException {
            StringBuffer stringBuffer2 = stringBuffer;
            rn1Var.e0(stringBuffer2 == null ? null : stringBuffer2.toString());
        }
    }

    public class m extends hp3<URL> {
        @Override // defpackage.hp3
        public final URL a(ln1 ln1Var) throws IOException {
            if (ln1Var.i0() == 9) {
                ln1Var.e0();
            } else {
                String strG0 = ln1Var.g0();
                if (!"null".equals(strG0)) {
                    return new URL(strG0);
                }
            }
            return null;
        }

        @Override // defpackage.hp3
        public final void b(rn1 rn1Var, URL url) throws IOException {
            URL url2 = url;
            rn1Var.e0(url2 == null ? null : url2.toExternalForm());
        }
    }

    public class n extends hp3<URI> {
        @Override // defpackage.hp3
        public final URI a(ln1 ln1Var) throws IOException {
            if (ln1Var.i0() == 9) {
                ln1Var.e0();
            } else {
                try {
                    String strG0 = ln1Var.g0();
                    if (!"null".equals(strG0)) {
                        return new URI(strG0);
                    }
                } catch (URISyntaxException e) {
                    throw new JsonIOException(e);
                }
            }
            return null;
        }

        @Override // defpackage.hp3
        public final void b(rn1 rn1Var, URI uri) throws IOException {
            URI uri2 = uri;
            rn1Var.e0(uri2 == null ? null : uri2.toASCIIString());
        }
    }

    public class o extends hp3<InetAddress> {
        @Override // defpackage.hp3
        public final InetAddress a(ln1 ln1Var) throws IOException {
            if (ln1Var.i0() != 9) {
                return InetAddress.getByName(ln1Var.g0());
            }
            ln1Var.e0();
            return null;
        }

        @Override // defpackage.hp3
        public final void b(rn1 rn1Var, InetAddress inetAddress) throws IOException {
            InetAddress inetAddress2 = inetAddress;
            rn1Var.e0(inetAddress2 == null ? null : inetAddress2.getHostAddress());
        }
    }

    public class p extends hp3<UUID> {
        @Override // defpackage.hp3
        public final UUID a(ln1 ln1Var) throws IOException {
            if (ln1Var.i0() != 9) {
                return UUID.fromString(ln1Var.g0());
            }
            ln1Var.e0();
            return null;
        }

        @Override // defpackage.hp3
        public final void b(rn1 rn1Var, UUID uuid) throws IOException {
            UUID uuid2 = uuid;
            rn1Var.e0(uuid2 == null ? null : uuid2.toString());
        }
    }

    public class q extends hp3<Currency> {
        @Override // defpackage.hp3
        public final Currency a(ln1 ln1Var) {
            return Currency.getInstance(ln1Var.g0());
        }

        @Override // defpackage.hp3
        public final void b(rn1 rn1Var, Currency currency) throws IOException {
            rn1Var.e0(currency.getCurrencyCode());
        }
    }

    public class r implements ip3 {

        public class a extends hp3<Timestamp> {
            public final /* synthetic */ hp3 a;

            public a(hp3 hp3Var) {
                this.a = hp3Var;
            }

            @Override // defpackage.hp3
            public final Timestamp a(ln1 ln1Var) {
                Date date = (Date) this.a.a(ln1Var);
                if (date != null) {
                    return new Timestamp(date.getTime());
                }
                return null;
            }

            @Override // defpackage.hp3
            public final void b(rn1 rn1Var, Timestamp timestamp) {
                this.a.b(rn1Var, timestamp);
            }
        }

        @Override // defpackage.ip3
        public final <T> hp3<T> b(y71 y71Var, rp3<T> rp3Var) {
            if (rp3Var.a != Timestamp.class) {
                return null;
            }
            y71Var.getClass();
            return new a(y71Var.e(new rp3<>(Date.class)));
        }
    }

    public class s extends hp3<Calendar> {
        @Override // defpackage.hp3
        public final Calendar a(ln1 ln1Var) throws IOException {
            if (ln1Var.i0() == 9) {
                ln1Var.e0();
                return null;
            }
            ln1Var.b();
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            while (ln1Var.i0() != 4) {
                String strC0 = ln1Var.c0();
                int iA0 = ln1Var.a0();
                if ("year".equals(strC0)) {
                    i = iA0;
                } else if ("month".equals(strC0)) {
                    i2 = iA0;
                } else if ("dayOfMonth".equals(strC0)) {
                    i3 = iA0;
                } else if ("hourOfDay".equals(strC0)) {
                    i4 = iA0;
                } else if (uu2.COL_MINUTE.equals(strC0)) {
                    i5 = iA0;
                } else if ("second".equals(strC0)) {
                    i6 = iA0;
                }
            }
            ln1Var.E();
            return new GregorianCalendar(i, i2, i3, i4, i5, i6);
        }

        @Override // defpackage.hp3
        public final void b(rn1 rn1Var, Calendar calendar) throws IOException {
            if (calendar == null) {
                rn1Var.R();
                return;
            }
            rn1Var.g();
            rn1Var.I("year");
            rn1Var.b0(r4.get(1));
            rn1Var.I("month");
            rn1Var.b0(r4.get(2));
            rn1Var.I("dayOfMonth");
            rn1Var.b0(r4.get(5));
            rn1Var.I("hourOfDay");
            rn1Var.b0(r4.get(11));
            rn1Var.I(uu2.COL_MINUTE);
            rn1Var.b0(r4.get(12));
            rn1Var.I("second");
            rn1Var.b0(r4.get(13));
            rn1Var.E();
        }
    }

    public class t extends hp3<Locale> {
        @Override // defpackage.hp3
        public final Locale a(ln1 ln1Var) throws IOException {
            if (ln1Var.i0() == 9) {
                ln1Var.e0();
                return null;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(ln1Var.g0(), "_");
            String strNextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String strNextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String strNextToken3 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            return (strNextToken2 == null && strNextToken3 == null) ? new Locale(strNextToken) : strNextToken3 == null ? new Locale(strNextToken, strNextToken2) : new Locale(strNextToken, strNextToken2, strNextToken3);
        }

        @Override // defpackage.hp3
        public final void b(rn1 rn1Var, Locale locale) throws IOException {
            Locale locale2 = locale;
            rn1Var.e0(locale2 == null ? null : locale2.toString());
        }
    }

    public class u extends hp3<hn1> {
        /* JADX WARN: Type inference failed for: r2v0, types: [java.util.ArrayList, java.util.List<hn1>] */
        @Override // defpackage.hp3
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final hn1 a(ln1 ln1Var) throws IOException {
            int iB = t6.b(ln1Var.i0());
            if (iB == 0) {
                fn1 fn1Var = new fn1();
                ln1Var.a();
                while (ln1Var.N()) {
                    fn1Var.a.add(a(ln1Var));
                }
                ln1Var.y();
                return fn1Var;
            }
            if (iB == 2) {
                jn1 jn1Var = new jn1();
                ln1Var.b();
                while (ln1Var.N()) {
                    jn1Var.f(ln1Var.c0(), a(ln1Var));
                }
                ln1Var.E();
                return jn1Var;
            }
            if (iB == 5) {
                return new kn1(ln1Var.g0());
            }
            if (iB == 6) {
                return new kn1(new aq1(ln1Var.g0()));
            }
            if (iB == 7) {
                return new kn1(Boolean.valueOf(ln1Var.X()));
            }
            if (iB != 8) {
                throw new IllegalArgumentException();
            }
            ln1Var.e0();
            return in1.a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.hp3
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final void b(rn1 rn1Var, hn1 hn1Var) throws IOException {
            if (hn1Var == null || (hn1Var instanceof in1)) {
                rn1Var.R();
                return;
            }
            if (hn1Var instanceof kn1) {
                kn1 kn1VarC = hn1Var.c();
                Serializable serializable = kn1VarC.a;
                if (serializable instanceof Number) {
                    rn1Var.d0(kn1VarC.g());
                    return;
                } else if (serializable instanceof Boolean) {
                    rn1Var.f0(kn1VarC.f());
                    return;
                } else {
                    rn1Var.e0(kn1VarC.e());
                    return;
                }
            }
            if (hn1Var instanceof fn1) {
                rn1Var.b();
                Iterator<hn1> it = hn1Var.a().iterator();
                while (it.hasNext()) {
                    b(rn1Var, it.next());
                }
                rn1Var.y();
                return;
            }
            if (!(hn1Var instanceof jn1)) {
                StringBuilder sbA = p12.a("Couldn't write ");
                sbA.append(hn1Var.getClass());
                throw new IllegalArgumentException(sbA.toString());
            }
            rn1Var.g();
            ot1 ot1Var = ot1.this;
            ot1.e eVar = ot1Var.e.d;
            int i = ot1Var.d;
            while (true) {
                ot1.e eVar2 = ot1Var.e;
                if (!(eVar != eVar2)) {
                    rn1Var.E();
                    return;
                }
                if (eVar == eVar2) {
                    throw new NoSuchElementException();
                }
                if (ot1Var.d != i) {
                    throw new ConcurrentModificationException();
                }
                ot1.e eVar3 = eVar.d;
                rn1Var.I((String) eVar.f);
                b(rn1Var, (hn1) eVar.g);
                eVar = eVar3;
            }
        }
    }

    public class v extends hp3<BitSet> {
        /* JADX WARN: Removed duplicated region for block: B:21:0x004c  */
        @Override // defpackage.hp3
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.util.BitSet a(defpackage.ln1 r7) throws java.io.IOException {
            /*
                r6 = this;
                java.util.BitSet r0 = new java.util.BitSet
                r0.<init>()
                r7.a()
                int r1 = r7.i0()
                r2 = 0
            Ld:
                r3 = 2
                if (r1 == r3) goto L66
                int r3 = defpackage.t6.b(r1)
                r4 = 5
                r5 = 1
                if (r3 == r4) goto L41
                r4 = 6
                if (r3 == r4) goto L3a
                r4 = 7
                if (r3 != r4) goto L23
                boolean r1 = r7.X()
                goto L4e
            L23:
                com.google.gson.JsonSyntaxException r7 = new com.google.gson.JsonSyntaxException
                java.lang.String r0 = "Invalid bitset value type: "
                java.lang.StringBuilder r0 = defpackage.p12.a(r0)
                java.lang.String r1 = defpackage.b7.d(r1)
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                r7.<init>(r0)
                throw r7
            L3a:
                int r1 = r7.a0()
                if (r1 == 0) goto L4c
                goto L4d
            L41:
                java.lang.String r1 = r7.g0()
                int r1 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.NumberFormatException -> L5a
                if (r1 == 0) goto L4c
                goto L4d
            L4c:
                r5 = 0
            L4d:
                r1 = r5
            L4e:
                if (r1 == 0) goto L53
                r0.set(r2)
            L53:
                int r2 = r2 + 1
                int r1 = r7.i0()
                goto Ld
            L5a:
                com.google.gson.JsonSyntaxException r7 = new com.google.gson.JsonSyntaxException
                java.lang.String r0 = "Error: Expecting: bitset number value (1, 0), Found: "
                java.lang.String r0 = defpackage.th3.a(r0, r1)
                r7.<init>(r0)
                throw r7
            L66:
                r7.y()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: kp3.v.a(ln1):java.lang.Object");
        }

        @Override // defpackage.hp3
        public final void b(rn1 rn1Var, BitSet bitSet) throws IOException {
            BitSet bitSet2 = bitSet;
            rn1Var.b();
            int length = bitSet2.length();
            for (int i = 0; i < length; i++) {
                rn1Var.b0(bitSet2.get(i) ? 1L : 0L);
            }
            rn1Var.y();
        }
    }

    public class w implements ip3 {
        @Override // defpackage.ip3
        public final <T> hp3<T> b(y71 y71Var, rp3<T> rp3Var) {
            Class<? super T> superclass = rp3Var.a;
            if (!Enum.class.isAssignableFrom(superclass) || superclass == Enum.class) {
                return null;
            }
            if (!superclass.isEnum()) {
                superclass = superclass.getSuperclass();
            }
            return new e0(superclass);
        }
    }

    public class x extends hp3<Boolean> {
        @Override // defpackage.hp3
        public final Boolean a(ln1 ln1Var) throws IOException {
            int iI0 = ln1Var.i0();
            if (iI0 != 9) {
                return iI0 == 6 ? Boolean.valueOf(Boolean.parseBoolean(ln1Var.g0())) : Boolean.valueOf(ln1Var.X());
            }
            ln1Var.e0();
            return null;
        }

        @Override // defpackage.hp3
        public final void b(rn1 rn1Var, Boolean bool) throws IOException {
            rn1Var.c0(bool);
        }
    }

    public class y extends hp3<Boolean> {
        @Override // defpackage.hp3
        public final Boolean a(ln1 ln1Var) throws IOException {
            if (ln1Var.i0() != 9) {
                return Boolean.valueOf(ln1Var.g0());
            }
            ln1Var.e0();
            return null;
        }

        @Override // defpackage.hp3
        public final void b(rn1 rn1Var, Boolean bool) throws IOException {
            Boolean bool2 = bool;
            rn1Var.e0(bool2 == null ? "null" : bool2.toString());
        }
    }

    public class z extends hp3<Number> {
        @Override // defpackage.hp3
        public final Number a(ln1 ln1Var) throws IOException {
            if (ln1Var.i0() == 9) {
                ln1Var.e0();
                return null;
            }
            try {
                return Byte.valueOf((byte) ln1Var.a0());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        @Override // defpackage.hp3
        public final void b(rn1 rn1Var, Number number) throws IOException {
            rn1Var.d0(number);
        }
    }

    static {
        gp3 gp3Var = new gp3(new k());
        a = gp3Var;
        b = new mp3(Class.class, gp3Var);
        gp3 gp3Var2 = new gp3(new v());
        c = gp3Var2;
        d = new mp3(BitSet.class, gp3Var2);
        x xVar = new x();
        e = xVar;
        f = new y();
        g = new np3(Boolean.TYPE, Boolean.class, xVar);
        z zVar = new z();
        h = zVar;
        i = new np3(Byte.TYPE, Byte.class, zVar);
        a0 a0Var = new a0();
        j = a0Var;
        k = new np3(Short.TYPE, Short.class, a0Var);
        b0 b0Var = new b0();
        l = b0Var;
        m = new np3(Integer.TYPE, Integer.class, b0Var);
        gp3 gp3Var3 = new gp3(new c0());
        n = gp3Var3;
        o = new mp3(AtomicInteger.class, gp3Var3);
        gp3 gp3Var4 = new gp3(new d0());
        p = gp3Var4;
        q = new mp3(AtomicBoolean.class, gp3Var4);
        gp3 gp3Var5 = new gp3(new a());
        r = gp3Var5;
        s = new mp3(AtomicIntegerArray.class, gp3Var5);
        t = new b();
        u = new c();
        v = new d();
        e eVar = new e();
        w = eVar;
        x = new mp3(Number.class, eVar);
        f fVar = new f();
        y = fVar;
        z = new np3(Character.TYPE, Character.class, fVar);
        g gVar = new g();
        A = gVar;
        B = new h();
        C = new i();
        D = new mp3(String.class, gVar);
        j jVar = new j();
        E = jVar;
        F = new mp3(StringBuilder.class, jVar);
        l lVar = new l();
        G = lVar;
        H = new mp3(StringBuffer.class, lVar);
        m mVar = new m();
        I = mVar;
        J = new mp3(URL.class, mVar);
        n nVar = new n();
        K = nVar;
        L = new mp3(URI.class, nVar);
        o oVar = new o();
        M = oVar;
        N = new pp3(InetAddress.class, oVar);
        p pVar = new p();
        O = pVar;
        P = new mp3(UUID.class, pVar);
        gp3 gp3Var6 = new gp3(new q());
        Q = gp3Var6;
        R = new mp3(Currency.class, gp3Var6);
        S = new r();
        s sVar = new s();
        T = sVar;
        U = new op3(Calendar.class, GregorianCalendar.class, sVar);
        t tVar = new t();
        V = tVar;
        W = new mp3(Locale.class, tVar);
        u uVar = new u();
        X = uVar;
        Y = new pp3(hn1.class, uVar);
        Z = new w();
    }
}
