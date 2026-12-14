package software.amazon.app.platform.presenter;

import kotlinx.coroutines.flow.StateFlow;
import software.amazon.app.platform.presenter.BaseModel;

/* JADX INFO: compiled from: Presenter.kt */
/* JADX INFO: loaded from: classes21.dex */
public interface Presenter<ModelT extends BaseModel> {
    StateFlow<ModelT> getModel();
}
