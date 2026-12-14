package com.amazon.rabbit.android.instacheck.bric.reasonselect;

import com.amazon.rabbit.android.presentation.selectsingleoption.TextSelectSingleOption;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DetectEgregiousReasonSelectionContract.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/instacheck/bric/reasonselect/DetectEgregiousReasonSelectionContract;", "", "question", "", "reasonOptions", "", "Lcom/amazon/rabbit/android/presentation/selectsingleoption/TextSelectSingleOption;", "buttonText", "listener", "Lcom/amazon/rabbit/android/instacheck/bric/reasonselect/DetectEgregiousReasonSelectionListener;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/amazon/rabbit/android/instacheck/bric/reasonselect/DetectEgregiousReasonSelectionListener;)V", "getQuestion", "()Ljava/lang/String;", "getReasonOptions", "()Ljava/util/List;", "getButtonText", "getListener", "()Lcom/amazon/rabbit/android/instacheck/bric/reasonselect/DetectEgregiousReasonSelectionListener;", "RabbitAndroidInstaCheck_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DetectEgregiousReasonSelectionContract {
    private final String buttonText;
    private final DetectEgregiousReasonSelectionListener listener;
    private final String question;
    private final List<TextSelectSingleOption> reasonOptions;

    public DetectEgregiousReasonSelectionContract(String question, List<TextSelectSingleOption> reasonOptions, String buttonText, DetectEgregiousReasonSelectionListener detectEgregiousReasonSelectionListener) {
        Intrinsics.checkNotNullParameter(question, "question");
        Intrinsics.checkNotNullParameter(reasonOptions, "reasonOptions");
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        this.question = question;
        this.reasonOptions = reasonOptions;
        this.buttonText = buttonText;
        this.listener = detectEgregiousReasonSelectionListener;
    }

    public /* synthetic */ DetectEgregiousReasonSelectionContract(String str, List list, String str2, DetectEgregiousReasonSelectionListener detectEgregiousReasonSelectionListener, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, str2, (i2 & 8) != 0 ? null : detectEgregiousReasonSelectionListener);
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final DetectEgregiousReasonSelectionListener getListener() {
        return this.listener;
    }

    public final String getQuestion() {
        return this.question;
    }

    public final List<TextSelectSingleOption> getReasonOptions() {
        return this.reasonOptions;
    }
}
