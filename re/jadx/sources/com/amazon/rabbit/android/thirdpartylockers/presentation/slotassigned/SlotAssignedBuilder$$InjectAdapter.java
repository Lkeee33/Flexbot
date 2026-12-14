package com.amazon.rabbit.android.thirdpartylockers.presentation.slotassigned;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes12.dex */
public final class SlotAssignedBuilder$$InjectAdapter extends Binding<SlotAssignedBuilder> implements Provider<SlotAssignedBuilder> {
    public SlotAssignedBuilder$$InjectAdapter() {
        super("com.amazon.rabbit.android.thirdpartylockers.presentation.slotassigned.SlotAssignedBuilder", "members/com.amazon.rabbit.android.thirdpartylockers.presentation.slotassigned.SlotAssignedBuilder", false, SlotAssignedBuilder.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public SlotAssignedBuilder get() {
        return new SlotAssignedBuilder();
    }
}
