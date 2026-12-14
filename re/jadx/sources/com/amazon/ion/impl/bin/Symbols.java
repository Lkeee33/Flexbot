package com.amazon.ion.impl.bin;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.ion.IonException;
import com.amazon.ion.SymbolTable;
import com.amazon.ion.SymbolToken;
import com.amazon.ion.SystemSymbols;
import com.amazon.ion.impl._Private_Utils;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes24.dex */
class Symbols {
    private static SymbolTable SYSTEM_SYMBOL_TABLE;
    private static final List<SymbolToken> SYSTEM_TOKENS;
    private static final Map<String, SymbolToken> SYSTEM_TOKEN_MAP;

    static {
        String str = SystemSymbols.ION;
        int i2 = 1;
        List<SymbolToken> listUnmodifiableList = Collections.unmodifiableList(Arrays.asList(symbol(SystemSymbols.ION, 1), symbol(SystemSymbols.ION_1_0, 2), symbol(SystemSymbols.ION_SYMBOL_TABLE, 3), symbol("name", 4), symbol("version", 5), symbol(SystemSymbols.IMPORTS, 6), symbol(SystemSymbols.SYMBOLS, 7), symbol(SystemSymbols.MAX_ID, 8), symbol(SystemSymbols.ION_SHARED_SYMBOL_TABLE, 9)));
        SYSTEM_TOKENS = listUnmodifiableList;
        HashMap map = new HashMap();
        for (SymbolToken symbolToken : listUnmodifiableList) {
            map.put(symbolToken.getText(), symbolToken);
        }
        SYSTEM_TOKEN_MAP = Collections.unmodifiableMap(map);
        SYSTEM_SYMBOL_TABLE = new AbstractSymbolTable(str, i2) { // from class: com.amazon.ion.impl.bin.Symbols.2
            @Override // com.amazon.ion.SymbolTable
            public SymbolToken find(String str2) {
                return (SymbolToken) Symbols.SYSTEM_TOKEN_MAP.get(str2);
            }

            @Override // com.amazon.ion.SymbolTable
            public String findKnownSymbol(int i3) {
                if (i3 < 1) {
                    throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i3, "SID cannot be less than 1: "));
                }
                if (i3 > 9) {
                    return null;
                }
                return ((SymbolToken) Symbols.SYSTEM_TOKENS.get(i3 - 1)).getText();
            }

            @Override // com.amazon.ion.SymbolTable
            public int getImportedMaxId() {
                return 0;
            }

            @Override // com.amazon.ion.SymbolTable
            public SymbolTable[] getImportedTables() {
                return null;
            }

            @Override // com.amazon.ion.SymbolTable
            public int getMaxId() {
                return 9;
            }

            @Override // com.amazon.ion.SymbolTable
            public SymbolTable getSystemSymbolTable() {
                return this;
            }

            @Override // com.amazon.ion.SymbolTable
            public SymbolToken intern(String str2) {
                SymbolToken symbolToken2 = (SymbolToken) Symbols.SYSTEM_TOKEN_MAP.get(str2);
                if (symbolToken2 != null) {
                    return symbolToken2;
                }
                throw new IonException("Cannot intern new symbol into system symbol table");
            }

            @Override // com.amazon.ion.SymbolTable
            public boolean isLocalTable() {
                return false;
            }

            @Override // com.amazon.ion.SymbolTable
            public boolean isReadOnly() {
                return true;
            }

            @Override // com.amazon.ion.SymbolTable
            public boolean isSharedTable() {
                return true;
            }

            @Override // com.amazon.ion.SymbolTable
            public boolean isSubstitute() {
                return false;
            }

            @Override // com.amazon.ion.SymbolTable
            public boolean isSystemTable() {
                return true;
            }

            @Override // com.amazon.ion.SymbolTable
            public Iterator<String> iterateDeclaredSymbolNames() {
                return Symbols.symbolNameIterator(Symbols.SYSTEM_TOKENS.iterator());
            }
        };
    }

    private Symbols() {
    }

    public static SymbolToken symbol(String str, int i2) {
        str.getClass();
        if (i2 > 0) {
            return _Private_Utils.newSymbolToken(str, i2);
        }
        throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i2, "Symbol value must be positive: "));
    }

    public static Iterator<String> symbolNameIterator(final Iterator<SymbolToken> it) {
        return new Iterator<String>() { // from class: com.amazon.ion.impl.bin.Symbols.1
            @Override // java.util.Iterator
            public boolean hasNext() {
                return it.hasNext();
            }

            @Override // java.util.Iterator
            public String next() {
                return ((SymbolToken) it.next()).getText();
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException();
            }
        };
    }

    public static SymbolToken systemSymbol(int i2) {
        if (i2 < 1 || i2 > 9) {
            throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i2, "No such system SID: "));
        }
        return SYSTEM_TOKENS.get(i2 - 1);
    }

    public static SymbolTable systemSymbolTable() {
        return SYSTEM_SYMBOL_TABLE;
    }

    public static Collection<SymbolToken> systemSymbols() {
        return SYSTEM_TOKENS;
    }

    public static SymbolTable unknownSharedSymbolTable(final String str, final int i2, final int i3) {
        return new AbstractSymbolTable(str, i2) { // from class: com.amazon.ion.impl.bin.Symbols.3
            @Override // com.amazon.ion.SymbolTable
            public SymbolToken find(String str2) {
                return null;
            }

            @Override // com.amazon.ion.SymbolTable
            public String findKnownSymbol(int i4) {
                return null;
            }

            @Override // com.amazon.ion.SymbolTable
            public int getImportedMaxId() {
                return 0;
            }

            @Override // com.amazon.ion.SymbolTable
            public SymbolTable[] getImportedTables() {
                return null;
            }

            @Override // com.amazon.ion.SymbolTable
            public int getMaxId() {
                return i3;
            }

            @Override // com.amazon.ion.SymbolTable
            public SymbolTable getSystemSymbolTable() {
                return Symbols.systemSymbolTable();
            }

            @Override // com.amazon.ion.SymbolTable
            public SymbolToken intern(String str2) {
                throw new UnsupportedOperationException("Cannot intern into substitute unknown shared symbol table: " + str + " version " + i2);
            }

            @Override // com.amazon.ion.SymbolTable
            public boolean isLocalTable() {
                return false;
            }

            @Override // com.amazon.ion.SymbolTable
            public boolean isReadOnly() {
                return true;
            }

            @Override // com.amazon.ion.SymbolTable
            public boolean isSharedTable() {
                return true;
            }

            @Override // com.amazon.ion.SymbolTable
            public boolean isSubstitute() {
                return true;
            }

            @Override // com.amazon.ion.SymbolTable
            public boolean isSystemTable() {
                return false;
            }

            @Override // com.amazon.ion.SymbolTable
            public Iterator<String> iterateDeclaredSymbolNames() {
                return new Iterator<String>() { // from class: com.amazon.ion.impl.bin.Symbols.3.1
                    int id = 1;

                    @Override // java.util.Iterator
                    public boolean hasNext() {
                        return this.id <= i3;
                    }

                    @Override // java.util.Iterator
                    public String next() {
                        if (!hasNext()) {
                            throw new NoSuchElementException();
                        }
                        this.id++;
                        return null;
                    }

                    @Override // java.util.Iterator
                    public void remove() {
                        throw new UnsupportedOperationException();
                    }
                };
            }
        };
    }
}
