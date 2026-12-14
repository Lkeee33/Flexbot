package com.amplifyframework.ui.liveness.model;

import android.graphics.RectF;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amplifyframework.ui.liveness.R;
import com.amplifyframework.ui.liveness.ml.FaceDetector;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LivenessCheckState.kt */
/* JADX INFO: loaded from: classes25.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0004\f\r\u000e\u000fB\u001f\b\u0004\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000b\u0082\u0001\u0004\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/amplifyframework/ui/liveness/model/LivenessCheckState;", "", "instructionId", "", "isActionable", "", "<init>", "(Ljava/lang/Integer;Z)V", "getInstructionId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "()Z", "Initial", "Running", "Error", CommunicationMetricFailedReason.SUCCESS, "Lcom/amplifyframework/ui/liveness/model/LivenessCheckState$Error;", "Lcom/amplifyframework/ui/liveness/model/LivenessCheckState$Initial;", "Lcom/amplifyframework/ui/liveness/model/LivenessCheckState$Running;", "Lcom/amplifyframework/ui/liveness/model/LivenessCheckState$Success;", "liveness_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class LivenessCheckState {
    public static final int $stable = 0;
    private final Integer instructionId;
    private final boolean isActionable;

    /* JADX INFO: compiled from: LivenessCheckState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amplifyframework/ui/liveness/model/LivenessCheckState$Error;", "Lcom/amplifyframework/ui/liveness/model/LivenessCheckState;", "<init>", "()V", "liveness_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Error extends LivenessCheckState {
        public static final int $stable = 0;
        public static final Error INSTANCE = new Error();

        /* JADX WARN: Multi-variable type inference failed */
        private Error() {
            super(null, false, 1, 0 == true ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: LivenessCheckState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\t\u0010\r\u001a\u00020\u0005HÆ\u0003J$\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amplifyframework/ui/liveness/model/LivenessCheckState$Initial;", "Lcom/amplifyframework/ui/liveness/model/LivenessCheckState;", "instructionId", "", "isActionable", "", "<init>", "(Ljava/lang/Integer;Z)V", "getInstructionId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "()Z", "component1", "component2", "copy", "(Ljava/lang/Integer;Z)Lcom/amplifyframework/ui/liveness/model/LivenessCheckState$Initial;", "equals", "other", "", "hashCode", "toString", "", "Companion", "liveness_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Initial extends LivenessCheckState {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final Integer instructionId;
        private final boolean isActionable;

        /* JADX INFO: compiled from: LivenessCheckState.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u0010\u0006\u001a\u00020\u0005J\u0006\u0010\u0007\u001a\u00020\u0005J\u0006\u0010\b\u001a\u00020\u0005J\u0006\u0010\t\u001a\u00020\u0005¨\u0006\n"}, d2 = {"Lcom/amplifyframework/ui/liveness/model/LivenessCheckState$Initial$Companion;", "", "<init>", "()V", "withMoveFaceMessage", "Lcom/amplifyframework/ui/liveness/model/LivenessCheckState$Initial;", "withMultipleFaceMessage", "withMoveFaceFurtherAwayMessage", "withConnectingMessage", "withStartViewMessage", "liveness_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final Initial withConnectingMessage() {
                return new Initial(Integer.valueOf(R.string.amplify_ui_liveness_challenge_connecting), false);
            }

            public final Initial withMoveFaceFurtherAwayMessage() {
                return new Initial(Integer.valueOf(R.string.amplify_ui_liveness_challenge_instruction_move_face_further), false, 2, null);
            }

            public final Initial withMoveFaceMessage() {
                return new Initial(Integer.valueOf(R.string.amplify_ui_liveness_challenge_instruction_move_face), false, 2, null);
            }

            public final Initial withMultipleFaceMessage() {
                return new Initial(Integer.valueOf(R.string.amplify_ui_liveness_challenge_instruction_multiple_faces_detected), false, 2, null);
            }

            public final Initial withStartViewMessage() {
                return new Initial(Integer.valueOf(R.string.amplify_ui_liveness_get_ready_center_face_label), false, 2, null);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Initial() {
            this(null, false, 3, 0 == true ? 1 : 0);
        }

        public Initial(Integer num, boolean z2) {
            super(num, z2, null);
            this.instructionId = num;
            this.isActionable = z2;
        }

        public /* synthetic */ Initial(Integer num, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : num, (i2 & 2) != 0 ? true : z2);
        }

        public static /* synthetic */ Initial copy$default(Initial initial, Integer num, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                num = initial.instructionId;
            }
            if ((i2 & 2) != 0) {
                z2 = initial.isActionable;
            }
            return initial.copy(num, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Integer getInstructionId() {
            return this.instructionId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getIsActionable() {
            return this.isActionable;
        }

        public final Initial copy(Integer instructionId, boolean isActionable) {
            return new Initial(instructionId, isActionable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Initial)) {
                return false;
            }
            Initial initial = (Initial) other;
            return Intrinsics.areEqual(this.instructionId, initial.instructionId) && this.isActionable == initial.isActionable;
        }

        @Override // com.amplifyframework.ui.liveness.model.LivenessCheckState
        public Integer getInstructionId() {
            return this.instructionId;
        }

        public int hashCode() {
            Integer num = this.instructionId;
            return Boolean.hashCode(this.isActionable) + ((num == null ? 0 : num.hashCode()) * 31);
        }

        @Override // com.amplifyframework.ui.liveness.model.LivenessCheckState
        /* JADX INFO: renamed from: isActionable */
        public boolean getIsActionable() {
            return this.isActionable;
        }

        public String toString() {
            return "Initial(instructionId=" + this.instructionId + ", isActionable=" + this.isActionable + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: LivenessCheckState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\u001a\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/amplifyframework/ui/liveness/model/LivenessCheckState$Running;", "Lcom/amplifyframework/ui/liveness/model/LivenessCheckState;", "instructionId", "", "<init>", "(Ljava/lang/Integer;)V", "getInstructionId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "copy", "(Ljava/lang/Integer;)Lcom/amplifyframework/ui/liveness/model/LivenessCheckState$Running;", "equals", "", "other", "", "hashCode", "toString", "", "Companion", "liveness_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Running extends LivenessCheckState {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final Integer instructionId;

        /* JADX INFO: compiled from: LivenessCheckState.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/amplifyframework/ui/liveness/model/LivenessCheckState$Running$Companion;", "", "<init>", "()V", "withMoveFaceMessage", "Lcom/amplifyframework/ui/liveness/model/LivenessCheckState$Running;", "withMultipleFaceMessage", "withFaceOvalPosition", "faceOvalPosition", "Lcom/amplifyframework/ui/liveness/ml/FaceDetector$FaceOvalPosition;", "liveness_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final Running withFaceOvalPosition(FaceDetector.FaceOvalPosition faceOvalPosition) {
                Intrinsics.checkNotNullParameter(faceOvalPosition, "faceOvalPosition");
                return new Running(Integer.valueOf(faceOvalPosition.getInstructionStringRes()));
            }

            public final Running withMoveFaceMessage() {
                return new Running(Integer.valueOf(R.string.amplify_ui_liveness_challenge_instruction_move_face_closer));
            }

            public final Running withMultipleFaceMessage() {
                return new Running(Integer.valueOf(R.string.amplify_ui_liveness_challenge_instruction_multiple_faces_detected));
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Running() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public Running(Integer num) {
            super(num, true, null);
            this.instructionId = num;
        }

        public /* synthetic */ Running(Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : num);
        }

        public static /* synthetic */ Running copy$default(Running running, Integer num, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                num = running.instructionId;
            }
            return running.copy(num);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Integer getInstructionId() {
            return this.instructionId;
        }

        public final Running copy(Integer instructionId) {
            return new Running(instructionId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Running) && Intrinsics.areEqual(this.instructionId, ((Running) other).instructionId);
        }

        @Override // com.amplifyframework.ui.liveness.model.LivenessCheckState
        public Integer getInstructionId() {
            return this.instructionId;
        }

        public int hashCode() {
            Integer num = this.instructionId;
            if (num == null) {
                return 0;
            }
            return num.hashCode();
        }

        public String toString() {
            return "Running(instructionId=" + this.instructionId + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: LivenessCheckState.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amplifyframework/ui/liveness/model/LivenessCheckState$Success;", "Lcom/amplifyframework/ui/liveness/model/LivenessCheckState;", "faceGuideRect", "Landroid/graphics/RectF;", "<init>", "(Landroid/graphics/RectF;)V", "getFaceGuideRect", "()Landroid/graphics/RectF;", "liveness_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Success extends LivenessCheckState {
        public static final int $stable = 8;
        private final RectF faceGuideRect;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(RectF faceGuideRect) {
            super(Integer.valueOf(R.string.amplify_ui_liveness_challenge_verifying), false, null);
            Intrinsics.checkNotNullParameter(faceGuideRect, "faceGuideRect");
            this.faceGuideRect = faceGuideRect;
        }

        public final RectF getFaceGuideRect() {
            return this.faceGuideRect;
        }
    }

    private LivenessCheckState(Integer num, boolean z2) {
        this.instructionId = num;
        this.isActionable = z2;
    }

    public /* synthetic */ LivenessCheckState(Integer num, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : num, (i2 & 2) != 0 ? true : z2, null);
    }

    public /* synthetic */ LivenessCheckState(Integer num, boolean z2, DefaultConstructorMarker defaultConstructorMarker) {
        this(num, z2);
    }

    public Integer getInstructionId() {
        return this.instructionId;
    }

    /* JADX INFO: renamed from: isActionable, reason: from getter */
    public boolean getIsActionable() {
        return this.isActionable;
    }
}
