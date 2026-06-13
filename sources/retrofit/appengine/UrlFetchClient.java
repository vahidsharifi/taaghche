package retrofit.appengine;

import com.google.android.exoplayer2.util.FileTypes;
import com.google.appengine.api.urlfetch.HTTPHeader;
import com.google.appengine.api.urlfetch.HTTPMethod;
import com.google.appengine.api.urlfetch.HTTPRequest;
import com.google.appengine.api.urlfetch.HTTPResponse;
import com.google.appengine.api.urlfetch.URLFetchService;
import com.google.appengine.api.urlfetch.URLFetchServiceFactory;
import com.google.firebase.crashlytics.internal.report.network.DefaultCreateReportSpiCall;
import com.google.firebase.perf.FirebasePerformance;
import defpackage.th3;
import java.io.ByteArrayOutputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import retrofit.client.Client;
import retrofit.client.Header;
import retrofit.client.Request;
import retrofit.client.Response;
import retrofit.mime.TypedByteArray;
import retrofit.mime.TypedOutput;

/* JADX INFO: loaded from: classes3.dex */
public class UrlFetchClient implements Client {
    private final URLFetchService urlFetchService;

    public UrlFetchClient() {
        this(URLFetchServiceFactory.getURLFetchService());
    }

    public static HTTPRequest createRequest(Request request) {
        HTTPRequest hTTPRequest = new HTTPRequest(new URL(request.getUrl()), getHttpMethod(request.getMethod()));
        for (Header header : request.getHeaders()) {
            hTTPRequest.addHeader(new HTTPHeader(header.getName(), header.getValue()));
        }
        TypedOutput body = request.getBody();
        if (body != null) {
            String strMimeType = body.mimeType();
            if (strMimeType != null) {
                hTTPRequest.addHeader(new HTTPHeader(FileTypes.HEADER_CONTENT_TYPE, strMimeType));
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            body.writeTo(byteArrayOutputStream);
            hTTPRequest.setPayload(byteArrayOutputStream.toByteArray());
        }
        return hTTPRequest;
    }

    private static HTTPMethod getHttpMethod(String str) {
        if ("GET".equals(str)) {
            return HTTPMethod.GET;
        }
        if ("POST".equals(str)) {
            return HTTPMethod.POST;
        }
        if (FirebasePerformance.HttpMethod.PATCH.equals(str)) {
            return HTTPMethod.PATCH;
        }
        if (FirebasePerformance.HttpMethod.PUT.equals(str)) {
            return HTTPMethod.PUT;
        }
        if (FirebasePerformance.HttpMethod.DELETE.equals(str)) {
            return HTTPMethod.DELETE;
        }
        if (FirebasePerformance.HttpMethod.HEAD.equals(str)) {
            return HTTPMethod.HEAD;
        }
        throw new IllegalStateException(th3.a("Illegal HTTP method: ", str));
    }

    public static Response parseResponse(HTTPResponse hTTPResponse, HTTPRequest hTTPRequest) {
        URL finalUrl = hTTPResponse.getFinalUrl();
        if (finalUrl == null) {
            finalUrl = hTTPRequest.getURL();
        }
        String string = finalUrl.toString();
        int responseCode = hTTPResponse.getResponseCode();
        List<HTTPHeader> headers = hTTPResponse.getHeaders();
        ArrayList arrayList = new ArrayList(headers.size());
        String str = DefaultCreateReportSpiCall.FILE_CONTENT_TYPE;
        for (HTTPHeader hTTPHeader : headers) {
            String name = hTTPHeader.getName();
            String value = hTTPHeader.getValue();
            if (FileTypes.HEADER_CONTENT_TYPE.equalsIgnoreCase(name)) {
                str = value;
            }
            arrayList.add(new Header(name, value));
        }
        byte[] content = hTTPResponse.getContent();
        return new Response(string, responseCode, "", arrayList, content != null ? new TypedByteArray(str, content) : null);
    }

    @Override // retrofit.client.Client
    public Response execute(Request request) {
        HTTPRequest hTTPRequestCreateRequest = createRequest(request);
        return parseResponse(execute(this.urlFetchService, hTTPRequestCreateRequest), hTTPRequestCreateRequest);
    }

    public UrlFetchClient(URLFetchService uRLFetchService) {
        this.urlFetchService = uRLFetchService;
    }

    public HTTPResponse execute(URLFetchService uRLFetchService, HTTPRequest hTTPRequest) {
        return uRLFetchService.fetch(hTTPRequest);
    }
}
