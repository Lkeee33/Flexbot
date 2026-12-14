package org.objectweb.asm;

/* JADX INFO: loaded from: classes21.dex */
public final class CurrentFrame extends Frame {
    @Override // org.objectweb.asm.Frame
    public final void execute(int i2, int i3, Symbol symbol, SymbolTable symbolTable) {
        super.execute(i2, i3, symbol, symbolTable);
        Frame frame = new Frame(null);
        merge(symbolTable, frame, 0);
        this.inputLocals = frame.inputLocals;
        this.inputStack = frame.inputStack;
        this.outputStackStart = (short) 0;
        this.outputLocals = frame.outputLocals;
        this.outputStack = frame.outputStack;
        this.outputStackTop = frame.outputStackTop;
        this.initializationCount = frame.initializationCount;
        this.initializations = frame.initializations;
    }
}
