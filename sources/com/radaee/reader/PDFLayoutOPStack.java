package com.radaee.reader;

import defpackage.na2;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class PDFLayoutOPStack {
    private Vector<na2> m_stack = new Vector<>();
    private int m_pos = -1;

    public boolean can_redo() {
        return this.m_pos < this.m_stack.size() - 1;
    }

    public boolean can_undo() {
        return this.m_pos >= 0;
    }

    public void push(na2 na2Var) {
        int i = this.m_pos + 1;
        this.m_pos = i;
        this.m_stack.setSize(i);
        this.m_stack.add(this.m_pos, na2Var);
    }

    public na2 redo() {
        if (this.m_pos > this.m_stack.size() - 2) {
            return null;
        }
        int i = this.m_pos + 1;
        this.m_pos = i;
        return this.m_stack.get(i);
    }

    public na2 undo() {
        int i = this.m_pos;
        if (i < 0) {
            return null;
        }
        this.m_pos--;
        return this.m_stack.get(i);
    }
}
