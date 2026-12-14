package com.amazon.ion.system;

import com.amazon.ion.IonCatalog;
import com.amazon.ion.SymbolTable;
import com.amazon.ion.impl._Private_IonBinaryWriterBuilder;

/* JADX INFO: loaded from: classes24.dex */
public abstract class IonBinaryWriterBuilder extends IonWriterBuilderBase<IonBinaryWriterBuilder> {
    private boolean myStreamCopyOptimized;

    public IonBinaryWriterBuilder() {
    }

    public IonBinaryWriterBuilder(IonBinaryWriterBuilder ionBinaryWriterBuilder) {
        super(ionBinaryWriterBuilder);
        this.myStreamCopyOptimized = ionBinaryWriterBuilder.myStreamCopyOptimized;
    }

    public static IonBinaryWriterBuilder standard() {
        return _Private_IonBinaryWriterBuilder.standard();
    }

    @Override // com.amazon.ion.system.IonWriterBuilderBase
    public abstract IonBinaryWriterBuilder copy();

    @Override // com.amazon.ion.system.IonWriterBuilder
    public IonWriterBuilder.InitialIvmHandling getInitialIvmHandling() {
        return IonWriterBuilder.InitialIvmHandling.ENSURE;
    }

    public abstract SymbolTable getInitialSymbolTable();

    @Override // com.amazon.ion.system.IonWriterBuilder
    public IonWriterBuilder.IvmMinimizing getIvmMinimizing() {
        return null;
    }

    @Override // com.amazon.ion.system.IonWriterBuilderBase
    public abstract IonBinaryWriterBuilder immutable();

    public boolean isStreamCopyOptimized() {
        return this.myStreamCopyOptimized;
    }

    @Override // com.amazon.ion.system.IonWriterBuilderBase
    public abstract IonBinaryWriterBuilder mutable();

    @Override // com.amazon.ion.system.IonWriterBuilderBase
    public /* bridge */ /* synthetic */ void setCatalog(IonCatalog ionCatalog) {
        super.setCatalog(ionCatalog);
    }

    @Override // com.amazon.ion.system.IonWriterBuilderBase
    public /* bridge */ /* synthetic */ void setImports(SymbolTable[] symbolTableArr) {
        super.setImports(symbolTableArr);
    }

    public abstract void setInitialSymbolTable(SymbolTable symbolTable);

    public abstract void setIsFloatBinary32Enabled(boolean z2);

    public abstract void setLocalSymbolTableAppendEnabled(boolean z2);

    public void setStreamCopyOptimized(boolean z2) {
        mutationCheck();
        this.myStreamCopyOptimized = z2;
    }

    public abstract IonBinaryWriterBuilder withAutoFlushEnabled(boolean z2);

    public abstract IonBinaryWriterBuilder withBlockSize(int i2);

    @Override // com.amazon.ion.system.IonWriterBuilderBase
    public final IonBinaryWriterBuilder withCatalog(IonCatalog ionCatalog) {
        return (IonBinaryWriterBuilder) super.withCatalog(ionCatalog);
    }

    public abstract IonBinaryWriterBuilder withFloatBinary32Disabled();

    public abstract IonBinaryWriterBuilder withFloatBinary32Enabled();

    @Override // com.amazon.ion.system.IonWriterBuilderBase
    public final IonBinaryWriterBuilder withImports(SymbolTable... symbolTableArr) {
        return (IonBinaryWriterBuilder) super.withImports(symbolTableArr);
    }

    public abstract IonBinaryWriterBuilder withInitialSymbolTable(SymbolTable symbolTable);

    public abstract IonBinaryWriterBuilder withLocalSymbolTableAppendDisabled();

    public abstract IonBinaryWriterBuilder withLocalSymbolTableAppendEnabled();

    public final IonBinaryWriterBuilder withStreamCopyOptimized(boolean z2) {
        IonBinaryWriterBuilder ionBinaryWriterBuilderMutable = mutable();
        ionBinaryWriterBuilderMutable.setStreamCopyOptimized(z2);
        return ionBinaryWriterBuilderMutable;
    }
}
