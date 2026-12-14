package com.amazon.ion.impl;

import com.amazon.ion.IonBinaryWriter;
import com.amazon.ion.IonCatalog;
import com.amazon.ion.IonException;
import com.amazon.ion.IonWriter;
import com.amazon.ion.SubstituteSymbolTableException;
import com.amazon.ion.SymbolTable;
import com.amazon.ion.ValueFactory;
import com.amazon.ion.impl.bin._Private_IonManagedBinaryWriterBuilder;
import com.amazon.ion.system.IonBinaryWriterBuilder;
import com.amazon.ion.system.IonSystemBuilder;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes24.dex */
public class _Private_IonBinaryWriterBuilder extends IonBinaryWriterBuilder {
    private final _Private_IonManagedBinaryWriterBuilder myBinaryWriterBuilder;
    private SymbolTable myInitialSymbolTable;
    private ValueFactory mySymtabValueFactory;

    public static final class Mutable extends _Private_IonBinaryWriterBuilder {
        private Mutable() {
            super();
        }

        private Mutable(_Private_IonBinaryWriterBuilder _private_ionbinarywriterbuilder) {
            super();
        }

        @Override // com.amazon.ion.impl._Private_IonBinaryWriterBuilder, com.amazon.ion.system.IonBinaryWriterBuilder, com.amazon.ion.system.IonWriterBuilderBase
        public /* bridge */ /* synthetic */ IonBinaryWriterBuilder copy() {
            return copy();
        }

        @Override // com.amazon.ion.impl._Private_IonBinaryWriterBuilder, com.amazon.ion.system.IonBinaryWriterBuilder, com.amazon.ion.system.IonWriterBuilderBase
        public _Private_IonBinaryWriterBuilder immutable() {
            return new _Private_IonBinaryWriterBuilder();
        }

        @Override // com.amazon.ion.impl._Private_IonBinaryWriterBuilder, com.amazon.ion.system.IonBinaryWriterBuilder, com.amazon.ion.system.IonWriterBuilderBase
        public _Private_IonBinaryWriterBuilder mutable() {
            return this;
        }

        @Override // com.amazon.ion.system.IonWriterBuilderBase
        public void mutationCheck() {
        }

        @Override // com.amazon.ion.impl._Private_IonBinaryWriterBuilder, com.amazon.ion.system.IonBinaryWriterBuilder
        public /* bridge */ /* synthetic */ IonBinaryWriterBuilder withAutoFlushEnabled(boolean z2) {
            return super.withAutoFlushEnabled(z2);
        }

        @Override // com.amazon.ion.impl._Private_IonBinaryWriterBuilder, com.amazon.ion.system.IonBinaryWriterBuilder
        public /* bridge */ /* synthetic */ IonBinaryWriterBuilder withBlockSize(int i2) {
            return super.withBlockSize(i2);
        }

        @Override // com.amazon.ion.impl._Private_IonBinaryWriterBuilder, com.amazon.ion.system.IonBinaryWriterBuilder
        public /* bridge */ /* synthetic */ IonBinaryWriterBuilder withFloatBinary32Disabled() {
            return super.withFloatBinary32Disabled();
        }

        @Override // com.amazon.ion.impl._Private_IonBinaryWriterBuilder, com.amazon.ion.system.IonBinaryWriterBuilder
        public /* bridge */ /* synthetic */ IonBinaryWriterBuilder withFloatBinary32Enabled() {
            return super.withFloatBinary32Enabled();
        }

        @Override // com.amazon.ion.impl._Private_IonBinaryWriterBuilder, com.amazon.ion.system.IonBinaryWriterBuilder
        public /* bridge */ /* synthetic */ IonBinaryWriterBuilder withInitialSymbolTable(SymbolTable symbolTable) {
            return super.withInitialSymbolTable(symbolTable);
        }

        @Override // com.amazon.ion.impl._Private_IonBinaryWriterBuilder, com.amazon.ion.system.IonBinaryWriterBuilder
        public /* bridge */ /* synthetic */ IonBinaryWriterBuilder withLocalSymbolTableAppendDisabled() {
            return super.withLocalSymbolTableAppendDisabled();
        }

