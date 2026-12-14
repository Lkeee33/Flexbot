package com.amazon.rabbit.issuecenter.view.screens;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Modifier;
import com.amazon.rabbit.issuecenter.view.viewmodel.StringKey;
import com.amazon.rabbit.lapin.metric.LapinMetric;
import kotlin.Metadata;

/* JADX INFO: compiled from: IssueCenterScreen.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0000H\u0016J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\bH&J\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH'¢\u0006\u0002\u0010\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/issuecenter/view/screens/IssueCenterScreen;", "", "isStackable", "", "goBack", "getTitleStringKey", "Lcom/amazon/rabbit/issuecenter/view/viewmodel/StringKey;", "getPageMetric", "Lcom/amazon/rabbit/lapin/metric/LapinMetric;", "Content", "", "modifier", "Landroidx/compose/ui/Modifier;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "IssueCenter-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IssueCenterScreen {

    /* JADX INFO: compiled from: IssueCenterScreen.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static StringKey getTitleStringKey(IssueCenterScreen issueCenterScreen) {
            return IssueCenterScreen.super.getTitleStringKey();
        }

        @Deprecated
        public static IssueCenterScreen goBack(IssueCenterScreen issueCenterScreen) {
            return IssueCenterScreen.super.goBack();
        }

        @Deprecated
        public static boolean isStackable(IssueCenterScreen issueCenterScreen) {
            return IssueCenterScreen.super.isStackable();
        }
    }

    @FunctionKeyMeta(endOffset = 504, key = -1375793547, startOffset = 473)
    @Composable
    void Content(Modifier modifier, Composer composer, int i2);

    LapinMetric getPageMetric();

    default StringKey getTitleStringKey() {
        return StringKey.TITLE;
    }

    default IssueCenterScreen goBack() {
        return null;
    }

    default boolean isStackable() {
        return true;
    }
}
