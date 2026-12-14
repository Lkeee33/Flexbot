package com.amazon.rabbit.android.keyforbusiness.lockbox.genericdialog;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.geostudio.gateway.IncidentAbandonmentMetric;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GenericDialogContract.kt */
/* JADX INFO: loaded from: classes7.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/genericdialog/GenericDialogOutput;", "", "dialogOutput", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/genericdialog/GenericDialogOutput$DialogOutput;", "<init>", "(Lcom/amazon/rabbit/android/keyforbusiness/lockbox/genericdialog/GenericDialogOutput$DialogOutput;)V", "getDialogOutput", "()Lcom/amazon/rabbit/android/keyforbusiness/lockbox/genericdialog/GenericDialogOutput$DialogOutput;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "DialogOutput", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GenericDialogOutput {
    public static final int $stable = 0;
    private final DialogOutput dialogOutput;

    /* JADX INFO: compiled from: GenericDialogContract.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/genericdialog/GenericDialogOutput$DialogOutput;", "", "<init>", "(Ljava/lang/String;I)V", "PRIMARY_BUTTON_CLICKED", "SECONDARY_BUTTON_CLICKED", IncidentAbandonmentMetric.REASON_DISMISSED, "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum DialogOutput {
        PRIMARY_BUTTON_CLICKED,
        SECONDARY_BUTTON_CLICKED,
        DISMISSED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<DialogOutput> getEntries() {
            return $ENTRIES;
        }
    }

    public GenericDialogOutput(DialogOutput dialogOutput) {
        Intrinsics.checkNotNullParameter(dialogOutput, "dialogOutput");
        this.dialogOutput = dialogOutput;
    }

    public static /* synthetic */ GenericDialogOutput copy$default(GenericDialogOutput genericDialogOutput, DialogOutput dialogOutput, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            dialogOutput = genericDialogOutput.dialogOutput;
        }
        return genericDialogOutput.copy(dialogOutput);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DialogOutput getDialogOutput() {
        return this.dialogOutput;
    }

    public final GenericDialogOutput copy(DialogOutput dialogOutput) {
        Intrinsics.checkNotNullParameter(dialogOutput, "dialogOutput");
        return new GenericDialogOutput(dialogOutput);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GenericDialogOutput) && this.dialogOutput == ((GenericDialogOutput) other).dialogOutput;
    }

    public final DialogOutput getDialogOutput() {
        return this.dialogOutput;
    }

    public int hashCode() {
        return this.dialogOutput.hashCode();
    }

    public String toString() {
        return "GenericDialogOutput(dialogOutput=" + this.dialogOutput + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
