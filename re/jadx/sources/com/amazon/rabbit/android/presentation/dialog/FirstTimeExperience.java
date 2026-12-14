package com.amazon.rabbit.android.presentation.dialog;

import com.amazon.rabbit.android.shared.resources.StringsProvider;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: FirstTimeExperience.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\bH\u0016R\u0012\u0010\t\u001a\u00020\nX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0012\u0010\r\u001a\u00020\nX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\f¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/dialog/FirstTimeExperience;", "", "carouselItems", "", "Lcom/amazon/rabbit/android/presentation/dialog/CarouselItem;", "stringsProvider", "Lcom/amazon/rabbit/android/shared/resources/StringsProvider;", "hideCloseButton", "", "sharedPrefKey", "", "getSharedPrefKey", "()Ljava/lang/String;", "dialogType", "getDialogType", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface FirstTimeExperience {

    /* JADX INFO: compiled from: FirstTimeExperience.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static boolean hideCloseButton(FirstTimeExperience firstTimeExperience) {
            return FirstTimeExperience.super.hideCloseButton();
        }
    }

    List<CarouselItem> carouselItems(StringsProvider stringsProvider);

    String getDialogType();

    String getSharedPrefKey();

    default boolean hideCloseButton() {
        return false;
    }
}
