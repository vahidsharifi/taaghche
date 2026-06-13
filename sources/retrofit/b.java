package retrofit;

import com.google.android.exoplayer2.util.FileTypes;
import defpackage.lx;
import defpackage.p12;
import defpackage.t6;
import defpackage.ux2;
import defpackage.ze;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import retrofit.RequestInterceptor;
import retrofit.client.Header;
import retrofit.client.Request;
import retrofit.converter.Converter;
import retrofit.http.Body;
import retrofit.http.EncodedPath;
import retrofit.http.EncodedQuery;
import retrofit.http.EncodedQueryMap;
import retrofit.http.Field;
import retrofit.http.FieldMap;
import retrofit.http.Part;
import retrofit.http.PartMap;
import retrofit.http.Path;
import retrofit.http.Query;
import retrofit.http.QueryMap;
import retrofit.mime.FormUrlEncodedTypedOutput;
import retrofit.mime.MultipartTypedOutput;
import retrofit.mime.TypedOutput;
import retrofit.mime.TypedString;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements RequestInterceptor.RequestFacade {
    public final Converter a;
    public final Annotation[] b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final String f;
    public final FormUrlEncodedTypedOutput g;
    public final MultipartTypedOutput h;
    public TypedOutput i;
    public String j;
    public StringBuilder k;
    public List<Header> l;
    public String m;

    public static class a implements TypedOutput {
        public final TypedOutput a;
        public final String b;

        public a(TypedOutput typedOutput, String str) {
            this.a = typedOutput;
            this.b = str;
        }

        @Override // retrofit.mime.TypedOutput
        public final String fileName() {
            return this.a.fileName();
        }

        @Override // retrofit.mime.TypedOutput
        public final long length() {
            return this.a.length();
        }

        @Override // retrofit.mime.TypedOutput
        public final String mimeType() {
            return this.b;
        }

        @Override // retrofit.mime.TypedOutput
        public final void writeTo(OutputStream outputStream) {
            this.a.writeTo(outputStream);
        }
    }

    public b(String str, ux2 ux2Var, Converter converter) {
        this.f = str;
        this.a = converter;
        this.b = ux2Var.o;
        this.c = ux2Var.g;
        this.d = ux2Var.c;
        this.e = ux2Var.d;
        if (ux2Var.l != null) {
            this.l = new ArrayList(ux2Var.l);
        }
        this.m = ux2Var.m;
        this.j = ux2Var.i;
        String str2 = ux2Var.k;
        if (str2 != null) {
            StringBuilder sb = new StringBuilder();
            sb.append('?');
            sb.append(str2);
            this.k = sb;
        }
        int iB = t6.b(ux2Var.f);
        if (iB == 0) {
            this.g = null;
            this.h = null;
            return;
        }
        if (iB == 1) {
            this.g = null;
            MultipartTypedOutput multipartTypedOutput = new MultipartTypedOutput();
            this.h = multipartTypedOutput;
            this.i = multipartTypedOutput;
            return;
        }
        if (iB != 2) {
            StringBuilder sbA = p12.a("Unknown request type: ");
            sbA.append(lx.b(ux2Var.f));
            throw new IllegalArgumentException(sbA.toString());
        }
        FormUrlEncodedTypedOutput formUrlEncodedTypedOutput = new FormUrlEncodedTypedOutput();
        this.g = formUrlEncodedTypedOutput;
        this.h = null;
        this.i = formUrlEncodedTypedOutput;
    }

    public final void a(String str, String str2, boolean z) {
        if (str == null) {
            throw new IllegalArgumentException("Path replacement name must not be null.");
        }
        if (str2 == null) {
            throw new IllegalArgumentException(ze.d("Path replacement \"", str, "\" value must not be null."));
        }
        try {
            if (z) {
                String strReplace = URLEncoder.encode(str2, "UTF-8").replace("+", "%20");
                this.j = this.j.replace("{" + str + "}", strReplace);
            } else {
                this.j = this.j.replace("{" + str + "}", str2);
            }
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("Unable to convert path parameter \"" + str + "\" value to UTF-8:" + str2, e);
        }
    }

    @Override // retrofit.RequestInterceptor.RequestFacade
    public final void addEncodedPathParam(String str, String str2) {
        a(str, str2, false);
    }

    @Override // retrofit.RequestInterceptor.RequestFacade
    public final void addEncodedQueryParam(String str, String str2) {
        c(str, str2, false, false);
    }

    @Override // retrofit.RequestInterceptor.RequestFacade
    public final void addHeader(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("Header name must not be null.");
        }
        if (FileTypes.HEADER_CONTENT_TYPE.equalsIgnoreCase(str)) {
            this.m = str2;
            return;
        }
        List arrayList = this.l;
        if (arrayList == null) {
            arrayList = new ArrayList(2);
            this.l = arrayList;
        }
        arrayList.add(new Header(str, str2));
    }

    @Override // retrofit.RequestInterceptor.RequestFacade
    public final void addPathParam(String str, String str2) {
        a(str, str2, true);
    }

    @Override // retrofit.RequestInterceptor.RequestFacade
    public final void addQueryParam(String str, String str2) {
        c(str, str2, false, true);
    }

    public final void b(String str, Object obj, boolean z, boolean z2) {
        if (obj instanceof Iterable) {
            for (Object obj2 : (Iterable) obj) {
                if (obj2 != null) {
                    c(str, obj2.toString(), z, z2);
                }
            }
            return;
        }
        if (!obj.getClass().isArray()) {
            c(str, obj.toString(), z, z2);
            return;
        }
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            Object obj3 = Array.get(obj, i);
            if (obj3 != null) {
                c(str, obj3.toString(), z, z2);
            }
        }
    }

    public final void c(String str, String str2, boolean z, boolean z2) {
        if (str == null) {
            throw new IllegalArgumentException("Query param name must not be null.");
        }
        if (str2 == null) {
            throw new IllegalArgumentException(ze.d("Query param \"", str, "\" value must not be null."));
        }
        try {
            StringBuilder sb = this.k;
            if (sb == null) {
                sb = new StringBuilder();
                this.k = sb;
            }
            sb.append(sb.length() > 0 ? '&' : '?');
            if (z) {
                str = URLEncoder.encode(str, "UTF-8");
            }
            if (z2) {
                str2 = URLEncoder.encode(str2, "UTF-8");
            }
            sb.append(str);
            sb.append('=');
            sb.append(str2);
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("Unable to convert query parameter \"" + str + "\" value to UTF-8: " + str2, e);
        }
    }

    public final void d(int i, Map<?, ?> map, boolean z, boolean z2) {
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            Object key = entry.getKey();
            if (key == null) {
                StringBuilder sbA = p12.a("Parameter #");
                sbA.append(i + 1);
                sbA.append(" query map contained null key.");
                throw new IllegalArgumentException(sbA.toString());
            }
            Object value = entry.getValue();
            if (value != null) {
                c(key.toString(), value.toString(), z, z2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.ArrayList, java.util.List<retrofit.client.Header>] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    public final Request e() {
        MultipartTypedOutput multipartTypedOutput = this.h;
        if (multipartTypedOutput != null && multipartTypedOutput.getPartCount() == 0) {
            throw new IllegalStateException("Multipart requests must contain at least one part.");
        }
        String str = this.f;
        StringBuilder sb = new StringBuilder(str);
        if (str.endsWith("/")) {
            sb.deleteCharAt(sb.length() - 1);
        }
        sb.append(this.j);
        StringBuilder sb2 = this.k;
        if (sb2 != null) {
            sb.append((CharSequence) sb2);
        }
        TypedOutput aVar = this.i;
        ?? r2 = this.l;
        String str2 = this.m;
        ?? SingletonList = r2;
        if (str2 != null) {
            if (aVar != null) {
                aVar = new a(aVar, str2);
                SingletonList = r2;
            } else {
                Header header = new Header(FileTypes.HEADER_CONTENT_TYPE, str2);
                if (r2 == 0) {
                    SingletonList = Collections.singletonList(header);
                } else {
                    r2.add(header);
                    SingletonList = r2;
                }
            }
        }
        return new Request(this.c, sb.toString(), SingletonList, aVar);
    }

    public final void f(Object[] objArr) {
        if (objArr == null) {
            return;
        }
        int length = objArr.length;
        if (!this.d && !this.e) {
            length--;
        }
        for (int i = 0; i < length; i++) {
            Object obj = objArr[i];
            Annotation annotation = this.b[i];
            Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
            if (clsAnnotationType == Path.class) {
                Path path = (Path) annotation;
                String strValue = path.value();
                if (obj == null) {
                    throw new IllegalArgumentException(ze.d("Path parameter \"", strValue, "\" value must not be null."));
                }
                a(strValue, obj.toString(), path.encode());
            } else if (clsAnnotationType == EncodedPath.class) {
                String strValue2 = ((EncodedPath) annotation).value();
                if (obj == null) {
                    throw new IllegalArgumentException(ze.d("Path parameter \"", strValue2, "\" value must not be null."));
                }
                a(strValue2, obj.toString(), false);
            } else if (clsAnnotationType == Query.class) {
                if (obj != null) {
                    Query query = (Query) annotation;
                    b(query.value(), obj, query.encodeName(), query.encodeValue());
                }
            } else if (clsAnnotationType == EncodedQuery.class) {
                if (obj != null) {
                    b(((EncodedQuery) annotation).value(), obj, false, false);
                }
            } else if (clsAnnotationType == QueryMap.class) {
                if (obj != null) {
                    QueryMap queryMap = (QueryMap) annotation;
                    d(i, (Map) obj, queryMap.encodeNames(), queryMap.encodeValues());
                }
            } else if (clsAnnotationType == EncodedQueryMap.class) {
                if (obj != null) {
                    d(i, (Map) obj, false, false);
                }
            } else if (clsAnnotationType == retrofit.http.Header.class) {
                if (obj != null) {
                    String strValue3 = ((retrofit.http.Header) annotation).value();
                    if (obj instanceof Iterable) {
                        for (Object obj2 : (Iterable) obj) {
                            if (obj2 != null) {
                                addHeader(strValue3, obj2.toString());
                            }
                        }
                    } else if (obj.getClass().isArray()) {
                        int length2 = Array.getLength(obj);
                        for (int i2 = 0; i2 < length2; i2++) {
                            Object obj3 = Array.get(obj, i2);
                            if (obj3 != null) {
                                addHeader(strValue3, obj3.toString());
                            }
                        }
                    } else {
                        addHeader(strValue3, obj.toString());
                    }
                }
            } else if (clsAnnotationType == Field.class) {
                if (obj != null) {
                    Field field = (Field) annotation;
                    String strValue4 = field.value();
                    boolean zEncodeName = field.encodeName();
                    boolean zEncodeValue = field.encodeValue();
                    if (obj instanceof Iterable) {
                        for (Object obj4 : (Iterable) obj) {
                            if (obj4 != null) {
                                this.g.addField(strValue4, zEncodeName, obj4.toString(), zEncodeValue);
                            }
                        }
                    } else if (obj.getClass().isArray()) {
                        int length3 = Array.getLength(obj);
                        for (int i3 = 0; i3 < length3; i3++) {
                            Object obj5 = Array.get(obj, i3);
                            if (obj5 != null) {
                                this.g.addField(strValue4, zEncodeName, obj5.toString(), zEncodeValue);
                            }
                        }
                    } else {
                        this.g.addField(strValue4, zEncodeName, obj.toString(), zEncodeValue);
                    }
                }
            } else if (clsAnnotationType == FieldMap.class) {
                if (obj != null) {
                    FieldMap fieldMap = (FieldMap) annotation;
                    boolean zEncodeNames = fieldMap.encodeNames();
                    boolean zEncodeValues = fieldMap.encodeValues();
                    for (Map.Entry entry : ((Map) obj).entrySet()) {
                        Object key = entry.getKey();
                        if (key == null) {
                            StringBuilder sbA = p12.a("Parameter #");
                            sbA.append(i + 1);
                            sbA.append(" field map contained null key.");
                            throw new IllegalArgumentException(sbA.toString());
                        }
                        Object value = entry.getValue();
                        if (value != null) {
                            this.g.addField(key.toString(), zEncodeNames, value.toString(), zEncodeValues);
                        }
                    }
                } else {
                    continue;
                }
            } else if (clsAnnotationType == Part.class) {
                if (obj != null) {
                    Part part = (Part) annotation;
                    String strValue5 = part.value();
                    String strEncoding = part.encoding();
                    if (obj instanceof TypedOutput) {
                        this.h.addPart(strValue5, strEncoding, (TypedOutput) obj);
                    } else if (obj instanceof String) {
                        this.h.addPart(strValue5, strEncoding, new TypedString((String) obj));
                    } else {
                        this.h.addPart(strValue5, strEncoding, this.a.toBody(obj));
                    }
                }
            } else if (clsAnnotationType != PartMap.class) {
                if (clsAnnotationType != Body.class) {
                    StringBuilder sbA2 = p12.a("Unknown annotation: ");
                    sbA2.append(clsAnnotationType.getCanonicalName());
                    throw new IllegalArgumentException(sbA2.toString());
                }
                if (obj == null) {
                    throw new IllegalArgumentException("Body parameter value must not be null.");
                }
                if (obj instanceof TypedOutput) {
                    this.i = (TypedOutput) obj;
                } else {
                    this.i = this.a.toBody(obj);
                }
            } else if (obj != null) {
                String strEncoding2 = ((PartMap) annotation).encoding();
                for (Map.Entry entry2 : ((Map) obj).entrySet()) {
                    Object key2 = entry2.getKey();
                    if (key2 == null) {
                        StringBuilder sbA3 = p12.a("Parameter #");
                        sbA3.append(i + 1);
                        sbA3.append(" part map contained null key.");
                        throw new IllegalArgumentException(sbA3.toString());
                    }
                    String string = key2.toString();
                    Object value2 = entry2.getValue();
                    if (value2 != null) {
                        if (value2 instanceof TypedOutput) {
                            this.h.addPart(string, strEncoding2, (TypedOutput) value2);
                        } else if (value2 instanceof String) {
                            this.h.addPart(string, strEncoding2, new TypedString((String) value2));
                        } else {
                            this.h.addPart(string, strEncoding2, this.a.toBody(value2));
                        }
                    }
                }
            } else {
                continue;
            }
        }
    }
}
