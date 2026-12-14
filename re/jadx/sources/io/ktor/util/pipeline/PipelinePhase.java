package io.ktor.util.pipeline;

import a.G$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PipelinePhase.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class PipelinePhase {
    public final String name;

    public PipelinePhase(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
    }

    public final String toString() {
        return G$$ExternalSyntheticOutline0.m(new StringBuilder("Phase('"), this.name, "')");
    }
}
