package software.amazon.app.platform.renderer;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import software.amazon.app.platform.presenter.BaseModel;

/* JADX INFO: compiled from: BaseComposeRenderer.kt */
/* JADX INFO: loaded from: classes21.dex */
public interface BaseComposeRenderer<ModelT extends BaseModel> {
    @Composable
    void renderCompose(ModelT modelt, Composer composer, int i2);
}
