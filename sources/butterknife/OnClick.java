package butterknife;

import butterknife.internal.ButterKnifeProcessor;
import butterknife.internal.ListenerClass;
import butterknife.internal.ListenerMethod;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.METHOD})
@Retention(RetentionPolicy.CLASS)
@ListenerClass(method = {@ListenerMethod(name = "onClick", parameters = {ButterKnifeProcessor.VIEW_TYPE})}, setter = "setOnClickListener", targetType = ButterKnifeProcessor.VIEW_TYPE, type = "android.view.View.OnClickListener")
public @interface OnClick {
    int[] value();
}
