package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:pd.class */
final class pd implements gj {
    private nu a;

    pd(nu nuVar) {
        this.a = nuVar;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        if (nu.R != null) {
            if (nu.R.cl != -1 || nu.R.bc > -1) {
                nu.i(this.a);
            }
        }
    }
}
