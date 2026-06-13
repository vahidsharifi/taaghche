package defpackage;

import com.google.android.exoplayer2.util.FileTypes;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import retrofit.client.Header;
import retrofit.client.Response;
import retrofit.http.Body;
import retrofit.http.EncodedPath;
import retrofit.http.EncodedQuery;
import retrofit.http.EncodedQueryMap;
import retrofit.http.Field;
import retrofit.http.FieldMap;
import retrofit.http.FormUrlEncoded;
import retrofit.http.Headers;
import retrofit.http.Multipart;
import retrofit.http.Part;
import retrofit.http.PartMap;
import retrofit.http.Path;
import retrofit.http.Query;
import retrofit.http.QueryMap;
import retrofit.http.RestMethod;
import retrofit.http.Streaming;
import rx.Observable;

/* JADX INFO: loaded from: classes3.dex */
public final class ux2 {
    public static final Pattern p = Pattern.compile("[a-zA-Z][a-zA-Z0-9_-]*");
    public static final Pattern q = Pattern.compile("\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}");
    public final Method a;
    public final boolean c;
    public final boolean d;
    public Type e;
    public String g;
    public boolean h;
    public String i;
    public Set<String> j;
    public String k;
    public List<Header> l;
    public String m;
    public boolean n;
    public Annotation[] o;
    public boolean b = false;
    public int f = 1;

    public static final class a {
        public static Type a(Type type, Class cls) {
            return yp3.e(type, cls, Observable.class);
        }

