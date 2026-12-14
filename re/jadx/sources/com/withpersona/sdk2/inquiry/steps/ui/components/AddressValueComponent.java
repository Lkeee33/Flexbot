package com.withpersona.sdk2.inquiry.steps.ui.components;

import com.squareup.workflow1.ui.TextController;
import com.withpersona.sdk2.inquiry.steps.ui.components.utils.TwoStateViewController;

/* JADX INFO: compiled from: AddressValueComponent.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface AddressValueComponent {
    TextController getTextControllerForAddressCity();

    TextController getTextControllerForAddressPostalCode();

    TextController getTextControllerForAddressStreet1();

    TextController getTextControllerForAddressStreet2();

    TextController getTextControllerForAddressSubdivision();

    /* JADX INFO: renamed from: isAddressFieldCollapsed */
    TwoStateViewController getIsAddressFieldCollapsed();

    InputAddressComponent updateAddressCity(String str);

    InputAddressComponent updateAddressPostalCode(String str);

    InputAddressComponent updateAddressStreet1(String str);

    InputAddressComponent updateAddressStreet2(String str);

    InputAddressComponent updateAddressSubdivision(String str);

    InputAddressComponent updateCollapsedState(Boolean bool);
}
