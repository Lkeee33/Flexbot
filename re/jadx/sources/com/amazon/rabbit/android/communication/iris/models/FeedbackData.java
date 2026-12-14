package com.amazon.rabbit.android.communication.iris.models;

import androidx.fragment.app.FragmentTransaction$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeedbackModels.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/models/FeedbackData;", "", "startAt", "", "sheets", "", "Lcom/amazon/rabbit/android/communication/iris/models/FeedbackSheet;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getStartAt", "()Ljava/lang/String;", "getSheets", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FeedbackData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("sheets")
    private final List<FeedbackSheet> sheets;

    @SerializedName("startAt")
    private final String startAt;

    /* JADX INFO: compiled from: FeedbackModels.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/models/FeedbackData$Companion;", "", "<init>", "()V", "empty", "Lcom/amazon/rabbit/android/communication/iris/models/FeedbackData;", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final FeedbackData empty() {
            return new FeedbackData("", CollectionsKt__CollectionsKt.emptyList());
        }
    }

    public FeedbackData(String startAt, List<FeedbackSheet> sheets) {
        Intrinsics.checkNotNullParameter(startAt, "startAt");
        Intrinsics.checkNotNullParameter(sheets, "sheets");
        this.startAt = startAt;
        this.sheets = sheets;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FeedbackData copy$default(FeedbackData feedbackData, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = feedbackData.startAt;
        }
        if ((i2 & 2) != 0) {
            list = feedbackData.sheets;
        }
        return feedbackData.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStartAt() {
        return this.startAt;
    }

    public final List<FeedbackSheet> component2() {
        return this.sheets;
    }

    public final FeedbackData copy(String startAt, List<FeedbackSheet> sheets) {
        Intrinsics.checkNotNullParameter(startAt, "startAt");
        Intrinsics.checkNotNullParameter(sheets, "sheets");
        return new FeedbackData(startAt, sheets);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeedbackData)) {
            return false;
        }
        FeedbackData feedbackData = (FeedbackData) other;
        return Intrinsics.areEqual(this.startAt, feedbackData.startAt) && Intrinsics.areEqual(this.sheets, feedbackData.sheets);
    }

    public final List<FeedbackSheet> getSheets() {
        return this.sheets;
    }

    public final String getStartAt() {
        return this.startAt;
    }

    public int hashCode() {
        return this.sheets.hashCode() + (this.startAt.hashCode() * 31);
    }

    public String toString() {
        return FragmentTransaction$$ExternalSyntheticOutline0.m("FeedbackData(startAt=", this.startAt, ", sheets=", CrashDetailKeys.CLOSED_PARENTHESIS, this.sheets);
    }
}
