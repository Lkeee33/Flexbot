package com.amplifyframework.ui.liveness.model;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Freshness.kt */
/* JADX INFO: loaded from: classes25.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amplifyframework/ui/liveness/model/SceneType;", "", "<init>", "()V", "DownScroll", "Flat", "Lcom/amplifyframework/ui/liveness/model/SceneType$DownScroll;", "Lcom/amplifyframework/ui/liveness/model/SceneType$Flat;", "liveness_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class SceneType {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: Freshness.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amplifyframework/ui/liveness/model/SceneType$DownScroll;", "Lcom/amplifyframework/ui/liveness/model/SceneType;", "<init>", "()V", "liveness_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DownScroll extends SceneType {
        public static final int $stable = 0;
        public static final DownScroll INSTANCE = new DownScroll();

        private DownScroll() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Freshness.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amplifyframework/ui/liveness/model/SceneType$Flat;", "Lcom/amplifyframework/ui/liveness/model/SceneType;", "<init>", "()V", "liveness_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Flat extends SceneType {
        public static final int $stable = 0;
        public static final Flat INSTANCE = new Flat();

        private Flat() {
            super(null);
        }
    }

    private SceneType() {
    }

    public /* synthetic */ SceneType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
