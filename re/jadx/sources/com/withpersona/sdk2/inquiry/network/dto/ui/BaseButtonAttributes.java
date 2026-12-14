package com.withpersona.sdk2.inquiry.network.dto.ui;

import com.withpersona.sdk2.inquiry.network.dto.ui.components.Button;
import kotlin.Metadata;

/* JADX INFO: compiled from: BaseButtonAttributes.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lcom/withpersona/sdk2/inquiry/network/dto/ui/BaseButtonAttributes;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/UiComponentAttributes;", "network-inquiry_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface BaseButtonAttributes extends UiComponentAttributes {
    Button.ButtonType getButtonType();

    String getText();
}
