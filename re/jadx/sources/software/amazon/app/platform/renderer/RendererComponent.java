package software.amazon.app.platform.renderer;

import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.KClass;
import software.amazon.app.platform.presenter.BaseModel;

/* JADX INFO: compiled from: RendererComponent.kt */
/* JADX INFO: loaded from: classes21.dex */
public interface RendererComponent {

    /* JADX INFO: compiled from: RendererComponent.kt */
    public interface Parent {
        RendererComponent rendererComponent(RendererFactory rendererFactory);
    }

    Map<KClass<? extends BaseModel>, KClass<? extends Renderer<?>>> getModelToRendererMapping();

    Map<KClass<? extends BaseModel>, Function0<Renderer<?>>> getRenderers();
}
