package com.amazon.rabbit.android.presentation.presentinstructions;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PresentInstructionsContract.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001#B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\u001b\u001a\u0002H!\"\u0006\b\u0000\u0010!\u0018\u0001H\u0086\b¢\u0006\u0002\u0010\"R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u0006$"}, d2 = {"Lcom/amazon/rabbit/android/presentation/presentinstructions/PresentInstructionsContract;", "", "title", "", "instructions", "", "Lcom/amazon/rabbit/android/presentation/presentinstructions/Instruction;", "primaryButtonText", "secondaryButtonText", "childContractType", "Lcom/amazon/rabbit/android/presentation/presentinstructions/PresentInstructionsChildContractType;", "childContract", "Lcom/google/gson/JsonElement;", "metricValues", "Lcom/amazon/rabbit/android/presentation/presentinstructions/MetricValues;", "instructionType", "Lcom/amazon/rabbit/android/presentation/presentinstructions/PresentInstructionType;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/presentation/presentinstructions/PresentInstructionsChildContractType;Lcom/google/gson/JsonElement;Lcom/amazon/rabbit/android/presentation/presentinstructions/MetricValues;Lcom/amazon/rabbit/android/presentation/presentinstructions/PresentInstructionType;)V", "getTitle", "()Ljava/lang/String;", "getInstructions", "()Ljava/util/List;", "getPrimaryButtonText", "getSecondaryButtonText", "getChildContractType", "()Lcom/amazon/rabbit/android/presentation/presentinstructions/PresentInstructionsChildContractType;", "getChildContract", "()Lcom/google/gson/JsonElement;", "getMetricValues", "()Lcom/amazon/rabbit/android/presentation/presentinstructions/MetricValues;", "getInstructionType", "()Lcom/amazon/rabbit/android/presentation/presentinstructions/PresentInstructionType;", ExifInterface.GPS_DIRECTION_TRUE, "()Ljava/lang/Object;", "Companion", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PresentInstructionsContract {
    private final JsonElement childContract;
    private final PresentInstructionsChildContractType childContractType;
    private final PresentInstructionType instructionType;
    private final List<Instruction> instructions;
    private final MetricValues metricValues;
    private final String primaryButtonText;
    private final String secondaryButtonText;
    private final String title;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Gson gson = new Gson();

    /* JADX INFO: compiled from: PresentInstructionsContract.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/presentinstructions/PresentInstructionsContract$Companion;", "", "<init>", "()V", "gson", "Lcom/google/gson/Gson;", "getGson", "()Lcom/google/gson/Gson;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Gson getGson() {
            return PresentInstructionsContract.gson;
        }
    }

    public PresentInstructionsContract(String title, List<Instruction> list, String str, String str2, PresentInstructionsChildContractType presentInstructionsChildContractType, JsonElement jsonElement, MetricValues metricValues, PresentInstructionType presentInstructionType) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.title = title;
        this.instructions = list;
        this.primaryButtonText = str;
        this.secondaryButtonText = str2;
        this.childContractType = presentInstructionsChildContractType;
        this.childContract = jsonElement;
        this.metricValues = metricValues;
        this.instructionType = presentInstructionType;
    }

    public /* synthetic */ PresentInstructionsContract(String str, List list, String str2, String str3, PresentInstructionsChildContractType presentInstructionsChildContractType, JsonElement jsonElement, MetricValues metricValues, PresentInstructionType presentInstructionType, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, str2, str3, presentInstructionsChildContractType, jsonElement, (i2 & 64) != 0 ? null : metricValues, presentInstructionType);
    }

    public final JsonElement getChildContract() {
        return this.childContract;
    }

    /* JADX INFO: renamed from: getChildContract, reason: collision with other method in class */
    public final /* synthetic */ <T> T m17948getChildContract() {
        Gson gson2 = INSTANCE.getGson();
        JsonElement childContract = getChildContract();
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        return (T) gson2.fromJson(childContract, (Class) Object.class);
    }

    public final PresentInstructionsChildContractType getChildContractType() {
        return this.childContractType;
    }

    public final PresentInstructionType getInstructionType() {
        return this.instructionType;
    }

    public final List<Instruction> getInstructions() {
        return this.instructions;
    }

    public final MetricValues getMetricValues() {
        return this.metricValues;
    }

    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    public final String getSecondaryButtonText() {
        return this.secondaryButtonText;
    }

    public final String getTitle() {
        return this.title;
    }
}
