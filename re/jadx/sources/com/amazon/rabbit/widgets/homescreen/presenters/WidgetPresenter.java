package com.amazon.rabbit.widgets.homescreen.presenters;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import com.amazon.rabbit.widgets.homescreen.models.WidgetModel;
import kotlin.Metadata;
import kotlin.Unit;
import software.amazon.app.platform.presenter.BaseModel;
import software.amazon.app.platform.presenter.molecule.MoleculePresenter;

/* JADX INFO: compiled from: WidgetPresenter.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/widgets/homescreen/presenters/WidgetPresenter;", "Lsoftware/amazon/app/platform/presenter/molecule/MoleculePresenter;", "", "Lcom/amazon/rabbit/widgets/homescreen/models/WidgetModel;", "widgets-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface WidgetPresenter extends MoleculePresenter<Unit, WidgetModel> {
    @Override // software.amazon.app.platform.presenter.molecule.MoleculePresenter
    @Composable
    /* synthetic */ BaseModel present(Unit unit, Composer composer, int i2);
}
