package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zc {
    public static final int DEFAULT_BORDER_WIDTH = 3;
    public String borderColor;
    public int borderWidth;
    public a center;
    public String description;
    public String errorMessage;
    public String fillColor;
    public int id;
    public String markerImageUrl;
    public List<a> points;
    public float radius;
    public String title;

    public static class a {
        public String lat;
        public String lng;

        public a(String str, String str2) {
            this.lat = str;
            this.lng = str2;
        }

        public double lat() {
            return Double.valueOf(this.lat).doubleValue();
        }

        public double lng() {
            return Double.valueOf(this.lng).doubleValue();
        }
    }
}
