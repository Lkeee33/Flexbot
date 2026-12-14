package com.amazon.rabbit.widgets.homescreen.workflows;

import android.app.Activity;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HomescreenWorkflowManager.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0017¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/widgets/homescreen/workflows/HomeScreenComponent;", "", "homescreenWorkflowManagerFactory", "Lkotlin/Function1;", "Landroid/app/Activity;", "Lcom/amazon/rabbit/widgets/homescreen/workflows/HomescreenWorkflowManager;", "factory", "Lcom/amazon/rabbit/widgets/homescreen/workflows/HomescreenWorkflowManagerFactory;", "widgets-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface HomeScreenComponent {

    /* JADX INFO: compiled from: HomescreenWorkflowManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static Function1<Activity, HomescreenWorkflowManager> homescreenWorkflowManagerFactory(HomeScreenComponent homeScreenComponent, HomescreenWorkflowManagerFactory factory) {
            Intrinsics.checkNotNullParameter(factory, "factory");
            return HomeScreenComponent.super.homescreenWorkflowManagerFactory(factory);
        }
    }

    /* JADX INFO: renamed from: com.amazon.rabbit.widgets.homescreen.workflows.HomeScreenComponent$homescreenWorkflowManagerFactory$1, reason: invalid class name */
    /* JADX INFO: compiled from: HomescreenWorkflowManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Activity, HomescreenWorkflowManager> {
        public AnonymousClass1(Object obj) {
            super(1, obj, HomescreenWorkflowManagerFactory.class, "create", "create(Landroid/app/Activity;)Lcom/amazon/rabbit/widgets/homescreen/workflows/HomescreenWorkflowManager;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final HomescreenWorkflowManager invoke(Activity p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((HomescreenWorkflowManagerFactory) this.receiver).create(p0);
        }
    }

    default Function1<Activity, HomescreenWorkflowManager> homescreenWorkflowManagerFactory(HomescreenWorkflowManagerFactory factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return new AnonymousClass1(factory);
    }
}
