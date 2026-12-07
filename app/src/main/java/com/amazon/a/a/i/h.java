package com.amazon.a.a.i;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;

/* JADX INFO: compiled from: SimplePrompt.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class h extends b {
    private static final com.amazon.a.a.o.c b = new com.amazon.a.a.o.c("SimplePrompt");
    private static final String e = "OK";
    protected final c c;
    protected final a d;

    /* JADX INFO: compiled from: SimplePrompt.java */
    public enum a {
        LEGACY,
        EXTENDED
    }

    protected abstract void i();

    public h(c cVar) {
        this(cVar, a.LEGACY);
    }

    public h(c cVar, a aVar) {
        com.amazon.a.a.o.a.a.a((Object) cVar, "content");
        this.c = cVar;
        this.d = aVar;
        b.a("created SimplePrompt with mode " + aVar);
    }

    @Override // com.amazon.a.a.i.b
    protected boolean b(Activity activity) {
        return this.c.h();
    }

    @Override // com.amazon.a.a.i.b
    public final Dialog d(Activity activity) {
        if (this.d == a.LEGACY) {
            return e(activity);
        }
        return f(activity);
    }

    private final Dialog e(Activity activity) {
        b.a("Legacy mode dialog, legacy title = " + this.c.e() + ", extended title = " + this.c.f());
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setTitle(this.c.f()).setMessage(this.c.d()).setCancelable(false).setNeutralButton(e, new DialogInterface.OnClickListener() { // from class: com.amazon.a.a.i.h.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int r2) {
                if (h.this.k()) {
                    h.this.i();
                }
            }
        });
        return builder.create();
    }

    private final Dialog f(Activity activity) {
        com.amazon.a.a.o.c cVar = b;
        cVar.a("doCreate() called to create extended dialog");
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setTitle(this.c.f()).setMessage(this.c.d()).setCancelable(false);
        a(builder);
        cVar.a("doCreate() returning");
        return builder.create();
    }

    private void a(AlertDialog.Builder builder) {
        String[] strArrB = this.c.b();
        if (strArrB.length < 1 || strArrB.length > 2) {
            b.b("Unexpected button count: " + strArrB.length);
            return;
        }
        boolean[] zArrA = a(this.c.c());
        int r4 = -1;
        int r6 = 0;
        for (int r5 = 0; r5 < zArrA.length; r5++) {
            if (zArrA[r5]) {
                r6++;
                r4 = r5;
            }
        }
        if (r6 == 1) {
            b.a("single button dialog");
            a(builder, strArrB[r4], r4);
        } else {
            b.a("two button dialog");
            builder.setNegativeButton(strArrB[0], new DialogInterface.OnClickListener() { // from class: com.amazon.a.a.i.h.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int r2) {
                    if (h.this.k()) {
                        h.this.a(0);
                    }
                }
            });
            builder.setPositiveButton(strArrB[1], new DialogInterface.OnClickListener() { // from class: com.amazon.a.a.i.h.3
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int r2) {
                    if (h.this.k()) {
                        h.this.a(1);
                    }
                }
            });
        }
    }

    private void a(AlertDialog.Builder builder, String str, final int r4) {
        builder.setNeutralButton(str, new DialogInterface.OnClickListener() { // from class: com.amazon.a.a.i.h.4
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int r2) {
                if (h.this.k()) {
                    h.this.a(r4);
                }
            }
        });
    }

    private boolean[] a(c.a[] aVarArr) {
        if (aVarArr == null) {
            return null;
        }
        boolean[] zArr = new boolean[aVarArr.length];
        for (int r1 = 0; r1 < aVarArr.length; r1++) {
            boolean zA = a(aVarArr[r1]);
            zArr[r1] = zA;
            if (!zA) {
                b.a("filterActions() filtering item " + r1);
            }
        }
        return zArr;
    }

    @Override // com.amazon.a.a.i.b
    protected void a(d dVar) {
        i();
    }

    protected void a(int r2) {
        b.b("extended doAction from base class called, this should never happen.");
        i();
    }

    protected boolean a(c.a aVar) {
        return aVar == c.a.DEFAULT;
    }
}
