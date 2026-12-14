package com.amazon.rabbit.android.presentation.toolbarlayout;

import com.amazon.rabbit.brics.Router;
import com.amazon.rabbit.platform.tasks.FunctionalBuilder;
import com.amazon.rabbit.platform.tasks.TaskListener;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ToolbarLayoutBuilder.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002J!\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¢\u0006\u0002\u0010\bJ+\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\nH&¢\u0006\u0002\u0010\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/toolbarlayout/ToolbarFunctionalBuilder;", "C", "Lcom/amazon/rabbit/platform/tasks/FunctionalBuilder;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/brics/Router;", "contract", "taskListener", "Lcom/amazon/rabbit/platform/tasks/TaskListener;", "(Ljava/lang/Object;Lcom/amazon/rabbit/platform/tasks/TaskListener;)Lcom/amazon/rabbit/brics/Router;", "toolbarListener", "Lcom/amazon/rabbit/android/presentation/toolbarlayout/ToolbarLayoutBuilder$Listener;", "(Ljava/lang/Object;Lcom/amazon/rabbit/platform/tasks/TaskListener;Lcom/amazon/rabbit/android/presentation/toolbarlayout/ToolbarLayoutBuilder$Listener;)Lcom/amazon/rabbit/brics/Router;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ToolbarFunctionalBuilder<C> extends FunctionalBuilder<C> {

    /* JADX INFO: compiled from: ToolbarLayoutBuilder.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static <C> Router<?> build(ToolbarFunctionalBuilder<C> toolbarFunctionalBuilder, C c2, TaskListener taskListener) {
            Intrinsics.checkNotNullParameter(taskListener, "taskListener");
            return ToolbarFunctionalBuilder.super.build(c2, taskListener);
        }
    }

    @Override // com.amazon.rabbit.platform.tasks.FunctionalBuilder
    default Router<?> build(C contract, TaskListener taskListener) {
        Intrinsics.checkNotNullParameter(taskListener, "taskListener");
        return build(contract, taskListener, null);
    }

    Router<?> build(C contract, TaskListener taskListener, ToolbarLayoutBuilder.Listener toolbarListener);
}
