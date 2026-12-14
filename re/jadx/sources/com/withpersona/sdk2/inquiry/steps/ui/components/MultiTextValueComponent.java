package com.withpersona.sdk2.inquiry.steps.ui.components;

import com.google.android.play.core.appupdate.internal.zzo;
import com.withpersona.sdk2.inquiry.steps.ui.components.UiComponent;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: MultiTextValueComponent.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface MultiTextValueComponent<T extends UiComponent> {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final String optionDelimiter = "\n";

    /* JADX INFO: compiled from: MultiTextValueComponent.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/withpersona/sdk2/inquiry/steps/ui/components/MultiTextValueComponent$Companion;", "", "<init>", "()V", "optionDelimiter", "", "ui-step-renderer_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String optionDelimiter = "\n";

        private Companion() {
        }
    }

    zzo getSelectedOptionsController();

    T update(List<Option> list);
}
