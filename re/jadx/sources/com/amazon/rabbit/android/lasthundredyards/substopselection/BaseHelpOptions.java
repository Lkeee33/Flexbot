package com.amazon.rabbit.android.lasthundredyards.substopselection;

import kotlin.Metadata;

/* JADX INFO: compiled from: SubstopSelectionRouter.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/substopselection/BaseHelpOptions;", "", "<init>", "()V", "CALL_CUSTOMER_OPTION_TAG", "", "TEXT_CUSTOMER_OPTION_TAG", "CALL_DISPATCHER_OPTION_TAG", "RETURNS_OPTION_TAG", "UNDELIVERABLE_OPTION_TAG", "UNPICKUPABLE_OPTION_TAG", "LastHundredYardsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BaseHelpOptions {
    public static final String CALL_CUSTOMER_OPTION_TAG = "CallCustomer";
    public static final String CALL_DISPATCHER_OPTION_TAG = "CallDispatcher";
    public static final BaseHelpOptions INSTANCE = new BaseHelpOptions();
    public static final String RETURNS_OPTION_TAG = "Returns";
    public static final String TEXT_CUSTOMER_OPTION_TAG = "TextCustomer";
    public static final String UNDELIVERABLE_OPTION_TAG = "Undeliverable";
    public static final String UNPICKUPABLE_OPTION_TAG = "Unpickupable";

    private BaseHelpOptions() {
    }
}
