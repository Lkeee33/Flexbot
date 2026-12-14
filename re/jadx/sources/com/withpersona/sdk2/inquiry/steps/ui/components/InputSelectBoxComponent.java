package com.withpersona.sdk2.inquiry.steps.ui.components;

import com.withpersona.sdk2.inquiry.network.dto.ui.InputSelectBoxComponentStyle;
import com.withpersona.sdk2.inquiry.network.dto.ui.components.RemoteImage;
import java.util.List;

/* JADX INFO: compiled from: InputSelectBoxComponent.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface InputSelectBoxComponent {
    static /* synthetic */ RemoteImage access$getLeadingImageTemplate$jd(InputSelectBoxComponent inputSelectBoxComponent) {
        inputSelectBoxComponent.getClass();
        return null;
    }

    boolean getCanSelectMultipleValues();

    String getLabel();

    default RemoteImage getLeadingImageTemplate() {
        return null;
    }

    List<Option> getOptions();

    List<Option> getSelectedOptions();

    InputSelectBoxComponentStyle getStyles();
}
