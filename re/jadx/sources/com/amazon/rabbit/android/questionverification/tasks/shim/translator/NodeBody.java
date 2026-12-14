package com.amazon.rabbit.android.questionverification.tasks.shim.translator;

import com.amazon.accesspointdx.common.constants.MetricsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ItemVerificationShimTranslationModels.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/questionverification/tasks/shim/translator/NodeBody;", "", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", MetricsConstants.DESCRIPTION, "getDescription", "Lcom/amazon/rabbit/android/questionverification/tasks/shim/translator/QuestionNodeBody;", "Lcom/amazon/rabbit/android/questionverification/tasks/shim/translator/TerminalNodeBody;", "RabbitAndroidQuestionVerification_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class NodeBody {
    private NodeBody() {
    }

    public /* synthetic */ NodeBody(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract String getDescription();

    public abstract String getTitle();
}
