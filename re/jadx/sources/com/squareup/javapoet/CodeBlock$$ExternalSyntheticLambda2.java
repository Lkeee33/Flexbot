package com.squareup.javapoet;

import java.util.function.BinaryOperator;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class CodeBlock$$ExternalSyntheticLambda2 implements BinaryOperator {
    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        CodeBlock.CodeBlockJoiner codeBlockJoiner = (CodeBlock.CodeBlockJoiner) obj;
        codeBlockJoiner.getClass();
        CodeBlock.Builder builder = ((CodeBlock.CodeBlockJoiner) obj2).builder;
        builder.getClass();
        CodeBlock codeBlock = new CodeBlock(builder);
        if (!codeBlock.formatParts.isEmpty()) {
            codeBlockJoiner.add(codeBlock);
        }
        return codeBlockJoiner;
    }
}
