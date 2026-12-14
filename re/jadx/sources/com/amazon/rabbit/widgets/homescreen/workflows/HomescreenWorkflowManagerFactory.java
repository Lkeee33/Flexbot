package com.amazon.rabbit.widgets.homescreen.workflows;

import android.app.Activity;
import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HomescreenWorkflowManager.kt */
/* JADX INFO: loaded from: classes17.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B-\b\u0007\u0012\"\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005j\u0002`\b0\u0003¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0006R*\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005j\u0002`\b0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/widgets/homescreen/workflows/HomescreenWorkflowManagerFactory;", "", "homescreenMap", "", "", "Lkotlin/Function1;", "Landroid/app/Activity;", "", "Lcom/amazon/rabbit/widgets/homescreen/workflows/WorkflowLauncher;", "<init>", "(Ljava/util/Map;)V", "create", "Lcom/amazon/rabbit/widgets/homescreen/workflows/HomescreenWorkflowManager;", "activity", "widgets-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HomescreenWorkflowManagerFactory {
    public static final int $stable = 8;
    private final Map<String, Function1<Activity, Unit>> homescreenMap;

    /* JADX WARN: Multi-variable type inference failed */
    public HomescreenWorkflowManagerFactory(Map<String, ? extends Function1<? super Activity, Unit>> homescreenMap) {
        Intrinsics.checkNotNullParameter(homescreenMap, "homescreenMap");
        this.homescreenMap = homescreenMap;
    }

    public final HomescreenWorkflowManager create(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return new HomescreenWorkflowManager(activity, this.homescreenMap);
    }
}