        @Override // com.amazon.ion.impl._Private_IonBinaryWriterBuilder, com.amazon.ion.system.IonBinaryWriterBuilder
        public /* bridge */ /* synthetic */ IonBinaryWriterBuilder withLocalSymbolTableAppendEnabled() {
            return super.withLocalSymbolTableAppendEnabled();
        }
    }

    private _Private_IonBinaryWriterBuilder() {
        this.myBinaryWriterBuilder = _Private_IonManagedBinaryWriterBuilder.create(_Private_IonManagedBinaryWriterBuilder.AllocatorMode.POOLED).withPaddedLengthPreallocation(1);
    }

    private _Private_IonBinaryWriterBuilder(_Private_IonBinaryWriterBuilder _private_ionbinarywriterbuilder) {
        super(_private_ionbinarywriterbuilder);
        this.mySymtabValueFactory = _private_ionbinarywriterbuilder.mySymtabValueFactory;
        this.myInitialSymbolTable = _private_ionbinarywriterbuilder.myInitialSymbolTable;
        this.myBinaryWriterBuilder = _private_ionbinarywriterbuilder.myBinaryWriterBuilder.copy();
    }

    private IonWriterSystemBinary buildSystemWriter(OutputStream outputStream) {
        return new IonWriterSystemBinary(this.myInitialSymbolTable.getSystemSymbolTable(), outputStream, false, true);
    }

    private _Private_IonBinaryWriterBuilder fillDefaults() {
        _Private_IonBinaryWriterBuilder _private_ionbinarywriterbuilderCopy = copy();
        if (_private_ionbinarywriterbuilderCopy.getSymtabValueFactory() == null) {
            _private_ionbinarywriterbuilderCopy.setSymtabValueFactory(IonSystemBuilder.standard().build());
        }
        return _private_ionbinarywriterbuilderCopy.immutable();
    }

    private _Private_IonBinaryWriterBuilder fillLegacyDefaults() {
        _Private_IonBinaryWriterBuilder _private_ionbinarywriterbuilderCopy = copy();
        if (_private_ionbinarywriterbuilderCopy.getSymtabValueFactory() == null) {
            _private_ionbinarywriterbuilderCopy.setSymtabValueFactory(IonSystemBuilder.standard().build());
        }
        SymbolTable initialSymbolTable = _private_ionbinarywriterbuilderCopy.getInitialSymbolTable();
        if (initialSymbolTable == null) {
            _private_ionbinarywriterbuilderCopy.setInitialSymbolTable(_Private_Utils.initialSymtab(LocalSymbolTable.DEFAULT_LST_FACTORY, _Private_Utils.systemSymtab(1), _private_ionbinarywriterbuilderCopy.getImports()));
        } else if (initialSymbolTable.isSystemTable()) {
            _private_ionbinarywriterbuilderCopy.setInitialSymbolTable(_Private_Utils.initialSymtab(LocalSymbolTable.DEFAULT_LST_FACTORY, initialSymbolTable, _private_ionbinarywriterbuilderCopy.getImports()));
        }
        return _private_ionbinarywriterbuilderCopy.immutable();
    }

    public static _Private_IonBinaryWriterBuilder standard() {
        return new Mutable();
    }

    @Override // com.amazon.ion.system.IonWriterBuilder
    public final IonWriter build(OutputStream outputStream) {
        try {
            return fillDefaults().myBinaryWriterBuilder.newWriter(outputStream);
        } catch (IOException e2) {
            throw new IonException("I/O Error", e2);
        }
    }

    public SymbolTable buildContextSymbolTable() {
        return this.myInitialSymbolTable.isReadOnly() ? this.myInitialSymbolTable : ((_Private_LocalSymbolTable) this.myInitialSymbolTable).makeCopy();
    }

