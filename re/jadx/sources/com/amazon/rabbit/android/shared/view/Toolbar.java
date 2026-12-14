package com.amazon.rabbit.android.shared.view;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.amazon.rds.icon.RDSIcon;
import io.reactivex.rxjava3.core.Observable;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Toolbar.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u001fR\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX¦\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0018\u0010\u000f\u001a\u00020\u0010X¦\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0011\"\u0004\b\u0012\u0010\u0013R \u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015X¦\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u001cX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/shared/view/Toolbar;", "Lcom/amazon/rabbit/android/shared/view/OptionsMenuLifecycleListener;", "title", "", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "helpOptions", "", "Lcom/amazon/rabbit/android/shared/view/Toolbar$HelpOption;", "getHelpOptions", "()Ljava/util/List;", "setHelpOptions", "(Ljava/util/List;)V", "isVisible", "", "()Z", "setVisible", "(Z)V", "flexAISupportClickListener", "Lkotlin/Function0;", "", "getFlexAISupportClickListener", "()Lkotlin/jvm/functions/Function0;", "setFlexAISupportClickListener", "(Lkotlin/jvm/functions/Function0;)V", "helpOptionSelections", "Lio/reactivex/rxjava3/core/Observable;", "getHelpOptionSelections", "()Lio/reactivex/rxjava3/core/Observable;", "HelpOption", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface Toolbar extends OptionsMenuLifecycleListener {

    /* JADX INFO: compiled from: Toolbar.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fB%\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/android/shared/view/Toolbar$HelpOption;", "", "tag", "", "title", "caption", "status", "Lcom/amazon/rabbit/android/shared/view/OptionStatus;", "pending", "disabled", "titleDrawableLeft", "", ExtendedNewsfeedRow.ICON, "Lcom/amazon/rds/icon/RDSIcon;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/shared/view/OptionStatus;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/amazon/rds/icon/RDSIcon;)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTag", "()Ljava/lang/String;", "getTitle", "getCaption", "getStatus", "()Lcom/amazon/rabbit/android/shared/view/OptionStatus;", "setStatus", "(Lcom/amazon/rabbit/android/shared/view/OptionStatus;)V", "getPending", "getDisabled", "getTitleDrawableLeft", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getIcon", "()Lcom/amazon/rds/icon/RDSIcon;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class HelpOption {
        public static final int $stable = 8;
        private final String caption;
        private final String disabled;
        private final RDSIcon icon;
        private final String pending;
        private OptionStatus status;
        private final String tag;
        private final String title;
        private final Integer titleDrawableLeft;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public HelpOption(String tag, String title, String str) {
            this(tag, title, str, OptionStatus.ENABLED, null, null, null, null);
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(title, "title");
        }

        public /* synthetic */ HelpOption(String str, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i2 & 4) != 0 ? null : str3);
        }

        public HelpOption(String tag, String title, String str, OptionStatus status, String str2, String str3, Integer num, RDSIcon rDSIcon) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(status, "status");
            this.tag = tag;
            this.title = title;
            this.caption = str;
            this.status = status;
            this.pending = str2;
            this.disabled = str3;
            this.titleDrawableLeft = num;
            this.icon = rDSIcon;
        }

        public /* synthetic */ HelpOption(String str, String str2, String str3, OptionStatus optionStatus, String str4, String str5, Integer num, RDSIcon rDSIcon, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, optionStatus, str4, str5, num, (i2 & 128) != 0 ? null : rDSIcon);
        }

        public final String getCaption() {
            return this.caption;
        }

        public final String getDisabled() {
            return this.disabled;
        }

        public final RDSIcon getIcon() {
            return this.icon;
        }

        public final String getPending() {
            return this.pending;
        }

        public final OptionStatus getStatus() {
            return this.status;
        }

        public final String getTag() {
            return this.tag;
        }

        public final String getTitle() {
            return this.title;
        }

        public final Integer getTitleDrawableLeft() {
            return this.titleDrawableLeft;
        }

        public final void setStatus(OptionStatus optionStatus) {
            Intrinsics.checkNotNullParameter(optionStatus, "<set-?>");
            this.status = optionStatus;
        }
    }

    Function0<Unit> getFlexAISupportClickListener();

    Observable<String> getHelpOptionSelections();

    List<HelpOption> getHelpOptions();

    String getTitle();

    boolean isVisible();

    void setFlexAISupportClickListener(Function0<Unit> function0);

    void setHelpOptions(List<HelpOption> list);

    void setTitle(String str);

    void setVisible(boolean z2);
}
