package com.amazon.rabbit.delegates;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.interfaces.RouteAssignmentCompletionListener;
import com.amazon.rabbit.interfaces.RouteAssignmentCompletionPayload;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: RouteAssignmentCompletionDelegate.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/delegates/RouteAssignmentCompletionDelegate;", "Lcom/amazon/rabbit/interfaces/RouteAssignmentCompletionListener;", "<init>", "()V", "onRouteAssignmentCompleteSuspended", "", "payload", "Lcom/amazon/rabbit/interfaces/RouteAssignmentCompletionPayload;", "(Lcom/amazon/rabbit/interfaces/RouteAssignmentCompletionPayload;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RouteAssignmentCompletionDelegate implements RouteAssignmentCompletionListener {
    public static final int $stable = 0;

    @Inject
    public RouteAssignmentCompletionDelegate() {
    }

    @Override // com.amazon.rabbit.interfaces.RouteAssignmentCompletionListener
    public Object onRouteAssignmentCompleteSuspended(RouteAssignmentCompletionPayload routeAssignmentCompletionPayload, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }
}