    @Deprecated
    public final IonBinaryWriter buildLegacy() {
        _Private_IonBinaryWriterBuilder _private_ionbinarywriterbuilderFillLegacyDefaults = fillLegacyDefaults();
        return new _Private_IonBinaryWriterImpl(_private_ionbinarywriterbuilderFillLegacyDefaults, _private_ionbinarywriterbuilderFillLegacyDefaults.buildSystemWriter(new BlockedBuffer.BufferedOutputStream()));
    }

    @Override // com.amazon.ion.system.IonBinaryWriterBuilder, com.amazon.ion.system.IonWriterBuilderBase
    public final _Private_IonBinaryWriterBuilder copy() {
        return new Mutable();
    }

    @Override // com.amazon.ion.system.IonBinaryWriterBuilder
    public SymbolTable getInitialSymbolTable() {
        return this.myInitialSymbolTable;
    }

    public ValueFactory getSymtabValueFactory() {
        return this.mySymtabValueFactory;
    }

    @Override // com.amazon.ion.system.IonBinaryWriterBuilder, com.amazon.ion.system.IonWriterBuilderBase
    public _Private_IonBinaryWriterBuilder immutable() {
        return this;
    }

    @Override // com.amazon.ion.system.IonBinaryWriterBuilder, com.amazon.ion.system.IonWriterBuilderBase
    public _Private_IonBinaryWriterBuilder mutable() {
        return copy();
    }

    public void setAutoFlushEnabled(boolean z2) {
        mutationCheck();
        if (!z2) {
            this.myBinaryWriterBuilder.withAutoFlushDisabled();
        } else {
            this.myBinaryWriterBuilder.withAutoFlushEnabled();
            this.myBinaryWriterBuilder.withLocalSymbolTableAppendEnabled();
        }
    }

    public void setBlockSize(int i2) {
        this.myBinaryWriterBuilder.withUserBlockSize(i2);
        _Private_IonManagedBinaryWriterBuilder _private_ionmanagedbinarywriterbuilder = this.myBinaryWriterBuilder;
        if (i2 < 32768) {
            _private_ionmanagedbinarywriterbuilder.withSymbolsBlockSize(i2);
        }
    }

    @Override // com.amazon.ion.system.IonBinaryWriterBuilder, com.amazon.ion.system.IonWriterBuilderBase
    public void setCatalog(IonCatalog ionCatalog) {
        super.setCatalog(ionCatalog);
        this.myBinaryWriterBuilder.withCatalog(ionCatalog);
    }

    @Override // com.amazon.ion.system.IonBinaryWriterBuilder, com.amazon.ion.system.IonWriterBuilderBase
    public void setImports(SymbolTable... symbolTableArr) {
        super.setImports(symbolTableArr);
        this.myBinaryWriterBuilder.withImports(symbolTableArr);
    }

    @Override // com.amazon.ion.system.IonBinaryWriterBuilder
    public void setInitialSymbolTable(SymbolTable symbolTable) {
        mutationCheck();
        if (symbolTable != null) {
            if (symbolTable.isLocalTable()) {
                for (SymbolTable symbolTable2 : ((_Private_LocalSymbolTable) symbolTable).getImportedTablesNoCopy()) {
                    if (symbolTable2.isSubstitute()) {
                        throw new SubstituteSymbolTableException("Cannot encode with substitute symbol table: " + symbolTable2.getName());
                    }
                }
            } else if (!symbolTable.isSystemTable()) {
                throw new IllegalArgumentException("symtab must be local or system table");
            }
        }
        this.myInitialSymbolTable = symbolTable;
        this.myBinaryWriterBuilder.withInitialSymbolTable(symbolTable);
    }

    @Override // com.amazon.ion.system.IonBinaryWriterBuilder
    public void setIsFloatBinary32Enabled(boolean z2) {
        mutationCheck();
        if (z2) {
            this.myBinaryWriterBuilder.withFloatBinary32Enabled();
        } else {
            this.myBinaryWriterBuilder.withFloatBinary32Disabled();
        }
    }

