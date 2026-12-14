package com.amazon.rabbit.platform.tasks.statemachine;

import kotlin.Metadata;

/* JADX INFO: compiled from: StateMachineRuntimeConfig.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0014\u0010\b\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/tasks/statemachine/StateMachineRuntimeConfig;", "", "jsonPathOptimizations", "", "getJsonPathOptimizations", "()Z", "jsonPrimitiveCaching", "getJsonPrimitiveCaching", "preserveExplicitNulls", "getPreserveExplicitNulls", "RabbitPlatform-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface StateMachineRuntimeConfig {

    /* JADX INFO: compiled from: StateMachineRuntimeConfig.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static boolean getPreserveExplicitNulls(StateMachineRuntimeConfig stateMachineRuntimeConfig) {
            return StateMachineRuntimeConfig.super.getPreserveExplicitNulls();
        }
    }

    boolean getJsonPathOptimizations();

    boolean getJsonPrimitiveCaching();

    default boolean getPreserveExplicitNulls() {
        return true;
    }
}
