package com.scandit.datacapture.core.common.feedback;

import com.scandit.datacapture.core.R$raw;
import kotlin.jvm.JvmStatic;

/* JADX INFO: loaded from: classes19.dex */
public abstract class Sound {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    @JvmStatic
    public static final Sound defaultSound() {
        Companion.getClass();
        return new ResourceSound(R$raw.sc_beep);
    }
}
