package software.amazon.app.platform.presenter.molecule;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import software.amazon.app.platform.presenter.BaseModel;

/* JADX INFO: compiled from: MoleculePresenter.kt */
/* JADX INFO: loaded from: classes21.dex */
public interface MoleculePresenter<InputT, ModelT extends BaseModel> {
    @Composable
    ModelT present(InputT inputt, Composer composer, int i2);
}
