package com.amazon.rabbit.android.itinerary.acknowledgement;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class TransporterAcknowledgementDialog$$InjectAdapter extends Binding<TransporterAcknowledgementDialog> implements Provider<TransporterAcknowledgementDialog> {
    public TransporterAcknowledgementDialog$$InjectAdapter() {
        super("com.amazon.rabbit.android.itinerary.acknowledgement.TransporterAcknowledgementDialog", "members/com.amazon.rabbit.android.itinerary.acknowledgement.TransporterAcknowledgementDialog", false, TransporterAcknowledgementDialog.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public TransporterAcknowledgementDialog get() {
        return new TransporterAcknowledgementDialog();
    }
}
