package com.squareup.workflow1.ui.backstack;

import android.view.View;
import com.squareup.workflow1.ui.Named;
import com.squareup.workflow1.ui.WorkflowViewState;
import com.squareup.workflow1.ui.WorkflowViewStateKt;

/* JADX INFO: compiled from: ViewStateCache.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class ViewStateCacheKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String getNamedKey(View view) {
        WorkflowViewState<?> workflowViewStateOrNull = WorkflowViewStateKt.getWorkflowViewStateOrNull(view);
        Object showing = workflowViewStateOrNull == null ? null : workflowViewStateOrNull.getShowing();
        Named named = showing == null ? null : (Named) showing;
        String str = named != null ? named.compatibilityKey : null;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException(("Expected " + view + " to be showing a Named<*> rendering, found " + named).toString());
    }

    private static /* synthetic */ void getNamedKey$annotations(View view) {
    }
}
