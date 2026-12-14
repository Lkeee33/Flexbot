package com.amazon.rabbit.android.motivation.tasks;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.motivation.data.TransporterMotivationStateMachineProvider;
import com.amazon.rabbit.android.motivation.data.model.TransporterMotivationalContentDataModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ValidateConditionsTaskHandlerContract.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/motivation/tasks/ValidateConditionsTaskHandlerContract;", "", "dataModel", "Lcom/amazon/rabbit/android/motivation/data/model/TransporterMotivationalContentDataModel;", TransporterMotivationStateMachineProvider.COMPETING_CONTENT, "", "<init>", "(Lcom/amazon/rabbit/android/motivation/data/model/TransporterMotivationalContentDataModel;Z)V", "getDataModel", "()Lcom/amazon/rabbit/android/motivation/data/model/TransporterMotivationalContentDataModel;", "getHasCompetingContent", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "RabbitTransporterMotivation-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ValidateConditionsTaskHandlerContract {
    private final TransporterMotivationalContentDataModel dataModel;
    private final boolean hasCompetingContent;

    public ValidateConditionsTaskHandlerContract(TransporterMotivationalContentDataModel dataModel, boolean z2) {
        Intrinsics.checkNotNullParameter(dataModel, "dataModel");
        this.dataModel = dataModel;
        this.hasCompetingContent = z2;
    }

    public static /* synthetic */ ValidateConditionsTaskHandlerContract copy$default(ValidateConditionsTaskHandlerContract validateConditionsTaskHandlerContract, TransporterMotivationalContentDataModel transporterMotivationalContentDataModel, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            transporterMotivationalContentDataModel = validateConditionsTaskHandlerContract.dataModel;
        }
        if ((i2 & 2) != 0) {
            z2 = validateConditionsTaskHandlerContract.hasCompetingContent;
        }
        return validateConditionsTaskHandlerContract.copy(transporterMotivationalContentDataModel, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TransporterMotivationalContentDataModel getDataModel() {
        return this.dataModel;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getHasCompetingContent() {
        return this.hasCompetingContent;
    }

    public final ValidateConditionsTaskHandlerContract copy(TransporterMotivationalContentDataModel dataModel, boolean hasCompetingContent) {
        Intrinsics.checkNotNullParameter(dataModel, "dataModel");
        return new ValidateConditionsTaskHandlerContract(dataModel, hasCompetingContent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ValidateConditionsTaskHandlerContract)) {
            return false;
        }
        ValidateConditionsTaskHandlerContract validateConditionsTaskHandlerContract = (ValidateConditionsTaskHandlerContract) other;
        return Intrinsics.areEqual(this.dataModel, validateConditionsTaskHandlerContract.dataModel) && this.hasCompetingContent == validateConditionsTaskHandlerContract.hasCompetingContent;
    }

    public final TransporterMotivationalContentDataModel getDataModel() {
        return this.dataModel;
    }

    public final boolean getHasCompetingContent() {
        return this.hasCompetingContent;
    }

    public int hashCode() {
        return Boolean.hashCode(this.hasCompetingContent) + (this.dataModel.hashCode() * 31);
    }

    public String toString() {
        return "ValidateConditionsTaskHandlerContract(dataModel=" + this.dataModel + ", hasCompetingContent=" + this.hasCompetingContent + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
