package com.amazon.rabbit.android.shared.workflowblocker;

import a.B$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FullscreenWorkflowBlockerInteractor.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/shared/workflowblocker/FullscreenTakeoverEvent;", "", "<init>", "()V", "Initialize", "RefreshClicked", "Lcom/amazon/rabbit/android/shared/workflowblocker/FullscreenTakeoverEvent$Initialize;", "Lcom/amazon/rabbit/android/shared/workflowblocker/FullscreenTakeoverEvent$RefreshClicked;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class FullscreenTakeoverEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: FullscreenWorkflowBlockerInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003JL\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0014\u0010\u001c\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\rR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0010\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\""}, d2 = {"Lcom/amazon/rabbit/android/shared/workflowblocker/FullscreenTakeoverEvent$Initialize;", "Lcom/amazon/rabbit/android/shared/workflowblocker/FullscreenTakeoverEvent;", "title", "", "subtitle", "imageResourceId", "instructions", "", "refreshable", "", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Z)V", "getTitle", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSubtitle", "getImageResourceId", "getInstructions", "()Ljava/util/List;", "getRefreshable", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Z)Lcom/amazon/rabbit/android/shared/workflowblocker/FullscreenTakeoverEvent$Initialize;", "equals", "other", "", "hashCode", "toString", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Initialize extends FullscreenTakeoverEvent {
        public static final int $stable = 8;
        private final Integer imageResourceId;
        private final List<Integer> instructions;
        private final boolean refreshable;
        private final Integer subtitle;
        private final Integer title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Initialize(Integer num, Integer num2, Integer num3, List<Integer> instructions, boolean z2) {
            super(null);
            Intrinsics.checkNotNullParameter(instructions, "instructions");
            this.title = num;
            this.subtitle = num2;
            this.imageResourceId = num3;
            this.instructions = instructions;
            this.refreshable = z2;
        }

        public /* synthetic */ Initialize(Integer num, Integer num2, Integer num3, List list, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : num, (i2 & 2) != 0 ? null : num2, (i2 & 4) != 0 ? null : num3, list, (i2 & 16) != 0 ? false : z2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Initialize copy$default(Initialize initialize, Integer num, Integer num2, Integer num3, List list, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                num = initialize.title;
            }
            if ((i2 & 2) != 0) {
                num2 = initialize.subtitle;
            }
            if ((i2 & 4) != 0) {
                num3 = initialize.imageResourceId;
            }
            if ((i2 & 8) != 0) {
                list = initialize.instructions;
            }
            if ((i2 & 16) != 0) {
                z2 = initialize.refreshable;
            }
            boolean z3 = z2;
            Integer num4 = num3;
            return initialize.copy(num, num2, num4, list, z3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Integer getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getSubtitle() {
            return this.subtitle;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Integer getImageResourceId() {
            return this.imageResourceId;
        }

        public final List<Integer> component4() {
            return this.instructions;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getRefreshable() {
            return this.refreshable;
        }

        public final Initialize copy(Integer title, Integer subtitle, Integer imageResourceId, List<Integer> instructions, boolean refreshable) {
            Intrinsics.checkNotNullParameter(instructions, "instructions");
            return new Initialize(title, subtitle, imageResourceId, instructions, refreshable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Initialize)) {
                return false;
            }
            Initialize initialize = (Initialize) other;
            return Intrinsics.areEqual(this.title, initialize.title) && Intrinsics.areEqual(this.subtitle, initialize.subtitle) && Intrinsics.areEqual(this.imageResourceId, initialize.imageResourceId) && Intrinsics.areEqual(this.instructions, initialize.instructions) && this.refreshable == initialize.refreshable;
        }

        public final Integer getImageResourceId() {
            return this.imageResourceId;
        }

        public final List<Integer> getInstructions() {
            return this.instructions;
        }

        public final boolean getRefreshable() {
            return this.refreshable;
        }

        public final Integer getSubtitle() {
            return this.subtitle;
        }

        public final Integer getTitle() {
            return this.title;
        }

        public int hashCode() {
            Integer num = this.title;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            Integer num2 = this.subtitle;
            int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
            Integer num3 = this.imageResourceId;
            return Boolean.hashCode(this.refreshable) + B$$ExternalSyntheticOutline0.m((iHashCode2 + (num3 != null ? num3.hashCode() : 0)) * 31, 31, this.instructions);
        }

        public String toString() {
            Integer num = this.title;
            Integer num2 = this.subtitle;
            Integer num3 = this.imageResourceId;
            List<Integer> list = this.instructions;
            boolean z2 = this.refreshable;
            StringBuilder sb = new StringBuilder("Initialize(title=");
            sb.append(num);
            sb.append(", subtitle=");
            sb.append(num2);
            sb.append(", imageResourceId=");
            sb.append(num3);
            sb.append(", instructions=");
            sb.append(list);
            sb.append(", refreshable=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z2, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: FullscreenWorkflowBlockerInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/shared/workflowblocker/FullscreenTakeoverEvent$RefreshClicked;", "Lcom/amazon/rabbit/android/shared/workflowblocker/FullscreenTakeoverEvent;", "<init>", "()V", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RefreshClicked extends FullscreenTakeoverEvent {
        public static final int $stable = 0;
        public static final RefreshClicked INSTANCE = new RefreshClicked();

        private RefreshClicked() {
            super(null);
        }
    }

    private FullscreenTakeoverEvent() {
    }

    public /* synthetic */ FullscreenTakeoverEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
