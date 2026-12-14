package com.amazon.rabbit.android.presentation.biometrics.liveness;

import androidx.annotation.StringRes;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: LivenessCheckManager.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0010\u0011\u0012\u0013\u0014\u0015B#\b\u0004\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u0082\u0001\u0006\u0016\u0017\u0018\u0019\u001a\u001b¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/android/presentation/biometrics/liveness/LivenessCheckInstruction;", "", "instructionStringId", "", "metricString", "", "passingValue", "", "<init>", "(ILjava/lang/String;F)V", "getInstructionStringId", "()I", "getMetricString", "()Ljava/lang/String;", "getPassingValue", "()F", "TiltLeft", "TiltRight", "Straight", "Smile", "NoSmile", "EyesOpen", "Lcom/amazon/rabbit/android/presentation/biometrics/liveness/LivenessCheckInstruction$EyesOpen;", "Lcom/amazon/rabbit/android/presentation/biometrics/liveness/LivenessCheckInstruction$NoSmile;", "Lcom/amazon/rabbit/android/presentation/biometrics/liveness/LivenessCheckInstruction$Smile;", "Lcom/amazon/rabbit/android/presentation/biometrics/liveness/LivenessCheckInstruction$Straight;", "Lcom/amazon/rabbit/android/presentation/biometrics/liveness/LivenessCheckInstruction$TiltLeft;", "Lcom/amazon/rabbit/android/presentation/biometrics/liveness/LivenessCheckInstruction$TiltRight;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class LivenessCheckInstruction {
    public static final int $stable = 0;
    private final int instructionStringId;
    private final String metricString;
    private final float passingValue;

    /* JADX INFO: compiled from: LivenessCheckManager.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/biometrics/liveness/LivenessCheckInstruction$EyesOpen;", "Lcom/amazon/rabbit/android/presentation/biometrics/liveness/LivenessCheckInstruction;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class EyesOpen extends LivenessCheckInstruction {
        public static final int $stable = 0;
        public static final EyesOpen INSTANCE = new EyesOpen();

        private EyesOpen() {
            super(R.string.liveness_check_instruction_eyes_open, "eyesOpen", 0.5f, null);
        }
    }

    /* JADX INFO: compiled from: LivenessCheckManager.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/biometrics/liveness/LivenessCheckInstruction$NoSmile;", "Lcom/amazon/rabbit/android/presentation/biometrics/liveness/LivenessCheckInstruction;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class NoSmile extends LivenessCheckInstruction {
        public static final int $stable = 0;
        public static final NoSmile INSTANCE = new NoSmile();

        private NoSmile() {
            super(R.string.liveness_check_instruction_no_smile, "noSmile", 0.3f, null);
        }
    }

    /* JADX INFO: compiled from: LivenessCheckManager.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/biometrics/liveness/LivenessCheckInstruction$Smile;", "Lcom/amazon/rabbit/android/presentation/biometrics/liveness/LivenessCheckInstruction;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Smile extends LivenessCheckInstruction {
        public static final int $stable = 0;
        public static final Smile INSTANCE = new Smile();

        private Smile() {
            super(R.string.liveness_check_instruction_smile, "smile", 0.5f, null);
        }
    }

    /* JADX INFO: compiled from: LivenessCheckManager.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/biometrics/liveness/LivenessCheckInstruction$Straight;", "Lcom/amazon/rabbit/android/presentation/biometrics/liveness/LivenessCheckInstruction;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Straight extends LivenessCheckInstruction {
        public static final int $stable = 0;
        public static final Straight INSTANCE = new Straight();

        private Straight() {
            super(R.string.liveness_check_instruction_head_straight, "straight", 3.0f, null);
        }
    }

    /* JADX INFO: compiled from: LivenessCheckManager.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/biometrics/liveness/LivenessCheckInstruction$TiltLeft;", "Lcom/amazon/rabbit/android/presentation/biometrics/liveness/LivenessCheckInstruction;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class TiltLeft extends LivenessCheckInstruction {
        public static final int $stable = 0;
        public static final TiltLeft INSTANCE = new TiltLeft();

        private TiltLeft() {
            super(R.string.liveness_check_instruction_tilt_left, "tiltLeft", -10.0f, null);
        }
    }

    /* JADX INFO: compiled from: LivenessCheckManager.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/biometrics/liveness/LivenessCheckInstruction$TiltRight;", "Lcom/amazon/rabbit/android/presentation/biometrics/liveness/LivenessCheckInstruction;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class TiltRight extends LivenessCheckInstruction {
        public static final int $stable = 0;
        public static final TiltRight INSTANCE = new TiltRight();

        private TiltRight() {
            super(R.string.liveness_check_instruction_tilt_right, "tiltRight", 10.0f, null);
        }
    }

    private LivenessCheckInstruction(@StringRes int i2, String str, float f2) {
        this.instructionStringId = i2;
        this.metricString = str;
        this.passingValue = f2;
    }

    public /* synthetic */ LivenessCheckInstruction(int i2, String str, float f2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, str, f2);
    }

    public final int getInstructionStringId() {
        return this.instructionStringId;
    }

    public final String getMetricString() {
        return this.metricString;
    }

    public final float getPassingValue() {
        return this.passingValue;
    }
}
