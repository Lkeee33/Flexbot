package com.amazon.rabbit.issuecenter.view.screens;

import com.amazon.rabbit.issuecenter.view.viewmodel.StringKey;
import kotlin.Metadata;

/* JADX INFO: compiled from: QuestionnaireScreenBase.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/issuecenter/view/screens/QuestionnaireScreenBase;", "Lcom/amazon/rabbit/issuecenter/view/screens/IssueCenterScreen;", "getTitleStringKey", "Lcom/amazon/rabbit/issuecenter/view/viewmodel/StringKey;", "isStackable", "", "IssueCenter-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface QuestionnaireScreenBase extends IssueCenterScreen {

    /* JADX INFO: compiled from: QuestionnaireScreenBase.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static StringKey getTitleStringKey(QuestionnaireScreenBase questionnaireScreenBase) {
            return QuestionnaireScreenBase.super.getTitleStringKey();
        }

        @Deprecated
        public static IssueCenterScreen goBack(QuestionnaireScreenBase questionnaireScreenBase) {
            return QuestionnaireScreenBase.super.goBack();
        }

        @Deprecated
        public static boolean isStackable(QuestionnaireScreenBase questionnaireScreenBase) {
            return QuestionnaireScreenBase.super.isStackable();
        }
    }

    @Override // com.amazon.rabbit.issuecenter.view.screens.IssueCenterScreen
    default StringKey getTitleStringKey() {
        return StringKey.TITLE_REPORT_ISSUE;
    }

    @Override // com.amazon.rabbit.issuecenter.view.screens.IssueCenterScreen
    default boolean isStackable() {
        return false;
    }
}
