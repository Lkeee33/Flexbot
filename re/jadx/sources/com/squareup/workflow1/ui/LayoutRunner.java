package com.squareup.workflow1.ui;

import kotlin.Metadata;

/* JADX INFO: compiled from: LayoutRunner.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface LayoutRunner<RenderingT> {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: LayoutRunner.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/squareup/workflow1/ui/LayoutRunner$Companion;", "", "<init>", "()V", "wf1-core-android"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }
    }

    void showRendering(RenderingT renderingt, ViewEnvironment viewEnvironment);
}
