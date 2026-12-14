package com.amazon.lastmile.mobile.tasks.presenter;

import com.amazon.lastmile.mobile.tasks.TaskPresenter;
import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import software.amazon.app.platform.presenter.BaseModel;
import software.amazon.app.platform.presenter.molecule.MoleculePresenter;

/* JADX INFO: compiled from: MoleculePresenter.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001JP\u0010\u0002\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\b\b\u0000\u0010\u0004*\u00020\u0001\"\b\b\u0001\u0010\u0005*\u00020\u00062\u0018\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\t0\b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u00020\f0\u000bH&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/tasks/presenter/MoleculeTaskPresenterFactory;", "", "createTaskPresenter", "Lcom/amazon/lastmile/mobile/tasks/TaskPresenter;", "InputT", "ModelT", "Lsoftware/amazon/app/platform/presenter/BaseModel;", "factory", "Lkotlin/Function0;", "Lsoftware/amazon/app/platform/presenter/molecule/MoleculePresenter;", ViewProps.TRANSFORM, "Lkotlin/Function1;", "Lcom/amazon/lastmile/mobile/tasks/TaskPresenter$Model;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MoleculeTaskPresenterFactory {
    <InputT, ModelT extends BaseModel> TaskPresenter<InputT> createTaskPresenter(Function0<? extends MoleculePresenter<InputT, ModelT>> factory, Function1<? super ModelT, ? extends TaskPresenter.Model> transform);
}
