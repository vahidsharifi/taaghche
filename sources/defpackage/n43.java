package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class n43 {
    public static final String AUDIO_BOOK_TYPE = "AudioBook";
    public static final String AUTHOR_TYPE = "Author";
    public static final String BOOK_TYPE = "Book";
    public static final String CATEGORY_TYPE = "Category";
    public static final String LABEL_TYPE = "Label";
    public static final int NO_DATA_ID = -2;
    public static final int PENDING_DATA_ID = -1;
    public static final String PUBLISHER_TYPE = "Publisher";
    public a data;
    public boolean selected;
    public volatile String term;
    public String value;

    public n43(a aVar, String str) {
        this.data = aVar;
        this.value = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || n43.class != obj.getClass()) {
            return false;
        }
        n43 n43Var = (n43) obj;
        return this.selected == n43Var.selected && this.data == n43Var.data && this.value.equals(n43Var.value);
    }

    public boolean isBookSupported() {
        return this.data.type.equalsIgnoreCase(BOOK_TYPE) || this.data.type.equalsIgnoreCase(AUDIO_BOOK_TYPE);
    }

    public boolean isSupportedType() {
        return this.data.type.equalsIgnoreCase(AUTHOR_TYPE) || this.data.type.equalsIgnoreCase(PUBLISHER_TYPE) || this.data.type.equalsIgnoreCase(BOOK_TYPE) || this.data.type.equalsIgnoreCase(LABEL_TYPE) || this.data.type.equalsIgnoreCase(CATEGORY_TYPE) || this.data.type.equalsIgnoreCase(AUDIO_BOOK_TYPE);
    }

    public static class a {
        public String category;
        public tw1 icon;
        public int id;
        public String refId;
        public double score;
        public int subscription;
        public String type;

        public a(int i, String str, String str2, double d) {
            this.id = i;
            this.category = str;
            this.type = str2;
            this.score = d;
        }

        public boolean equals(Object obj) {
            return this == obj;
        }

        public a(int i, String str, String str2, double d, int i2) {
            this.id = i;
            this.category = str;
            this.type = str2;
            this.score = d;
            this.subscription = i2;
        }
    }
}
