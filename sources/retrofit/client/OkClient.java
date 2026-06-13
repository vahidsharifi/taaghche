package retrofit.client;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.audio.SilenceSkippingAudioProcessor;
import com.squareup.okhttp.Headers;
import com.squareup.okhttp.MediaType;
import com.squareup.okhttp.OkHttpClient;
import com.squareup.okhttp.Request;
import com.squareup.okhttp.RequestBody;
import com.squareup.okhttp.ResponseBody;
import defpackage.is;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import retrofit.mime.TypedInput;
import retrofit.mime.TypedOutput;

/* JADX INFO: loaded from: classes3.dex */
public class OkClient implements Client {
    private final OkHttpClient client;

    public static class a extends RequestBody {
        public final /* synthetic */ MediaType a;
        public final /* synthetic */ TypedOutput b;

        public a(MediaType mediaType, TypedOutput typedOutput) {
            this.a = mediaType;
            this.b = typedOutput;
        }

        @Override // com.squareup.okhttp.RequestBody
        public final long contentLength() {
            return this.b.length();
        }

        @Override // com.squareup.okhttp.RequestBody
        public final MediaType contentType() {
            return this.a;
        }

        @Override // com.squareup.okhttp.RequestBody
        public final void writeTo(is isVar) {
            this.b.writeTo(isVar.T());
        }
    }

    public static class b implements TypedInput {
        public final /* synthetic */ ResponseBody a;

        public b(ResponseBody responseBody) {
            this.a = responseBody;
        }

        @Override // retrofit.mime.TypedInput
        public final InputStream in() {
            return this.a.byteStream();
        }

        @Override // retrofit.mime.TypedInput
        public final long length() {
            return this.a.contentLength();
        }

        @Override // retrofit.mime.TypedInput
        public final String mimeType() {
            MediaType mediaTypeContentType = this.a.contentType();
            if (mediaTypeContentType == null) {
                return null;
            }
            return mediaTypeContentType.toString();
        }
    }

    public OkClient() {
        this(generateDefaultOkHttp());
    }

    private static List<Header> createHeaders(Headers headers) {
        int size = headers.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList.add(new Header(headers.name(i), headers.value(i)));
        }
        return arrayList;
    }

    public static com.squareup.okhttp.Request createRequest(Request request) {
        Request.Builder builderMethod = new Request.Builder().url(request.getUrl()).method(request.getMethod(), createRequestBody(request.getBody()));
        List<Header> headers = request.getHeaders();
        int size = headers.size();
        for (int i = 0; i < size; i++) {
            Header header = headers.get(i);
            String value = header.getValue();
            if (value == null) {
                value = "";
            }
            builderMethod.addHeader(header.getName(), value);
        }
        return builderMethod.build();
    }

    private static RequestBody createRequestBody(TypedOutput typedOutput) {
        if (typedOutput == null) {
            return null;
        }
        return new a(MediaType.parse(typedOutput.mimeType()), typedOutput);
    }

    private static TypedInput createResponseBody(ResponseBody responseBody) {
        if (responseBody.contentLength() == 0) {
            return null;
        }
        return new b(responseBody);
    }

    private static OkHttpClient generateDefaultOkHttp() {
        OkHttpClient okHttpClient = new OkHttpClient();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        okHttpClient.setConnectTimeout(C.DEFAULT_SEEK_FORWARD_INCREMENT_MS, timeUnit);
        okHttpClient.setReadTimeout(SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US, timeUnit);
        return okHttpClient;
    }

    public static Response parseResponse(com.squareup.okhttp.Response response) {
        return new Response(response.request().urlString(), response.code(), response.message(), createHeaders(response.headers()), createResponseBody(response.body()));
    }

    @Override // retrofit.client.Client
    public Response execute(Request request) {
        return parseResponse(this.client.newCall(createRequest(request)).execute());
    }

    public OkClient(OkHttpClient okHttpClient) {
        if (okHttpClient == null) {
            throw new NullPointerException("client == null");
        }
        this.client = okHttpClient;
    }
}
