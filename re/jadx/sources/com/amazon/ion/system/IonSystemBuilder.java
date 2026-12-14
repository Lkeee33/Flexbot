package com.amazon.ion.system;

import com.amazon.ion.IonCatalog;
import com.amazon.ion.IonSystem;
import com.amazon.ion.impl._Private_IonBinaryWriterBuilder;
import com.amazon.ion.impl._Private_Utils;
import com.amazon.ion.impl.lite._Private_LiteDomTrampoline;
import java.util.Objects;
import java.util.Optional;

/* JADX INFO: loaded from: classes24.dex */
public class IonSystemBuilder {
    private static final IonSystemBuilder STANDARD = new IonSystemBuilder();
    IonBinaryWriterBuilder binaryWriterBuilder;
    IonCatalog myCatalog;
    boolean myStreamCopyOptimized;
    IonReaderBuilder readerBuilder;
    IonTextWriterBuilder textWriterBuilder;

    public static final class Mutable extends IonSystemBuilder {
        private Mutable(IonSystemBuilder ionSystemBuilder) {
            super();
        }

        @Override // com.amazon.ion.system.IonSystemBuilder
        public IonSystemBuilder immutable() {
            return new IonSystemBuilder();
        }

        @Override // com.amazon.ion.system.IonSystemBuilder
        public IonSystemBuilder mutable() {
            return this;
        }

        @Override // com.amazon.ion.system.IonSystemBuilder
        public void mutationCheck() {
        }
    }

    private IonSystemBuilder() {
        this.myStreamCopyOptimized = false;
        this.textWriterBuilder = IonTextWriterBuilder.standard().withCharsetAscii();
        this.binaryWriterBuilder = IonBinaryWriterBuilder.standard();
        this.readerBuilder = IonReaderBuilder.standard();
    }

    private IonSystemBuilder(IonSystemBuilder ionSystemBuilder) {
        this.myStreamCopyOptimized = false;
        this.textWriterBuilder = IonTextWriterBuilder.standard().withCharsetAscii();
        this.binaryWriterBuilder = IonBinaryWriterBuilder.standard();
        this.readerBuilder = IonReaderBuilder.standard();
        this.myCatalog = ionSystemBuilder.myCatalog;
        this.myStreamCopyOptimized = ionSystemBuilder.myStreamCopyOptimized;
        this.textWriterBuilder = ionSystemBuilder.textWriterBuilder;
        this.binaryWriterBuilder = ionSystemBuilder.binaryWriterBuilder;
        this.readerBuilder = ionSystemBuilder.readerBuilder;
    }

    public static IonSystemBuilder standard() {
        return STANDARD;
    }

    public final IonSystem build() {
        IonCatalog ionCatalog = (IonCatalog) Optional.ofNullable(this.myCatalog).orElseGet(new IonSystemBuilder$$ExternalSyntheticLambda0());
        IonTextWriterBuilder ionTextWriterBuilderWithCatalog = this.textWriterBuilder.copy().withCatalog(ionCatalog);
        IonBinaryWriterBuilder ionBinaryWriterBuilderWithCatalog = this.binaryWriterBuilder.copy().withCatalog(ionCatalog);
        IonReaderBuilder ionReaderBuilderWithCatalog = this.readerBuilder.copy().withCatalog(ionCatalog);
        ionBinaryWriterBuilderWithCatalog.setStreamCopyOptimized(this.myStreamCopyOptimized);
        ionBinaryWriterBuilderWithCatalog.setInitialSymbolTable(_Private_Utils.systemSymtab(1));
        return _Private_LiteDomTrampoline.newLiteSystem(ionTextWriterBuilderWithCatalog, (_Private_IonBinaryWriterBuilder) ionBinaryWriterBuilderWithCatalog, ionReaderBuilderWithCatalog);
    }

    public final IonSystemBuilder copy() {
        return new Mutable();
    }

    public final IonCatalog getCatalog() {
        return this.myCatalog;
    }

    public final IonBinaryWriterBuilder getIonBinaryWriterBuilder() {
        return this.binaryWriterBuilder;
    }

    public final IonTextWriterBuilder getIonTextWriterBuilder() {
        return this.textWriterBuilder;
    }

    public final IonReaderBuilder getReaderBuilder() {
        return this.readerBuilder;
    }

    public IonSystemBuilder immutable() {
        return this;
    }

    public final boolean isStreamCopyOptimized() {
        return this.myStreamCopyOptimized;
    }

    public IonSystemBuilder mutable() {
        return copy();
    }

    public void mutationCheck() {
        throw new UnsupportedOperationException("This builder is immutable");
    }

    public final void setCatalog(IonCatalog ionCatalog) {
        mutationCheck();
        this.myCatalog = ionCatalog;
    }

    public final void setIonBinaryWriterBuilder(IonBinaryWriterBuilder ionBinaryWriterBuilder) {
        mutationCheck();
        Objects.requireNonNull(ionBinaryWriterBuilder);
        this.binaryWriterBuilder = ionBinaryWriterBuilder;
    }

    public final void setIonTextWriterBuilder(IonTextWriterBuilder ionTextWriterBuilder) {
        mutationCheck();
        Objects.requireNonNull(ionTextWriterBuilder);
        this.textWriterBuilder = ionTextWriterBuilder;
    }

    public final void setReaderBuilder(IonReaderBuilder ionReaderBuilder) {
        mutationCheck();
        Objects.requireNonNull(ionReaderBuilder);
        this.readerBuilder = ionReaderBuilder;
    }

    public final void setStreamCopyOptimized(boolean z2) {
        mutationCheck();
        this.myStreamCopyOptimized = z2;
    }

    public final IonSystemBuilder withCatalog(IonCatalog ionCatalog) {
        IonSystemBuilder ionSystemBuilderMutable = mutable();
        ionSystemBuilderMutable.setCatalog(ionCatalog);
        return ionSystemBuilderMutable;
    }

    public final IonSystemBuilder withIonBinaryWriterBuilder(IonBinaryWriterBuilder ionBinaryWriterBuilder) {
        IonSystemBuilder ionSystemBuilderMutable = mutable();
        ionSystemBuilderMutable.setIonBinaryWriterBuilder(ionBinaryWriterBuilder);
        return ionSystemBuilderMutable;
    }

    public final IonSystemBuilder withIonTextWriterBuilder(IonTextWriterBuilder ionTextWriterBuilder) {
        IonSystemBuilder ionSystemBuilderMutable = mutable();
        ionSystemBuilderMutable.setIonTextWriterBuilder(ionTextWriterBuilder);
        return ionSystemBuilderMutable;
    }

    public final IonSystemBuilder withReaderBuilder(IonReaderBuilder ionReaderBuilder) {
        IonSystemBuilder ionSystemBuilderMutable = mutable();
        ionSystemBuilderMutable.setReaderBuilder(ionReaderBuilder);
        return ionSystemBuilderMutable;
    }

    public final IonSystemBuilder withStreamCopyOptimized(boolean z2) {
        IonSystemBuilder ionSystemBuilderMutable = mutable();
        ionSystemBuilderMutable.setStreamCopyOptimized(z2);
        return ionSystemBuilderMutable;
    }
}
