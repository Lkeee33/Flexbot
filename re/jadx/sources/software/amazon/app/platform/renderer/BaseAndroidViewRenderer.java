package software.amazon.app.platform.renderer;

import android.app.Activity;
import android.view.ViewGroup;
import software.amazon.app.platform.presenter.BaseModel;

/* JADX INFO: compiled from: BaseAndroidViewRenderer.kt */
/* JADX INFO: loaded from: classes21.dex */
public interface BaseAndroidViewRenderer<ModelT extends BaseModel> extends Renderer<ModelT> {
    void init(Activity activity, ViewGroup viewGroup);
}
