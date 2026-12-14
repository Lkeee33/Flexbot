package com.squareup.workflow1;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import okio.ByteString;

/* JADX INFO: compiled from: Snapshot.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class Snapshot$Companion$of$2 extends Lambda implements Function0<ByteString> {
    public final /* synthetic */ ByteString $byteString;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Snapshot$Companion$of$2(ByteString byteString) {
        super(0);
        this.$byteString = byteString;
    }

    @Override // kotlin.jvm.functions.Function0
    public final ByteString invoke() {
        return this.$byteString;
    }
}
