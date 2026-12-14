package com.amazon.rabbit.android.presentation.homescreen;

import android.app.Activity;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: IndigoWorkflowComponent.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001R.\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005j\u0002`\b0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/homescreen/IndigoWorkflowComponent;", "", "workflowLaunchers", "", "", "Lkotlin/Function1;", "Landroid/app/Activity;", "", "Lcom/amazon/rabbit/widgets/homescreen/workflows/WorkflowLauncher;", "getWorkflowLaunchers", "()Ljava/util/Map;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IndigoWorkflowComponent {
    Map<String, Function1<Activity, Unit>> getWorkflowLaunchers();
}
