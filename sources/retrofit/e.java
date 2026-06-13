package retrofit;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Executor;
import retrofit.client.Response;
import retrofit.mime.TypedByteArray;
import retrofit.mime.TypedInput;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    public static class a implements Executor {
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            runnable.run();
        }
    }

    public static Response a(Response response) {
        TypedInput body = response.getBody();
        if (body == null || (body instanceof TypedByteArray)) {
            return response;
        }
        String strMimeType = body.mimeType();
        InputStream inputStreamIn = body.in();
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            if (inputStreamIn != null) {
                byte[] bArr = new byte[4096];
                while (true) {
                    int i = inputStreamIn.read(bArr);
                    if (i == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                }
            }
            Response responseB = b(response, new TypedByteArray(strMimeType, byteArrayOutputStream.toByteArray()));
            if (inputStreamIn != null) {
                try {
                    inputStreamIn.close();
                } catch (IOException unused) {
                }
            }
            return responseB;
        } catch (Throwable th) {
            if (inputStreamIn != null) {
                try {
                    inputStreamIn.close();
                } catch (IOException unused2) {
                }
            }
            throw th;
        }
    }

    public static Response b(Response response, TypedInput typedInput) {
        return new Response(response.getUrl(), response.getStatus(), response.getReason(), response.getHeaders(), typedInput);
    }
}
