package com.squareup.javapoet;

import java.util.LinkedHashMap;
import java.util.function.Consumer;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class CodeWriter$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ CodeWriter f$0;

    public /* synthetic */ CodeWriter$$ExternalSyntheticLambda0(CodeWriter codeWriter) {
        this.f$0 = codeWriter;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        CodeWriter.Multiset<String> multiset = this.f$0.currentTypeVariables;
        String str = ((TypeVariableName) obj).name;
        LinkedHashMap linkedHashMap = multiset.map;
        int iIntValue = ((Integer) linkedHashMap.getOrDefault(str, 0)).intValue();
        if (iIntValue != 0) {
            linkedHashMap.put(str, Integer.valueOf(iIntValue - 1));
            return;
        }
        throw new IllegalStateException(((Object) str) + " is not in the multiset");
    }
}
