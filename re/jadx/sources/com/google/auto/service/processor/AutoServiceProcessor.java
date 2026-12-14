package com.google.auto.service.processor;

import com.google.common.collect.HashMultimap;
import javax.annotation.processing.AbstractProcessor;
import javax.annotation.processing.SupportedOptions;

/* JADX INFO: loaded from: classes12.dex */
@SupportedOptions({"debug", "verify"})
public class AutoServiceProcessor extends AbstractProcessor {
    public AutoServiceProcessor() {
        HashMultimap.create();
    }
}
