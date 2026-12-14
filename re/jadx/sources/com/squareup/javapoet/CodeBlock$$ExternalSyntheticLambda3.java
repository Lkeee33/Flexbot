package com.squareup.javapoet;

import java.util.function.Function;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class CodeBlock$$ExternalSyntheticLambda3 implements Function {
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        CodeBlock.Builder builder = ((CodeBlock.CodeBlockJoiner) obj).builder;
        builder.getClass();
        return new CodeBlock(builder);
    }
}
