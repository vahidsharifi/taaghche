package retrofit.mime;

import defpackage.p12;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public final class MultipartTypedOutput implements TypedOutput {
    public static final String DEFAULT_TRANSFER_ENCODING = "binary";
    private final String boundary;
    private final byte[] footer;
    private long length;
    private final List<a> mimeParts;

    public static final class a {
        public final TypedOutput a;
        public final String b;
        public final String c;
        public final boolean d;
        public final String e;
        public byte[] f;
        public byte[] g;
        public boolean h;

        public a(String str, String str2, TypedOutput typedOutput, String str3, boolean z) {
            this.b = str;
            this.c = str2;
            this.a = typedOutput;
            this.d = z;
            this.e = str3;
        }

        public final void a() {
            if (this.h) {
                return;
            }
            this.f = MultipartTypedOutput.buildBoundary(this.e, this.d, false);
            this.g = MultipartTypedOutput.buildHeader(this.b, this.c, this.a);
            this.h = true;
        }
    }

    public MultipartTypedOutput() {
        this(UUID.randomUUID().toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] buildBoundary(String str, boolean z, boolean z2) {
        try {
            StringBuilder sb = new StringBuilder(str.length() + 8);
            if (!z) {
                sb.append("\r\n");
            }
            sb.append("--");
            sb.append(str);
            if (z2) {
                sb.append("--");
            }
            sb.append("\r\n");
            return sb.toString().getBytes("UTF-8");
        } catch (IOException e) {
            throw new RuntimeException("Unable to write multipart boundary", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] buildHeader(String str, String str2, TypedOutput typedOutput) {
        try {
            StringBuilder sb = new StringBuilder(128);
            sb.append("Content-Disposition: form-data; name=\"");
            sb.append(str);
            String strFileName = typedOutput.fileName();
            if (strFileName != null) {
                sb.append("\"; filename=\"");
                sb.append(strFileName);
            }
            sb.append("\"\r\nContent-Type: ");
            sb.append(typedOutput.mimeType());
            long length = typedOutput.length();
            if (length != -1) {
                sb.append("\r\nContent-Length: ");
                sb.append(length);
            }
            sb.append("\r\nContent-Transfer-Encoding: ");
            sb.append(str2);
            sb.append("\r\n\r\n");
            return sb.toString().getBytes("UTF-8");
        } catch (IOException e) {
            throw new RuntimeException("Unable to write multipart header", e);
        }
    }

    public void addPart(String str, TypedOutput typedOutput) {
        addPart(str, DEFAULT_TRANSFER_ENCODING, typedOutput);
    }

    @Override // retrofit.mime.TypedOutput
    public String fileName() {
        return null;
    }

    public int getPartCount() {
        return this.mimeParts.size();
    }

    public List<byte[]> getParts() throws IOException {
        ArrayList arrayList = new ArrayList(this.mimeParts.size());
        for (a aVar : this.mimeParts) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            aVar.a();
            byteArrayOutputStream.write(aVar.f);
            byteArrayOutputStream.write(aVar.g);
            aVar.a.writeTo(byteArrayOutputStream);
            arrayList.add(byteArrayOutputStream.toByteArray());
        }
        return arrayList;
    }

    @Override // retrofit.mime.TypedOutput
    public long length() {
        return this.length;
    }

    @Override // retrofit.mime.TypedOutput
    public String mimeType() {
        StringBuilder sbA = p12.a("multipart/form-data; boundary=");
        sbA.append(this.boundary);
        return sbA.toString();
    }

    @Override // retrofit.mime.TypedOutput
    public void writeTo(OutputStream outputStream) throws IOException {
        for (a aVar : this.mimeParts) {
            aVar.a();
            outputStream.write(aVar.f);
            outputStream.write(aVar.g);
            aVar.a.writeTo(outputStream);
        }
        outputStream.write(this.footer);
    }

    public MultipartTypedOutput(String str) {
        this.mimeParts = new LinkedList();
        this.boundary = str;
        this.footer = buildBoundary(str, false, true);
        this.length = r3.length;
    }

    public void addPart(String str, String str2, TypedOutput typedOutput) {
        if (str == null) {
            throw new NullPointerException("Part name must not be null.");
        }
        if (str2 == null) {
            throw new NullPointerException("Transfer encoding must not be null.");
        }
        if (typedOutput == null) {
            throw new NullPointerException("Part body must not be null.");
        }
        a aVar = new a(str, str2, typedOutput, this.boundary, this.mimeParts.isEmpty());
        this.mimeParts.add(aVar);
        aVar.a();
        long length = typedOutput.length() > -1 ? typedOutput.length() + ((long) aVar.f.length) + ((long) aVar.g.length) : -1L;
        if (length == -1) {
            this.length = -1L;
            return;
        }
        long j = this.length;
        if (j != -1) {
            this.length = j + length;
        }
    }
}