        public static boolean b(Class cls) {
            return cls == Observable.class;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public ux2(java.lang.reflect.Method r8) {
        /*
            r7 = this;
            r7.<init>()
            r0 = 0
            r7.b = r0
            r1 = 1
            r7.f = r1
            r7.a = r8
            java.lang.Class<retrofit.Callback> r2 = retrofit.Callback.class
            java.lang.reflect.Type r3 = r8.getGenericReturnType()
            java.lang.reflect.Type[] r8 = r8.getGenericParameterTypes()
            int r4 = r8.length
            r5 = 0
            if (r4 <= 0) goto L32
            int r4 = r8.length
            int r4 = r4 - r1
            r8 = r8[r4]
            boolean r4 = r8 instanceof java.lang.reflect.ParameterizedType
            if (r4 == 0) goto L29
            r4 = r8
            java.lang.reflect.ParameterizedType r4 = (java.lang.reflect.ParameterizedType) r4
            java.lang.reflect.Type r4 = r4.getRawType()
            goto L2a
        L29:
            r4 = r8
        L2a:
            boolean r6 = r4 instanceof java.lang.Class
            if (r6 == 0) goto L33
            r5 = r4
            java.lang.Class r5 = (java.lang.Class) r5
            goto L33
        L32:
            r8 = r5
        L33:
            java.lang.Class r4 = java.lang.Void.TYPE
            if (r3 == r4) goto L39
            r4 = 1
            goto L3a
        L39:
            r4 = 0
        L3a:
            if (r5 == 0) goto L44
            boolean r5 = r2.isAssignableFrom(r5)
            if (r5 == 0) goto L44
            r5 = 1
            goto L45
        L44:
            r5 = 0
        L45:
            if (r4 == 0) goto L53
            if (r5 != 0) goto L4a
            goto L53
        L4a:
            java.lang.Object[] r8 = new java.lang.Object[r0]
            java.lang.String r0 = "Must have return type or Callback as last argument, not both."
            java.lang.RuntimeException r8 = r7.c(r0, r8)
            throw r8
        L53:
            if (r4 != 0) goto L61
            if (r5 == 0) goto L58
            goto L61
        L58:
            java.lang.Object[] r8 = new java.lang.Object[r0]
            java.lang.String r0 = "Must have either a return type or Callback as last argument."
            java.lang.RuntimeException r8 = r7.c(r0, r8)
            throw r8
        L61:
            r5 = 2
            r6 = 3
            if (r4 == 0) goto L85
            boolean r8 = retrofit.a.b
            if (r8 == 0) goto L81
            java.lang.Class r8 = defpackage.yp3.d(r3)
            boolean r2 = ux2.a.b(r8)
            if (r2 == 0) goto L81
            java.lang.reflect.Type r8 = ux2.a.a(r3, r8)
            java.lang.reflect.ParameterizedType r8 = (java.lang.reflect.ParameterizedType) r8
            java.lang.reflect.Type r8 = a(r8)
            r7.e = r8
            r8 = 2
            goto L9a
        L81:
            r7.e = r3
            r8 = 3
            goto L9a
        L85:
            java.lang.Class r3 = defpackage.yp3.d(r8)
            java.lang.reflect.Type r8 = defpackage.yp3.e(r8, r3, r2)
            boolean r2 = r8 instanceof java.lang.reflect.ParameterizedType
            if (r2 == 0) goto La7
            java.lang.reflect.ParameterizedType r8 = (java.lang.reflect.ParameterizedType) r8
            java.lang.reflect.Type r8 = a(r8)
            r7.e = r8
            r8 = 1
        L9a:
            if (r8 != r6) goto L9e
            r2 = 1
            goto L9f
        L9e:
            r2 = 0
        L9f:
            r7.c = r2
            if (r8 != r5) goto La4
            r0 = 1
        La4:
            r7.d = r0
            return
        La7:
            java.lang.Object[] r8 = new java.lang.Object[r0]
            java.lang.String r0 = "Last parameter must be of type Callback<X> or Callback<? super X>."
            java.lang.RuntimeException r8 = r7.c(r0, r8)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ux2.<init>(java.lang.reflect.Method):void");
    }

    public static Type a(ParameterizedType parameterizedType) {
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        for (int i = 0; i < actualTypeArguments.length; i++) {
            Type type = actualTypeArguments[i];
            if (type instanceof WildcardType) {
                actualTypeArguments[i] = ((WildcardType) type).getUpperBounds()[0];
            }
        }
        return actualTypeArguments[0];
    }

    public final synchronized void b() {
        if (this.b) {
            return;
        }
        e();
        f();
        this.b = true;
    }

    public final RuntimeException c(String str, Object... objArr) {
        if (objArr.length > 0) {
            str = String.format(str, objArr);
        }
        return new IllegalArgumentException(this.a.getDeclaringClass().getSimpleName() + "." + this.a.getName() + ": " + str);
    }

    public final RuntimeException d(int i, String str, Object... objArr) {
        StringBuilder sbE = v1.e(str, " (parameter #");
        sbE.append(i + 1);
        sbE.append(")");
        return c(sbE.toString(), objArr);
    }

    public final void e() {
        String strSubstring;
        RestMethod restMethod;
        String strSubstring2;
        for (Annotation annotation : this.a.getAnnotations()) {
            Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
            Annotation[] annotations = clsAnnotationType.getAnnotations();
            int length = annotations.length;
            int i = 0;
            while (true) {
                strSubstring = null;
                if (i >= length) {
                    restMethod = null;
                    break;
                }
                Annotation annotation2 = annotations[i];
                if (RestMethod.class == annotation2.annotationType()) {
                    restMethod = (RestMethod) annotation2;
                    break;
                }
                i++;
            }
            if (restMethod != null) {
                Object obj = this.g;
                if (obj != null) {
                    throw c("Only one HTTP method is allowed. Found: %s and %s.", obj, restMethod.value());
                }
                try {
                    String str = (String) clsAnnotationType.getMethod("value", new Class[0]).invoke(annotation, new Object[0]);
                    if (str == null || str.length() == 0 || str.charAt(0) != '/') {
                        throw c("URL path \"%s\" must start with '/'.", str);
                    }
                    int iIndexOf = str.indexOf(63);
                    if (iIndexOf == -1 || iIndexOf >= str.length() - 1) {
                        strSubstring2 = str;
                    } else {
                        strSubstring2 = str.substring(0, iIndexOf);
                        strSubstring = str.substring(iIndexOf + 1);
                        if (q.matcher(strSubstring).find()) {
                            throw c("URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query.", strSubstring);
                        }
                    }
                    Matcher matcher = q.matcher(str);
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    while (matcher.find()) {
                        linkedHashSet.add(matcher.group(1));
                    }
                    this.i = strSubstring2;
                    this.j = linkedHashSet;
                    this.k = strSubstring;
                    this.g = restMethod.value();
                    this.h = restMethod.hasBody();
                } catch (Exception unused) {
                    throw c("Failed to extract String 'value' from @%s annotation.", clsAnnotationType.getSimpleName());
                }
            } else if (clsAnnotationType == Headers.class) {
                String[] strArrValue = ((Headers) annotation).value();
                if (strArrValue.length == 0) {
                    throw c("@Headers annotation is empty.", new Object[0]);
                }
                ArrayList arrayList = new ArrayList();
                for (String str2 : strArrValue) {
                    int iIndexOf2 = str2.indexOf(58);
                    if (iIndexOf2 == -1 || iIndexOf2 == 0 || iIndexOf2 == str2.length() - 1) {
                        throw c("@Headers value must be in the form \"Name: Value\". Found: \"%s\"", str2);
                    }
                    String strSubstring3 = str2.substring(0, iIndexOf2);
                    String strTrim = str2.substring(iIndexOf2 + 1).trim();
                    if (FileTypes.HEADER_CONTENT_TYPE.equalsIgnoreCase(strSubstring3)) {
                        this.m = strTrim;
                    } else {
                        arrayList.add(new Header(strSubstring3, strTrim));
                    }
                }
                this.l = arrayList;
            } else if (clsAnnotationType == Multipart.class) {
                if (this.f != 1) {
                    throw c("Only one encoding annotation is allowed.", new Object[0]);
                }
                this.f = 2;
            } else if (clsAnnotationType == FormUrlEncoded.class) {
                if (this.f != 1) {
                    throw c("Only one encoding annotation is allowed.", new Object[0]);
                }
                this.f = 3;
            } else if (clsAnnotationType != Streaming.class) {
                continue;
            } else {
                if (this.e != Response.class) {
                    throw c("Only methods having %s as data type are allowed to have @%s annotation.", "Response", "Streaming");
                }
                this.n = true;
            }
        }
        if (this.g == null) {
            throw c("HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
        }
        if (this.h) {
            return;
        }
        int i2 = this.f;
        if (i2 == 2) {
            throw c("Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
        }
        if (i2 == 3) {
            throw c("FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
        }
    }

    public final void f() {
        Class<?>[] parameterTypes = this.a.getParameterTypes();
        Annotation[][] parameterAnnotations = this.a.getParameterAnnotations();
        int length = parameterAnnotations.length;
        if (!this.c && !this.d) {
            length--;
        }
        Annotation[] annotationArr = new Annotation[length];
        int i = 0;
        int i2 = 0;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        while (i2 < length) {
            Class<?> cls = parameterTypes[i2];
            Annotation[] annotationArr2 = parameterAnnotations[i2];
            if (annotationArr2 != null) {
                int length2 = annotationArr2.length;
                int i3 = 0;
                while (i3 < length2) {
                    Annotation annotation = annotationArr2[i3];
                    Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
                    if (clsAnnotationType == Path.class) {
                        g(i2, ((Path) annotation).value());
                    } else if (clsAnnotationType == EncodedPath.class) {
                        g(i2, ((EncodedPath) annotation).value());
                    } else {
                        if (clsAnnotationType != Query.class && clsAnnotationType != EncodedQuery.class) {
                            if (clsAnnotationType == QueryMap.class) {
                                if (!Map.class.isAssignableFrom(cls)) {
                                    throw d(i2, "@QueryMap parameter type must be Map.", new Object[i]);
                                }
                            } else if (clsAnnotationType == EncodedQueryMap.class) {
                                if (!Map.class.isAssignableFrom(cls)) {
                                    throw d(i2, "@EncodedQueryMap parameter type must be Map.", new Object[i]);
                                }
                            } else if (clsAnnotationType != retrofit.http.Header.class) {
                                if (clsAnnotationType == Field.class) {
                                    if (this.f != 3) {
                                        throw d(i2, "@Field parameters can only be used with form encoding.", new Object[i]);
                                    }
                                } else if (clsAnnotationType != FieldMap.class) {
                                    if (clsAnnotationType == Part.class) {
                                        if (this.f != 2) {
                                            throw d(i2, "@Part parameters can only be used with multipart encoding.", new Object[0]);
                                        }
                                    } else if (clsAnnotationType == PartMap.class) {
                                        if (this.f != 2) {
                                            throw d(i2, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
                                        }
                                        if (!Map.class.isAssignableFrom(cls)) {
                                            throw d(i2, "@PartMap parameter type must be Map.", new Object[0]);
                                        }
                                    } else if (clsAnnotationType != Body.class) {
                                        continue;
                                    } else {
                                        if (this.f != 1) {
                                            throw d(i2, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
                                        }
                                        if (z) {
                                            throw c("Multiple @Body method annotations found.", new Object[0]);
                                        }
                                        z = true;
                                    }
                                    z3 = true;
                                } else {
                                    if (this.f != 3) {
                                        throw d(i2, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
                                    }
                                    if (!Map.class.isAssignableFrom(cls)) {
                                        throw d(i2, "@FieldMap parameter type must be Map.", new Object[0]);
                                    }
                                }
                                z2 = true;
                            }
                        }
                        i3++;
                        i = 0;
                    }
                    if (annotationArr[i2] != null) {
                        throw d(i2, "Multiple Retrofit annotations found, only one allowed: @%s, @%s.", annotationArr[i2].annotationType().getSimpleName(), clsAnnotationType.getSimpleName());
                    }
                    annotationArr[i2] = annotation;
                    i3++;
                    i = 0;
                }
            }
            if (annotationArr[i2] == null) {
                throw d(i2, "No Retrofit annotation found.", new Object[0]);
            }
            i2++;
            i = 0;
        }
        int i4 = this.f;
        if (i4 == 1 && !this.h && z) {
            throw c("Non-body HTTP method cannot contain @Body or @TypedOutput.", new Object[i]);
        }
        if (i4 == 3 && !z2) {
            throw c("Form-encoded method must contain at least one @Field.", new Object[i]);
        }
        if (i4 == 2 && !z3) {
            throw c("Multipart method must contain at least one @Part.", new Object[i]);
        }
        this.o = annotationArr;
    }

    public final void g(int i, String str) {
        if (!p.matcher(str).matches()) {
            throw d(i, "@Path parameter name must match %s. Found: %s", q.pattern(), str);
        }
        if (!this.j.contains(str)) {
            throw d(i, "URL \"%s\" does not contain \"{%s}\".", this.i, str);
        }
    }
}
