package com.google.firebase.components;

import com.amazon.geostudiogam.model.AddressSuggestion$$ExternalSyntheticOutline1;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
public interface ComponentRegistrarProcessor {
    public static final ComponentRegistrarProcessor NOOP = new AddressSuggestion$$ExternalSyntheticOutline1();

    List<Component<?>> processRegistrar(ComponentRegistrar componentRegistrar);
}