    @Override // com.amazon.ion.system.IonBinaryWriterBuilder
    public void setLocalSymbolTableAppendEnabled(boolean z2) {
        mutationCheck();
        if (z2) {
            this.myBinaryWriterBuilder.withLocalSymbolTableAppendEnabled();
        } else {
            this.myBinaryWriterBuilder.withLocalSymbolTableAppendDisabled();
        }
    }

    @Override // com.amazon.ion.system.IonBinaryWriterBuilder
    public void setStreamCopyOptimized(boolean z2) {
        super.setStreamCopyOptimized(z2);
        this.myBinaryWriterBuilder.withStreamCopyOptimization(z2);
    }

    public void setSymtabValueFactory(ValueFactory valueFactory) {
        mutationCheck();
        this.mySymtabValueFactory = valueFactory;
    }

    @Override // com.amazon.ion.system.IonBinaryWriterBuilder
    public _Private_IonBinaryWriterBuilder withAutoFlushEnabled(boolean z2) {
        _Private_IonBinaryWriterBuilder _private_ionbinarywriterbuilderMutable = mutable();
        _private_ionbinarywriterbuilderMutable.setAutoFlushEnabled(z2);
        return _private_ionbinarywriterbuilderMutable;
    }

    @Override // com.amazon.ion.system.IonBinaryWriterBuilder
    public _Private_IonBinaryWriterBuilder withBlockSize(int i2) {
        _Private_IonBinaryWriterBuilder _private_ionbinarywriterbuilderMutable = mutable();
        _private_ionbinarywriterbuilderMutable.setBlockSize(i2);
        return _private_ionbinarywriterbuilderMutable;
    }

    @Override // com.amazon.ion.system.IonBinaryWriterBuilder
    public _Private_IonBinaryWriterBuilder withFloatBinary32Disabled() {
        _Private_IonBinaryWriterBuilder _private_ionbinarywriterbuilderMutable = mutable();
        _private_ionbinarywriterbuilderMutable.setIsFloatBinary32Enabled(false);
        return _private_ionbinarywriterbuilderMutable;
    }

    @Override // com.amazon.ion.system.IonBinaryWriterBuilder
    public _Private_IonBinaryWriterBuilder withFloatBinary32Enabled() {
        _Private_IonBinaryWriterBuilder _private_ionbinarywriterbuilderMutable = mutable();
        _private_ionbinarywriterbuilderMutable.setIsFloatBinary32Enabled(true);
        return _private_ionbinarywriterbuilderMutable;
    }

    @Override // com.amazon.ion.system.IonBinaryWriterBuilder
    public _Private_IonBinaryWriterBuilder withInitialSymbolTable(SymbolTable symbolTable) {
        _Private_IonBinaryWriterBuilder _private_ionbinarywriterbuilderMutable = mutable();
        _private_ionbinarywriterbuilderMutable.setInitialSymbolTable(symbolTable);
        return _private_ionbinarywriterbuilderMutable;
    }

    @Override // com.amazon.ion.system.IonBinaryWriterBuilder
    public _Private_IonBinaryWriterBuilder withLocalSymbolTableAppendDisabled() {
        _Private_IonBinaryWriterBuilder _private_ionbinarywriterbuilderMutable = mutable();
        _private_ionbinarywriterbuilderMutable.setLocalSymbolTableAppendEnabled(false);
        return _private_ionbinarywriterbuilderMutable;
    }

    @Override // com.amazon.ion.system.IonBinaryWriterBuilder
    public _Private_IonBinaryWriterBuilder withLocalSymbolTableAppendEnabled() {
        _Private_IonBinaryWriterBuilder _private_ionbinarywriterbuilderMutable = mutable();
        _private_ionbinarywriterbuilderMutable.setLocalSymbolTableAppendEnabled(true);
        return _private_ionbinarywriterbuilderMutable;
    }

    public _Private_IonBinaryWriterBuilder withSymtabValueFactory(ValueFactory valueFactory) {
        _Private_IonBinaryWriterBuilder _private_ionbinarywriterbuilderMutable = mutable();
        _private_ionbinarywriterbuilderMutable.setSymtabValueFactory(valueFactory);
        return _private_ionbinarywriterbuilderMutable;
    }
}
