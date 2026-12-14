package com.amazon.rabbit.android.presentation.selectsingleoption;

import com.amazon.rabbit.android.presentation.widget.RabbitRadioListItem;
import kotlin.Metadata;

/* JADX INFO: compiled from: SelectSingleOption.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u000e\u001a\u00020\u000fH&R\u0012\u0010\u0002\u001a\u00020\u0001X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0012\u0010\u0005\u001a\u00020\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0012\u0010\t\u001a\u00020\nX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u000bR\u0012\u0010\f\u001a\u00020\nX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000b¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOption;", "", "option", "getOption", "()Ljava/lang/Object;", "title", "", "getTitle", "()Ljava/lang/String;", "isVisible", "", "()Z", "pauseOnSelection", "getPauseOnSelection", "toRadioListItem", "Lcom/amazon/rabbit/android/presentation/widget/RabbitRadioListItem;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SelectSingleOption {
    Object getOption();

    boolean getPauseOnSelection();

    String getTitle();

    boolean isVisible();

    RabbitRadioListItem toRadioListItem();
}
