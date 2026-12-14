package com.amazon.flex.scheduling.mvi;

import androidx.lifecycle.LiveData;
import kotlin.Metadata;

/* JADX INFO: compiled from: IModel.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003J\u0015\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00028\u0001H&¢\u0006\u0002\u0010\u000bR\u0018\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/mvi/IModel;", "ViewState", "ViewEvent", "", "viewState", "Landroidx/lifecycle/LiveData;", "getViewState", "()Landroidx/lifecycle/LiveData;", "dispatch", "", "viewEvent", "(Ljava/lang/Object;)V", "FlexSchedulingGUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IModel<ViewState, ViewEvent> {
    void dispatch(ViewEvent viewEvent);

    LiveData<ViewState> getViewState();
}
