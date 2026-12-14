package com.amazon.rabbit.widgets.homescreen.workflows;

import android.app.Activity;
import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.widgets.homescreen.navigation.WorkflowManager;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HomescreenWorkflowManager.kt */
/* JADX INFO: loaded from: classes17.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\"\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007j\u0002`\t0\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0006H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007j\u0002`\t0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/widgets/homescreen/workflows/HomescreenWorkflowManager;", "Lcom/amazon/rabbit/widgets/homescreen/navigation/WorkflowManager;", "activity", "Landroid/app/Activity;", "homescreenMap", "", "", "Lkotlin/Function1;", "", "Lcom/amazon/rabbit/widgets/homescreen/workflows/WorkflowLauncher;", "<init>", "(Landroid/app/Activity;Ljava/util/Map;)V", "launch", "workflow", "widgets-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HomescreenWorkflowManager implements WorkflowManager {
    public static final int $stable = 8;
    private final Activity activity;
    private final Map<String, Function1<Activity, Unit>> homescreenMap;

    /* JADX WARN: Multi-variable type inference failed */
    public HomescreenWorkflowManager(Activity activity, Map<String, ? extends Function1<? super Activity, Unit>> homescreenMap) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(homescreenMap, "homescreenMap");
        this.activity = activity;
        this.homescreenMap = homescreenMap;
    }

    @Override // com.amazon.rabbit.widgets.homescreen.navigation.WorkflowManager
    public void launch(String workflow) {
        Intrinsics.checkNotNullParameter(workflow, "workflow");
        Function1<Activity, Unit> function1 = this.homescreenMap.get(workflow);
        if (function1 == null) {
            throw new IllegalArgumentException(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Unhandled workflow type: ", workflow).toString());
        }
        function1.invoke(this.activity);
    }
}
