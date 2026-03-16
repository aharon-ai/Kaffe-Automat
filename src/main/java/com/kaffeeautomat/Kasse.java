package com.kaffeeautomat;

//todo Check is it required or not
public class Kasse {
    private final MunzenRechner rechner;
    private final SupabaseClient supabase;

    public Kasse(MunzenRechner rechner, SupabaseClient supabase) {
        this.rechner = rechner;
        this.supabase = supabase;
    }

    public boolean bezahlen(String produkt, double preis, Double barZahlung, Double kartenZahlung) {
        double cash = barZahlung == null ? 0.0 : barZahlung;
        double card = kartenZahlung == null ? 0.0 : kartenZahlung;
        return supabase.saveSale(produkt, preis, cash, card);
    }
}

