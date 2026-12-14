package com.amazon.rabbit.activityhub.deeplink;

import android.content.Context;
import android.content.Intent;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.activityhub.statemachine.ActivityHubStateMachineSynchronizer;
import com.amazon.rabbit.geostudio.models.RabbitGeoStudioLaunchContext;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ComplimentsInputBuilder.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J.\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rH\u0016¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/activityhub/deeplink/ComplimentsInputBuilder;", "Lcom/amazon/rabbit/activityhub/deeplink/ActivityHubInputBuilder;", "activityClassProvider", "Lcom/amazon/rabbit/activityhub/deeplink/ActivityHubStateMachineActivityClassProvider;", "<init>", "(Lcom/amazon/rabbit/activityhub/deeplink/ActivityHubStateMachineActivityClassProvider;)V", "getInput", "Landroid/content/Intent;", "params", "", "", RabbitGeoStudioLaunchContext.PARAM_PATH, "context", "Landroid/content/Context;", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ComplimentsInputBuilder extends ActivityHubInputBuilder {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComplimentsInputBuilder(ActivityHubStateMachineActivityClassProvider activityClassProvider) {
        super(activityClassProvider);
        Intrinsics.checkNotNullParameter(activityClassProvider, "activityClassProvider");
    }

    @Override // com.amazon.rabbit.activityhub.deeplink.ActivityHubInputBuilder, com.amazon.rabbit.android.deeplink.input.ActivityInputBuilder
    public Intent getInput(Map<String, String> params, String path, Context context) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(context, "context");
        Intent input = super.getInput(params, path, context);
        if (input != null) {
            input.putExtra(ActivityHubStateMachineSynchronizer.DIRECT_START_MODE, "compliments");
        }
        return input;
    }
}
