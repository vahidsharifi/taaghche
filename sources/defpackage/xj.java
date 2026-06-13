package defpackage;

import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.paging.PagingConfig;
import androidx.paging.PagingData;
import androidx.paging.PagingSource;
import com.google.android.exoplayer2.util.MimeTypes;

/* JADX INFO: loaded from: classes2.dex */
public abstract class xj<Item> extends sk {
    public final fi3 c;
    public final fi3 d;
    public final fi3 e;
    public MutableLiveData<Integer> f;
    public MutableLiveData<String> g;

    public static final class a extends fp1 implements w31<PagingConfig> {
        public final /* synthetic */ xj<Item> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(xj<Item> xjVar) {
            super(0);
            this.a = xjVar;
        }

        @Override // defpackage.w31
        public final PagingConfig invoke() {
            return this.a.a();
        }
    }

    public static final class b extends fp1 implements w31<LiveData<PagingData<Item>>> {
        public final /* synthetic */ xj<Item> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(xj<Item> xjVar) {
            super(0);
            this.a = xjVar;
        }

        @Override // defpackage.w31
        public final Object invoke() {
            return this.a.b();
        }
    }

    public static final class c extends fp1 implements w31<w31<? extends PagingSource<String, Item>>> {
        public final /* synthetic */ xj<Item> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(xj<Item> xjVar) {
            super(0);
            this.a = xjVar;
        }

        @Override // defpackage.w31
        public final Object invoke() {
            return this.a.c();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xj(Application application) {
        super(application);
        kb.f(application, MimeTypes.BASE_TYPE_APPLICATION);
        this.c = (fi3) t81.o(new a(this));
        this.d = (fi3) t81.o(new c(this));
        this.e = (fi3) t81.o(new b(this));
        this.f = new MutableLiveData<>();
        this.g = new MutableLiveData<>();
        new MutableLiveData();
    }

    public abstract PagingConfig a();

    public abstract LiveData<PagingData<Item>> b();

    public abstract w31<PagingSource<String, Item>> c();
}
