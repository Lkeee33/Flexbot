package com.amazon.rabbit.widgets.homescreen;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.widgets.homescreen.navigation.WorkflowManager;
import com.amazon.rabbit.widgets.homescreen.presenters.WidgetPresenter;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WidgetRegistry.kt */
/* JADX INFO: loaded from: classes17.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B+\u0012\"\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00070\u0002¢\u0006\u0004\b\t\u0010\nJ+\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004j\u0004\u0018\u0001`\u00072\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\f\u0010\rR3\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00070\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/widgets/homescreen/HomeScreenWidgetRegistry;", "Lcom/amazon/rabbit/widgets/homescreen/WidgetRegistry;", "", "", "Lkotlin/Function1;", "Lcom/amazon/rabbit/widgets/homescreen/navigation/WorkflowManager;", "Lcom/amazon/rabbit/widgets/homescreen/presenters/WidgetPresenter;", "Lcom/amazon/rabbit/widgets/homescreen/presenters/WidgetPresenterFactory;", "widgets", "<init>", "(Ljava/util/Map;)V", "widgetIdentifier", "getWidgetPresenterFactory", "(Ljava/lang/String;)Lkotlin/jvm/functions/Function1;", "Ljava/util/Map;", "getWidgets", "()Ljava/util/Map;", "widgets-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HomeScreenWidgetRegistry implements WidgetRegistry {
    public static final int $stable = 8;
    private final Map<String, Function1<WorkflowManager, WidgetPresenter>> widgets;

    /* JADX WARN: Multi-variable type inference failed */
    public HomeScreenWidgetRegistry(Map<String, ? extends Function1<? super WorkflowManager, ? extends WidgetPresenter>> widgets) {
        Intrinsics.checkNotNullParameter(widgets, "widgets");
        this.widgets = widgets;
    }

    @Override // com.amazon.rabbit.widgets.homescreen.WidgetRegistry
    public Function1<WorkflowManager, WidgetPresenter> getWidgetPresenterFactory(String widgetIdentifier) {
        Intrinsics.checkNotNullParameter(widgetIdentifier, "widgetIdentifier");
        return this.widgets.get(widgetIdentifier);
    }

    public final Map<String, Function1<WorkflowManager, WidgetPresenter>> getWidgets() {
        return this.widgets;
    }
}
