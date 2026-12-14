package com.withpersona.sdk2.inquiry.internal.workflows;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import dagger.assisted.Assisted;
import dagger.assisted.AssistedFactory;
import dagger.assisted.AssistedInject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkflowStateViewModel.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0006B\u0013\b\u0001\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/withpersona/sdk2/inquiry/internal/workflows/WorkflowStateViewModel;", "Landroidx/lifecycle/ViewModel;", "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "<init>", "(Landroidx/lifecycle/SavedStateHandle;)V", "Factory", "inquiry-internal_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WorkflowStateViewModel extends ViewModel {
    public final MutableLiveData<String> renderingName;
    public final SavedStateHandle savedStateHandle;

    /* JADX INFO: compiled from: WorkflowStateViewModel.kt */
    @AssistedFactory
    public interface Factory {
        WorkflowStateViewModel create(SavedStateHandle savedStateHandle);
    }

    @AssistedInject
    public WorkflowStateViewModel(@Assisted SavedStateHandle savedStateHandle) {
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        this.savedStateHandle = savedStateHandle;
        this.renderingName = savedStateHandle.getLiveData("renderingName", null);
    }
}
