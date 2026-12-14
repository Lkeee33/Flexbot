package com.amazon.rabbit.pickup.commingle.stages;

import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import com.amazon.rabbit.pickup.R;
import com.amazon.rabbit.pickup.commingle.metrics.CommingledMetricsDelegate;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CommingledPickupStage.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0011\u0012\u0013\u0014\u0015B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH'J\b\u0010\f\u001a\u00020\u000bH'J\b\u0010\r\u001a\u00020\u000bH'J\b\u0010\u000e\u001a\u00020\u000bH'J\b\u0010\u000f\u001a\u00020\u0010H&R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t\u0082\u0001\u0004\u0016\u0017\u0018\u0019¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/pickup/commingle/stages/CommingledPickupStage;", "", "<init>", "()V", "completionState", "Lcom/amazon/rabbit/pickup/commingle/stages/CommingledPickupStage$CompletionState;", "getCompletionState", "()Lcom/amazon/rabbit/pickup/commingle/stages/CommingledPickupStage$CompletionState;", "setCompletionState", "(Lcom/amazon/rabbit/pickup/commingle/stages/CommingledPickupStage$CompletionState;)V", "getStageImage", "", "getStageTitle", "getProgressTitle", "getActionButtonTitle", "getMetricsMethodType", "", "CompletionState", "SSDGuidanceStage", "SSDLoadingStage", "GroceryGuidanceStage", "GroceryLoadingStage", "Lcom/amazon/rabbit/pickup/commingle/stages/CommingledPickupStage$GroceryGuidanceStage;", "Lcom/amazon/rabbit/pickup/commingle/stages/CommingledPickupStage$GroceryLoadingStage;", "Lcom/amazon/rabbit/pickup/commingle/stages/CommingledPickupStage$SSDGuidanceStage;", "Lcom/amazon/rabbit/pickup/commingle/stages/CommingledPickupStage$SSDLoadingStage;", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class CommingledPickupStage {
    private CompletionState completionState;

    /* JADX INFO: compiled from: CommingledPickupStage.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/pickup/commingle/stages/CommingledPickupStage$CompletionState;", "", "stringValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getStringValue", "()Ljava/lang/String;", "PENDING", "COMPLETED", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum CompletionState {
        PENDING("PENDING"),
        COMPLETED("COMPLETED");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String stringValue;

        CompletionState(String str) {
            this.stringValue = str;
        }

        public static EnumEntries<CompletionState> getEntries() {
            return $ENTRIES;
        }

        public final String getStringValue() {
            return this.stringValue;
        }
    }

    /* JADX INFO: compiled from: CommingledPickupStage.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/pickup/commingle/stages/CommingledPickupStage$GroceryGuidanceStage;", "Lcom/amazon/rabbit/pickup/commingle/stages/CommingledPickupStage;", "<init>", "()V", "getStageImage", "", "getStageTitle", "getProgressTitle", "getActionButtonTitle", "getMetricsMethodType", "", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class GroceryGuidanceStage extends CommingledPickupStage {
        public static final GroceryGuidanceStage INSTANCE = new GroceryGuidanceStage();

        private GroceryGuidanceStage() {
            super(null);
        }

        @Override // com.amazon.rabbit.pickup.commingle.stages.CommingledPickupStage
        public int getActionButtonTitle() {
            return R.string.commingled_grocery_guidance_stage_action_button_title;
        }

        @Override // com.amazon.rabbit.pickup.commingle.stages.CommingledPickupStage
        public String getMetricsMethodType() {
            return CommingledMetricsDelegate.METHOD_TYPE.PERISHABLE_PICKUP;
        }

        @Override // com.amazon.rabbit.pickup.commingle.stages.CommingledPickupStage
        public int getProgressTitle() {
            return R.string.commingled_grocery_guidance_stage_progress_title;
        }

        @Override // com.amazon.rabbit.pickup.commingle.stages.CommingledPickupStage
        public int getStageImage() {
            return R.drawable.commingled_route_grocery_pickup;
        }

        @Override // com.amazon.rabbit.pickup.commingle.stages.CommingledPickupStage
        public int getStageTitle() {
            return R.string.commingled_grocery_guidance_stage_screen_title;
        }
    }

    /* JADX INFO: compiled from: CommingledPickupStage.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/pickup/commingle/stages/CommingledPickupStage$GroceryLoadingStage;", "Lcom/amazon/rabbit/pickup/commingle/stages/CommingledPickupStage;", "<init>", "()V", "getStageImage", "", "getStageTitle", "getProgressTitle", "getActionButtonTitle", "getMetricsMethodType", "", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class GroceryLoadingStage extends CommingledPickupStage {
        public static final GroceryLoadingStage INSTANCE = new GroceryLoadingStage();

        private GroceryLoadingStage() {
            super(null);
        }

        @Override // com.amazon.rabbit.pickup.commingle.stages.CommingledPickupStage
        public int getActionButtonTitle() {
            return R.string.commingled_grocery_loading_stage_action_button_title;
        }

        @Override // com.amazon.rabbit.pickup.commingle.stages.CommingledPickupStage
        public String getMetricsMethodType() {
            return CommingledMetricsDelegate.METHOD_TYPE.PERISHABLE_LOADING;
        }

        @Override // com.amazon.rabbit.pickup.commingle.stages.CommingledPickupStage
        public int getProgressTitle() {
            return R.string.commingled_grocery_loading_stage_progress_title;
        }

        @Override // com.amazon.rabbit.pickup.commingle.stages.CommingledPickupStage
        public int getStageImage() {
            return R.drawable.commingled_route_grocery_loading;
        }

        @Override // com.amazon.rabbit.pickup.commingle.stages.CommingledPickupStage
        public int getStageTitle() {
            return R.string.commingled_grocery_loading_stage_screen_title;
        }
    }

    /* JADX INFO: compiled from: CommingledPickupStage.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/pickup/commingle/stages/CommingledPickupStage$SSDGuidanceStage;", "Lcom/amazon/rabbit/pickup/commingle/stages/CommingledPickupStage;", "<init>", "()V", "getStageImage", "", "getStageTitle", "getProgressTitle", "getActionButtonTitle", "getMetricsMethodType", "", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SSDGuidanceStage extends CommingledPickupStage {
        public static final SSDGuidanceStage INSTANCE = new SSDGuidanceStage();

        private SSDGuidanceStage() {
            super(null);
        }

        @Override // com.amazon.rabbit.pickup.commingle.stages.CommingledPickupStage
        public int getActionButtonTitle() {
            return R.string.commingled_ssd_guidance_stage_action_button_title;
        }

        @Override // com.amazon.rabbit.pickup.commingle.stages.CommingledPickupStage
        public String getMetricsMethodType() {
            return CommingledMetricsDelegate.METHOD_TYPE.SSD_PICKUP;
        }

        @Override // com.amazon.rabbit.pickup.commingle.stages.CommingledPickupStage
        public int getProgressTitle() {
            return R.string.commingled_ssd_loading_stage_progress_title;
        }

        @Override // com.amazon.rabbit.pickup.commingle.stages.CommingledPickupStage
        public int getStageImage() {
            return R.drawable.commingled_route_ssd_pickup;
        }

        @Override // com.amazon.rabbit.pickup.commingle.stages.CommingledPickupStage
        public int getStageTitle() {
            return R.string.commingled_ssd_guidance_stage_screen_title;
        }
    }

    /* JADX INFO: compiled from: CommingledPickupStage.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/pickup/commingle/stages/CommingledPickupStage$SSDLoadingStage;", "Lcom/amazon/rabbit/pickup/commingle/stages/CommingledPickupStage;", "<init>", "()V", "getStageImage", "", "getStageTitle", "getProgressTitle", "getActionButtonTitle", "getMetricsMethodType", "", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SSDLoadingStage extends CommingledPickupStage {
        public static final SSDLoadingStage INSTANCE = new SSDLoadingStage();

        private SSDLoadingStage() {
            super(null);
        }

        @Override // com.amazon.rabbit.pickup.commingle.stages.CommingledPickupStage
        public int getActionButtonTitle() {
            return R.string.commingled_ssd_loading_stage_action_button_title;
        }

        @Override // com.amazon.rabbit.pickup.commingle.stages.CommingledPickupStage
        public String getMetricsMethodType() {
            return CommingledMetricsDelegate.METHOD_TYPE.SSD_LOADING;
        }

        @Override // com.amazon.rabbit.pickup.commingle.stages.CommingledPickupStage
        public int getProgressTitle() {
            return R.string.commingled_ssd_loading_stage_progress_title;
        }

        @Override // com.amazon.rabbit.pickup.commingle.stages.CommingledPickupStage
        public int getStageImage() {
            return R.drawable.commingled_route_ssd_loading;
        }

        @Override // com.amazon.rabbit.pickup.commingle.stages.CommingledPickupStage
        public int getStageTitle() {
            return R.string.commingled_ssd_loading_stage_screen_title;
        }
    }

    private CommingledPickupStage() {
        this.completionState = CompletionState.PENDING;
    }

    public /* synthetic */ CommingledPickupStage(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @StringRes
    public abstract int getActionButtonTitle();

    public final CompletionState getCompletionState() {
        return this.completionState;
    }

    public abstract String getMetricsMethodType();

    @StringRes
    public abstract int getProgressTitle();

    @DrawableRes
    public abstract int getStageImage();

    @StringRes
    public abstract int getStageTitle();

    public final void setCompletionState(CompletionState completionState) {
        Intrinsics.checkNotNullParameter(completionState, "<set-?>");
        this.completionState = completionState;
    }
}
