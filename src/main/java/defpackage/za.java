package defpackage;

/* loaded from: KPAH_225.jar:za.class */
final class za implements gj {
    private im a;
    private final gz b;

    za(im imVar, gz gzVar) {
        this.a = imVar;
        this.b = gzVar;
    }

    @Override // defpackage.gj
    public final void a() {
        this.b.c--;
        if (this.b.c <= 0) {
            this.a.y.removeElement(this.b);
        }
        boolean z = false;
        int size = this.a.x.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            gz gzVar = (gz) this.a.x.elementAt(i);
            if (gzVar.a == this.b.a) {
                gzVar.c++;
                z = true;
                break;
            }
            i++;
        }
        if (!z) {
            new gz(this.b.a).c = 1;
            this.a.x.addElement(this.b);
        }
        this.a.b(-1);
    }
}
