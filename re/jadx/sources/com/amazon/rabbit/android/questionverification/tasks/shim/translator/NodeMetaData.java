package com.amazon.rabbit.android.questionverification.tasks.shim.translator;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ItemVerificationShimTranslationModels.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\b\u0082\u0001\u0002\u000b\f¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/questionverification/tasks/shim/translator/NodeMetaData;", "", "<init>", "()V", "infoDataKeys", "", "", "getInfoDataKeys", "()Ljava/util/List;", "imageTags", "getImageTags", "Lcom/amazon/rabbit/android/questionverification/tasks/shim/translator/QuestionNodeMetaData;", "Lcom/amazon/rabbit/android/questionverification/tasks/shim/translator/TerminalNodeMetaData;", "RabbitAndroidQuestionVerification_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class NodeMetaData {
    private NodeMetaData() {
    }

    public /* synthetic */ NodeMetaData(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract List<String> getImageTags();

    public abstract List<String> getInfoDataKeys();
}
