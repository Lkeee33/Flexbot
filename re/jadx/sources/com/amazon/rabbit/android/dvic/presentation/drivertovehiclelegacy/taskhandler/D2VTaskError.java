package com.amazon.rabbit.android.dvic.presentation.drivertovehiclelegacy.taskhandler;

import com.amazon.rabbit.breaks.business.rise.RiseTakeBreaksManagerAdapter;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: DriverToVehicleLinkTaskHandlerContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/taskhandler/D2VTaskError;", "", "message", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "TASK_INPUT_ERROR", "LINK_CREATION_FAILED", RiseTakeBreaksManagerAdapter.UNKNOWN_ERROR, "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum D2VTaskError {
    TASK_INPUT_ERROR("Input does not match requirement"),
    LINK_CREATION_FAILED("Failed to create valid D2V link"),
    UNKNOWN_ERROR("Unknown error");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String message;

    D2VTaskError(String str) {
        this.message = str;
    }

    public static EnumEntries<D2VTaskError> getEntries() {
        return $ENTRIES;
    }

    public final String getMessage() {
        return this.message;
    }
}
