package defpackage;

/* loaded from: KPAH_225.jar:abu.class */
final class abu implements gj {
    private abj a;
    private final String b;
    private final String c;

    abu(abj abjVar, String str, String str2) {
        this.a = abjVar;
        this.b = str;
        this.c = str2;
    }

    @Override // defpackage.gj
    public final void a() {
        if (this.b.equals("-1")) {
            this.a.b(this.c);
        } else {
            acv.a("Game sẽ tự động thoát. Vui lòng đăng nhập lại sau ít phút sau khi nạp.", new abv(this, this.b), new abw(this));
        }
    }
}
