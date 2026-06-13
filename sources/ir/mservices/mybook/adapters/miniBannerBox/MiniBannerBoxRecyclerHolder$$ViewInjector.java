package ir.mservices.mybook.adapters.miniBannerBox;

import butterknife.ButterKnife;
import carbon.widget.ImageView;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes2.dex */
public class MiniBannerBoxRecyclerHolder$$ViewInjector {
    public static void inject(ButterKnife.Finder finder, MiniBannerBoxRecyclerHolder miniBannerBoxRecyclerHolder, Object obj) {
        miniBannerBoxRecyclerHolder.image = (ImageView) finder.findOptionalView(obj, R.id.miniBannerBoxImageView);
        miniBannerBoxRecyclerHolder.title = (TextView) finder.findOptionalView(obj, R.id.miniBannerBoxImageTitle);
        miniBannerBoxRecyclerHolder.des = (TextView) finder.findOptionalView(obj, R.id.miniBannerBoxImageDes);
    }

    public static void reset(MiniBannerBoxRecyclerHolder miniBannerBoxRecyclerHolder) {
        miniBannerBoxRecyclerHolder.image = null;
        miniBannerBoxRecyclerHolder.title = null;
        miniBannerBoxRecyclerHolder.des = null;
    }
}
