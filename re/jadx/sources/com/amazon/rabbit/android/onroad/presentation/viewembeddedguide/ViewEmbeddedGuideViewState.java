package com.amazon.rabbit.android.onroad.presentation.viewembeddedguide;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewEmbeddedGuideInteractor.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/viewembeddedguide/ViewEmbeddedGuideViewState;", "", "<init>", "()V", "Setup", "Lcom/amazon/rabbit/android/onroad/presentation/viewembeddedguide/ViewEmbeddedGuideViewState$Setup;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ViewEmbeddedGuideViewState {

    /* JADX INFO: compiled from: ViewEmbeddedGuideInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/viewembeddedguide/ViewEmbeddedGuideViewState$Setup;", "Lcom/amazon/rabbit/android/onroad/presentation/viewembeddedguide/ViewEmbeddedGuideViewState;", "resources", "Lcom/amazon/rabbit/android/onroad/presentation/viewembeddedguide/ViewEmbeddedGuideResources;", "<init>", "(Lcom/amazon/rabbit/android/onroad/presentation/viewembeddedguide/ViewEmbeddedGuideResources;)V", "getResources$RabbitAndroidOnRoad_release", "()Lcom/amazon/rabbit/android/onroad/presentation/viewembeddedguide/ViewEmbeddedGuideResources;", "component1", "component1$RabbitAndroidOnRoad_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Setup extends ViewEmbeddedGuideViewState {
        private final ViewEmbeddedGuideResources resources;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Setup(ViewEmbeddedGuideResources resources) {
            super(null);
            Intrinsics.checkNotNullParameter(resources, "resources");
            this.resources = resources;
        }

        public static /* synthetic */ Setup copy$default(Setup setup, ViewEmbeddedGuideResources viewEmbeddedGuideResources, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                viewEmbeddedGuideResources = setup.resources;
            }
            return setup.copy(viewEmbeddedGuideResources);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidOnRoad_release, reason: from getter */
        public final ViewEmbeddedGuideResources getResources() {
            return this.resources;
        }

        public final Setup copy(ViewEmbeddedGuideResources resources) {
            Intrinsics.checkNotNullParameter(resources, "resources");
            return new Setup(resources);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Setup) && Intrinsics.areEqual(this.resources, ((Setup) other).resources);
        }

        public final ViewEmbeddedGuideResources getResources$RabbitAndroidOnRoad_release() {
            return this.resources;
        }

        public int hashCode() {
            return this.resources.hashCode();
        }

        public String toString() {
            return "Setup(resources=" + this.resources + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private ViewEmbeddedGuideViewState() {
    }

    public /* synthetic */ ViewEmbeddedGuideViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
