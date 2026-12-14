package software.amazon.app.platform.renderer;

import kotlin.reflect.KClass;
import software.amazon.app.platform.presenter.BaseModel;

/* JADX INFO: compiled from: RendererFactory.kt */
/* JADX INFO: loaded from: classes21.dex */
public interface RendererFactory {
    static /* synthetic */ Renderer getRenderer$default(RendererFactory rendererFactory, KClass kClass, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getRenderer");
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        return rendererFactory.getRenderer(i2, kClass);
    }

    <T extends BaseModel> Renderer<T> createRenderer(KClass<? extends T> kClass);

    Renderer getRenderer(int i2, KClass kClass);
}
