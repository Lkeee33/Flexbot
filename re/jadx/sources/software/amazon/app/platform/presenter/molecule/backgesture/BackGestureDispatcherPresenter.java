package software.amazon.app.platform.presenter.molecule.backgesture;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: compiled from: BackGestureDispatcherPresenter.kt */
/* JADX INFO: loaded from: classes21.dex */
public interface BackGestureDispatcherPresenter {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: BackGestureDispatcherPresenter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lsoftware/amazon/app/platform/presenter/molecule/backgesture/BackGestureDispatcherPresenter$Companion;", "", "<init>", "()V", "presenter-molecule-public.release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }
    }

    @Composable
    void PredictiveBackHandlerPresenter(boolean z2, Function2<? super Flow<BackEventPresenter>, ? super Continuation<? super Unit>, ? extends Object> function2, Composer composer, int i2);

    MutableStateFlow getListenersCount();

    Object onPredictiveBack(BackGestureForwarder$onBack$$inlined$map$1 backGestureForwarder$onBack$$inlined$map$1, Continuation continuation);
}
