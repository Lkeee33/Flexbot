package app.cash.sqldelight;

import androidx.compose.material3.ToggleableAppBarItem$$ExternalSyntheticLambda0;
import aws.sdk.kotlin.runtime.config.imds.ImdsRetryPolicy$$ExternalSyntheticLambda0;

/* JADX INFO: compiled from: TransactionCallbacks.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface TransactionCallbacks {
    void afterCommit(ToggleableAppBarItem$$ExternalSyntheticLambda0 toggleableAppBarItem$$ExternalSyntheticLambda0);

    void afterRollback(ImdsRetryPolicy$$ExternalSyntheticLambda0 imdsRetryPolicy$$ExternalSyntheticLambda0);
}
