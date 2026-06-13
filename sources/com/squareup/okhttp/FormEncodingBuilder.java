package com.squareup.okhttp;

import androidx.browser.trusted.sharing.ShareTarget;
import defpackage.fs;

/* JADX INFO: loaded from: classes2.dex */
public final class FormEncodingBuilder {
    private static final MediaType CONTENT_TYPE = MediaType.parse(ShareTarget.ENCODING_TYPE_URL_ENCODED);
    private final fs content = new fs();

    public FormEncodingBuilder add(String str, String str2) {
        fs fsVar = this.content;
        if (fsVar.b > 0) {
            fsVar.o0(38);
        }
        HttpUrl.canonicalize(this.content, str, 0, str.length(), HttpUrl.QUERY_COMPONENT_ENCODE_SET, false, true);
        this.content.o0(61);
        HttpUrl.canonicalize(this.content, str2, 0, str2.length(), HttpUrl.QUERY_COMPONENT_ENCODE_SET, false, true);
        return this;
    }

    public FormEncodingBuilder addEncoded(String str, String str2) {
        fs fsVar = this.content;
        if (fsVar.b > 0) {
            fsVar.o0(38);
        }
        HttpUrl.canonicalize(this.content, str, 0, str.length(), HttpUrl.QUERY_COMPONENT_ENCODE_SET, true, true);
        this.content.o0(61);
        HttpUrl.canonicalize(this.content, str2, 0, str2.length(), HttpUrl.QUERY_COMPONENT_ENCODE_SET, true, true);
        return this;
    }

    public RequestBody build() {
        fs fsVar = this.content;
        if (fsVar.b != 0) {
            return RequestBody.create(CONTENT_TYPE, fsVar.j0());
        }
        throw new IllegalStateException("Form encoded body must have at least one part.");
    }
}
