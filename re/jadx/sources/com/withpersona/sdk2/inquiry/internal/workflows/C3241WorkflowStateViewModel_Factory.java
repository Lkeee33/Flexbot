package com.withpersona.sdk2.inquiry.internal.workflows;

import androidx.lifecycle.SavedStateHandle;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.workflows.WorkflowStateViewModel_Factory, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C3241WorkflowStateViewModel_Factory {

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.workflows.WorkflowStateViewModel_Factory$InstanceHolder */
    public static final class InstanceHolder {
        static final C3241WorkflowStateViewModel_Factory INSTANCE = new C3241WorkflowStateViewModel_Factory();

        private InstanceHolder() {
        }
    }

    public static C3241WorkflowStateViewModel_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static WorkflowStateViewModel newInstance(SavedStateHandle savedStateHandle) {
        return new WorkflowStateViewModel(savedStateHandle);
    }

    public WorkflowStateViewModel get(SavedStateHandle savedStateHandle) {
        return newInstance(savedStateHandle);
    }
}
