package com.squareup.workflow1.ui;

import android.view.View;
import androidx.collection.DoubleList$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkflowViewState.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\u00020\u0001:\u0002\t\nB\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\b\u001a\u00028\u00008 X¡\u0004¢\u0006\f\u0012\u0004\b\u0007\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0002\u000b\f¨\u0006\r"}, d2 = {"Lcom/squareup/workflow1/ui/WorkflowViewState;", "", "RenderingT", "<init>", "()V", "getShowing", "()Ljava/lang/Object;", "getShowing$annotations", "showing", "New", "Started", "Lcom/squareup/workflow1/ui/WorkflowViewState$New;", "Lcom/squareup/workflow1/ui/WorkflowViewState$Started;", "wf1-core-android"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class WorkflowViewState<RenderingT> {

    /* JADX INFO: compiled from: WorkflowViewState.kt */
    public static final class New<RenderingT> extends WorkflowViewState<RenderingT> {
        public final ViewEnvironment environment;
        public final Function2<RenderingT, ViewEnvironment, Unit> showRendering;
        public final RenderingT showing;
        public final Function1<View, Unit> starter;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public New(RenderingT showing, ViewEnvironment environment, Function2<? super RenderingT, ? super ViewEnvironment, Unit> showRendering, Function1<? super View, Unit> starter) {
            super(0);
            Intrinsics.checkNotNullParameter(showing, "showing");
            Intrinsics.checkNotNullParameter(environment, "environment");
            Intrinsics.checkNotNullParameter(showRendering, "showRendering");
            Intrinsics.checkNotNullParameter(starter, "starter");
            this.showing = showing;
            this.environment = environment;
            this.showRendering = showRendering;
            this.starter = starter;
        }

        public static New copy$default(New r0, Object showing, ViewEnvironment environment, Function2 showRendering, Function1 starter, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                showing = r0.showing;
            }
            if ((i2 & 2) != 0) {
                environment = r0.environment;
            }
            if ((i2 & 4) != 0) {
                showRendering = r0.showRendering;
            }
            if ((i2 & 8) != 0) {
                starter = r0.starter;
            }
            r0.getClass();
            Intrinsics.checkNotNullParameter(showing, "showing");
            Intrinsics.checkNotNullParameter(environment, "environment");
            Intrinsics.checkNotNullParameter(showRendering, "showRendering");
            Intrinsics.checkNotNullParameter(starter, "starter");
            return new New(showing, environment, showRendering, starter);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof New)) {
                return false;
            }
            New r5 = (New) obj;
            return Intrinsics.areEqual(this.showing, r5.showing) && Intrinsics.areEqual(this.environment, r5.environment) && Intrinsics.areEqual(this.showRendering, r5.showRendering) && Intrinsics.areEqual(this.starter, r5.starter);
        }

        @Override // com.squareup.workflow1.ui.WorkflowViewState
        public final ViewEnvironment getEnvironment() {
            return this.environment;
        }

        @Override // com.squareup.workflow1.ui.WorkflowViewState
        public final Function2<RenderingT, ViewEnvironment, Unit> getShowRendering() {
            return this.showRendering;
        }

        @Override // com.squareup.workflow1.ui.WorkflowViewState
        public final Object getShowing() {
            return this.showing;
        }

        public final int hashCode() {
            return this.starter.hashCode() + ((this.showRendering.hashCode() + DoubleList$$ExternalSyntheticOutline0.m(this.environment.map, this.showing.hashCode() * 31, 31)) * 31);
        }

        public final String toString() {
            return "New(showing=" + this.showing + ", environment=" + this.environment + ", showRendering=" + this.showRendering + ", starter=" + this.starter + ')';
        }
    }

    /* JADX INFO: compiled from: WorkflowViewState.kt */
    public static final class Started<RenderingT> extends WorkflowViewState<RenderingT> {
        public final ViewEnvironment environment;
        public final Function2<RenderingT, ViewEnvironment, Unit> showRendering;
        public final RenderingT showing;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Started(RenderingT showing, ViewEnvironment environment, Function2<? super RenderingT, ? super ViewEnvironment, Unit> showRendering) {
            super(0);
            Intrinsics.checkNotNullParameter(showing, "showing");
            Intrinsics.checkNotNullParameter(environment, "environment");
            Intrinsics.checkNotNullParameter(showRendering, "showRendering");
            this.showing = showing;
            this.environment = environment;
            this.showRendering = showRendering;
        }

        public static Started copy$default(Started started, Object showing, ViewEnvironment environment, Function2 showRendering, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                showing = started.showing;
            }
            if ((i2 & 2) != 0) {
                environment = started.environment;
            }
            if ((i2 & 4) != 0) {
                showRendering = started.showRendering;
            }
            started.getClass();
            Intrinsics.checkNotNullParameter(showing, "showing");
            Intrinsics.checkNotNullParameter(environment, "environment");
            Intrinsics.checkNotNullParameter(showRendering, "showRendering");
            return new Started(showing, environment, showRendering);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Started)) {
                return false;
            }
            Started started = (Started) obj;
            return Intrinsics.areEqual(this.showing, started.showing) && Intrinsics.areEqual(this.environment, started.environment) && Intrinsics.areEqual(this.showRendering, started.showRendering);
        }

        @Override // com.squareup.workflow1.ui.WorkflowViewState
        public final ViewEnvironment getEnvironment() {
            return this.environment;
        }

        @Override // com.squareup.workflow1.ui.WorkflowViewState
        public final Function2<RenderingT, ViewEnvironment, Unit> getShowRendering() {
            return this.showRendering;
        }

        @Override // com.squareup.workflow1.ui.WorkflowViewState
        public final Object getShowing() {
            return this.showing;
        }

        public final int hashCode() {
            return this.showRendering.hashCode() + DoubleList$$ExternalSyntheticOutline0.m(this.environment.map, this.showing.hashCode() * 31, 31);
        }

        public final String toString() {
            return "Started(showing=" + this.showing + ", environment=" + this.environment + ", showRendering=" + this.showRendering + ')';
        }
    }

    private WorkflowViewState() {
    }

    public /* synthetic */ WorkflowViewState(int i2) {
        this();
    }

    public static /* synthetic */ void getShowing$annotations() {
    }

    public abstract ViewEnvironment getEnvironment();

    public abstract Function2<RenderingT, ViewEnvironment, Unit> getShowRendering();

    public abstract RenderingT getShowing();
}
