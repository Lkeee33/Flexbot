package com.amazon.rabbit.android.dvic.presentation.paperinspection;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PaperInspectionContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/paperinspection/PaperInspectionCommand;", "", "<init>", "()V", "UserConfirmed", "Lcom/amazon/rabbit/android/dvic/presentation/paperinspection/PaperInspectionCommand$UserConfirmed;", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PaperInspectionCommand {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: PaperInspectionContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/paperinspection/PaperInspectionCommand$UserConfirmed;", "Lcom/amazon/rabbit/android/dvic/presentation/paperinspection/PaperInspectionCommand;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UserConfirmed extends PaperInspectionCommand {
        public static final int $stable = 0;
        public static final UserConfirmed INSTANCE = new UserConfirmed();

        private UserConfirmed() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof UserConfirmed);
        }

        public int hashCode() {
            return -651995385;
        }

        public String toString() {
            return "UserConfirmed";
        }
    }

    private PaperInspectionCommand() {
    }

    public /* synthetic */ PaperInspectionCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
