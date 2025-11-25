package org.me.gcu.akopyan_rudolf_s2432256;

import java.util.HashMap;
import java.util.Map;

public class FlagMapper {

    // Map currency codes
    private static final Map<String, String> currencyToCountryCode = new HashMap<>();
    static {
        // A
        currencyToCountryCode.put("AED", "ae");    // UAE Dirham
        currencyToCountryCode.put("AFN", "af");    // Afghan Afghani
        currencyToCountryCode.put("ALL", "al");    // Albanian Lek
        currencyToCountryCode.put("AMD", "am");    // Armenian Dram
        currencyToCountryCode.put("AOA", "ao");    // Angolan Kwanza
        currencyToCountryCode.put("ARS", "ar");    // Argentine Peso
        currencyToCountryCode.put("AUD", "au");    // Australian Dollar
        currencyToCountryCode.put("AWG", "aw");    // Aruban Florin
        currencyToCountryCode.put("AZN", "az");    // Azerbaijani Manat

        currencyToCountryCode.put("ANG", "cw");    // Netherlands Antillean Guilder → Curaçao flag
        // B
        currencyToCountryCode.put("BAM", "ba");    // Bosnia-Herzegovina Convertible Mark
        currencyToCountryCode.put("BBD", "bb");    // Barbadian Dollar
        currencyToCountryCode.put("BDT", "bd");    // Bangladeshi Taka
        currencyToCountryCode.put("BGN", "bg");    // Bulgarian Lev
        currencyToCountryCode.put("BHD", "bh");    // Bahraini Dinar
        currencyToCountryCode.put("BIF", "bi");    // Burundian Franc
        currencyToCountryCode.put("BMD", "bm");    // Bermudan Dollar
        currencyToCountryCode.put("BND", "bn");    // Brunei Dollar
        currencyToCountryCode.put("BOB", "bo");    // Bolivian Boliviano
        currencyToCountryCode.put("BRL", "br");    // Brazilian Real
        currencyToCountryCode.put("BSD", "bs");    // Bahamian Dollar
        currencyToCountryCode.put("BTN", "bt");    // Bhutanese Ngultrum
        currencyToCountryCode.put("BWP", "bw");    // Botswanan Pula
        currencyToCountryCode.put("BYN", "by");    // NEW Belarusian Ruble
        currencyToCountryCode.put("BYR", "by");    // OLD Belarusian Ruble
        currencyToCountryCode.put("BZD", "bz");    // Belize Dollar

        // C
        currencyToCountryCode.put("CAD", "ca");    // Canadian Dollar
        currencyToCountryCode.put("CDF", "cd");    // Congolese Franc
        currencyToCountryCode.put("CHF", "ch");    // Swiss Franc
        currencyToCountryCode.put("CLP", "cl");    // Chilean Peso
        currencyToCountryCode.put("CNY", "cn");    // Chinese Yuan
        currencyToCountryCode.put("COP", "co");    // Colombian Peso
        currencyToCountryCode.put("CRC", "cr");    // Costa Rican Colón
        currencyToCountryCode.put("CUP", "cu");    // Cuban Peso
        currencyToCountryCode.put("CVE", "cv");    // Cape Verdean Escudo
        currencyToCountryCode.put("CZK", "cz");    // Czech Koruna

        // D
        currencyToCountryCode.put("DJF", "dj");    // Djiboutian Franc
        currencyToCountryCode.put("DKK", "dk");    // Danish Krone
        currencyToCountryCode.put("DOP", "do_flag"); // Dominican Peso (renamed to avoid Java keyword)
        currencyToCountryCode.put("DZD", "dz");    // Algerian Dinar

        // E
        currencyToCountryCode.put("EGP", "eg");    // Egyptian Pound
        currencyToCountryCode.put("ERN", "er");    // Eritrean Nakfa
        currencyToCountryCode.put("ETB", "et");    // Ethiopian Birr
        currencyToCountryCode.put("EUR", "eu");    // Euro
        currencyToCountryCode.put("EEK", "ee");    // Estonian Kroon (obsolete, now uses EUR)
        // F
        currencyToCountryCode.put("FJD", "fj");    // Fijian Dollar
        currencyToCountryCode.put("FKP", "fk");    // Falkland Islands Pound

        // G
        currencyToCountryCode.put("GBP", "gb");    // British Pound Sterling
        currencyToCountryCode.put("GEL", "ge");    // Georgian Lari
        currencyToCountryCode.put("GHS", "gh");    // Ghanaian Cedi
        currencyToCountryCode.put("GIP", "gi");    // Gibraltar Pound
        currencyToCountryCode.put("GMD", "gm");    // Gambian Dalasi
        currencyToCountryCode.put("GNF", "gn");    // Guinean Franc
        currencyToCountryCode.put("GTQ", "gt");    // Guatemalan Quetzal
        currencyToCountryCode.put("GYD", "gy");    // Guyanaese Dollar

        // H
        currencyToCountryCode.put("HKD", "hk");    // Hong Kong Dollar
        currencyToCountryCode.put("HNL", "hn");    // Honduran Lempira
        currencyToCountryCode.put("HRK", "hr");    // Croatian Kuna
        currencyToCountryCode.put("HTG", "ht");    // Haitian Gourde
        currencyToCountryCode.put("HUF", "hu");    // Hungarian Forint

        // I
        currencyToCountryCode.put("IDR", "id");    // Indonesian Rupiah
        currencyToCountryCode.put("ILS", "il");    // Israeli New Shekel
        currencyToCountryCode.put("IQD", "iq");    // Iraqi Dinar
        currencyToCountryCode.put("IRR", "ir");    // Iranian Rial
        currencyToCountryCode.put("ISK", "is");    // Icelandic Króna

        // J
        currencyToCountryCode.put("JMD", "jm");    // Jamaican Dollar
        currencyToCountryCode.put("JOD", "jo");    // Jordanian Dinar
        currencyToCountryCode.put("JPY", "jp");    // Japanese Yen

        // K
        currencyToCountryCode.put("KES", "ke");    // Kenyan Shilling
        currencyToCountryCode.put("KGS", "kg");    // Kyrgystani Som
        currencyToCountryCode.put("KHR", "kh");    // Cambodian Riel
        currencyToCountryCode.put("KMF", "km");    // Comorian Franc
        currencyToCountryCode.put("KPW", "kp");    // North Korean Won
        currencyToCountryCode.put("KRW", "kr");    // South Korean Won
        currencyToCountryCode.put("KWD", "kw");    // Kuwaiti Dinar
        currencyToCountryCode.put("KYD", "ky");    // Cayman Islands Dollar
        currencyToCountryCode.put("KZT", "kz");    // Kazakhstani Tenge

        // L
        currencyToCountryCode.put("LAK", "la");    // Laotian Kip
        currencyToCountryCode.put("LBP", "lb");    // Lebanese Pound
        currencyToCountryCode.put("LKR", "lk");    // Sri Lankan Rupee
        currencyToCountryCode.put("LRD", "lr");    // Liberian Dollar
        currencyToCountryCode.put("LSL", "ls");    // Lesotho Loti
        currencyToCountryCode.put("LYD", "ly");    // Libyan Dinar

        // M
        currencyToCountryCode.put("MAD", "ma");    // Moroccan Dirham
        currencyToCountryCode.put("MDL", "md");    // Moldovan Leu
        currencyToCountryCode.put("MGA", "mg");    // Malagasy Ariary
        currencyToCountryCode.put("MKD", "mk");    // Macedonian Denar
        currencyToCountryCode.put("MMK", "mm");    // Myanma Kyat
        currencyToCountryCode.put("MNT", "mn");    // Mongolian Tugrik
        currencyToCountryCode.put("MOP", "mo");    // Macanese Pataca
        currencyToCountryCode.put("MRU", "mr");    // Mauritanian Ouguiya
        currencyToCountryCode.put("MUR", "mu");    // Mauritian Rupee
        currencyToCountryCode.put("MVR", "mv");    // Maldivian Rufiyaa
        currencyToCountryCode.put("MWK", "mw");    // Malawian Kwacha
        currencyToCountryCode.put("MXN", "mx");    // Mexican Peso
        currencyToCountryCode.put("MYR", "my");    // Malaysian Ringgit
        currencyToCountryCode.put("MZN", "mz");    // Mozambican Metical

        // N
        currencyToCountryCode.put("NAD", "na");    // Namibian Dollar
        currencyToCountryCode.put("NGN", "ng");    // Nigerian Naira
        currencyToCountryCode.put("NIO", "ni");    // Nicaraguan Córdoba
        currencyToCountryCode.put("NOK", "no");    // Norwegian Krone
        currencyToCountryCode.put("NPR", "np");    // Nepalese Rupee
        currencyToCountryCode.put("NZD", "nz");    // New Zealand Dollar

        // O
        currencyToCountryCode.put("OMR", "om");    // Omani Rial

        // P
        currencyToCountryCode.put("PAB", "pa");    // Panamanian Balboa
        currencyToCountryCode.put("PEN", "pe");    // Peruvian Nuevo Sol
        currencyToCountryCode.put("PGK", "pg");    // Papua New Guinean Kina
        currencyToCountryCode.put("PHP", "ph");    // Philippine Peso
        currencyToCountryCode.put("PKR", "pk");    // Pakistani Rupee
        currencyToCountryCode.put("PLN", "pl");    // Polish Zloty
        currencyToCountryCode.put("PYG", "py");    // Paraguayan Guarani

        // Q
        currencyToCountryCode.put("QAR", "qa");    // Qatari Rial

        // R
        currencyToCountryCode.put("RON", "ro");    // Romanian Leu
        currencyToCountryCode.put("RSD", "rs");    // Serbian Dinar
        currencyToCountryCode.put("RUB", "ru");    // Russian Ruble
        currencyToCountryCode.put("RWF", "rw");    // Rwandan Franc

        // S
        currencyToCountryCode.put("SAR", "sa");    // Saudi Riyal
        currencyToCountryCode.put("SBD", "sb");    // Solomon Islands Dollar
        currencyToCountryCode.put("SCR", "sc");    // Seychellois Rupee
        currencyToCountryCode.put("SDG", "sd");    // Sudanese Pound
        currencyToCountryCode.put("SEK", "se");    // Swedish Krona
        currencyToCountryCode.put("SGD", "sg");    // Singapore Dollar
        currencyToCountryCode.put("SHP", "sh");    // Saint Helena Pound
        currencyToCountryCode.put("SLL", "sl");    // Sierra Leonean Leone
        currencyToCountryCode.put("SOS", "so");    // Somali Shilling
        currencyToCountryCode.put("SRD", "sr");    // Surinamese Dollar
        currencyToCountryCode.put("SSP", "ss");    // South Sudanese Pound
        currencyToCountryCode.put("STN", "st");    // São Tomé and Príncipe Dobra
        currencyToCountryCode.put("SYP", "sy");    // Syrian Pound
        currencyToCountryCode.put("SZL", "sz");    // Swazi Lilangeni

        // T
        currencyToCountryCode.put("THB", "th");    // Thai Baht
        currencyToCountryCode.put("TJS", "tj");    // Tajikistani Somoni
        currencyToCountryCode.put("TMT", "tm");    // Turkmenistani Manat
        currencyToCountryCode.put("TND", "tn");    // Tunisian Dinar
        currencyToCountryCode.put("TOP", "to");    // Tongan Pa'anga
        currencyToCountryCode.put("TRY", "tr");    // Turkish Lira
        currencyToCountryCode.put("TTD", "tt");    // Trinidad and Tobago Dollar
        currencyToCountryCode.put("TWD", "tw");    // New Taiwan Dollar
        currencyToCountryCode.put("TZS", "tz");    // Tanzanian Shilling

        // U
        currencyToCountryCode.put("UAH", "ua");    // Ukrainian Hryvnia
        currencyToCountryCode.put("UGX", "ug");    // Ugandan Shilling
        currencyToCountryCode.put("USD", "us");    // US Dollar
        currencyToCountryCode.put("UYU", "uy");    // Uruguayan Peso
        currencyToCountryCode.put("UZS", "uz");    // Uzbekistan Som

        // V
        currencyToCountryCode.put("VES", "ve");    // Venezuelan Bolívar
        currencyToCountryCode.put("VND", "vn");    // Vietnamese Dong
        currencyToCountryCode.put("VUV", "vu");    // Vanuatu Vatu

        // W
        currencyToCountryCode.put("WST", "ws");    // Samoan Tala

        // X
        currencyToCountryCode.put("XAF", "cm");    // CFA Franc BEAC (Cameroon as representative)
        currencyToCountryCode.put("XCD", "ag");    // East Caribbean Dollar (Antigua as representative)
        currencyToCountryCode.put("XOF", "sn");    // CFA Franc BCEAO (Senegal as representative)
        currencyToCountryCode.put("XPF", "pf");    // CFP Franc (French Polynesia)

        // Y
        currencyToCountryCode.put("YER", "ye");    // Yemeni Rial

        // Z
        currencyToCountryCode.put("ZAR", "za");    // South African Rand
        currencyToCountryCode.put("ZMW", "zm");    // Zambian Kwacha
        currencyToCountryCode.put("ZWL", "zw");    // Zimbabwean Dollar

        //exeptions
        currencyToCountryCode.put("INR", "in"); // Indian Rupee (should already be there)
        currencyToCountryCode.put("LTL", "lt");    // Lithuanian Litas (obsolete, now uses EUR)
        currencyToCountryCode.put("LVL", "lv");    // Latvian Lats (obsolete, now uses EUR)
        currencyToCountryCode.put("MRO", "mr");    // Mauritanian Ouguiya (old, now MRU)
        currencyToCountryCode.put("SKK", "sk");    // Slovak Koruna (obsolete, now uses EUR)
        currencyToCountryCode.put("STD", "st");    // São Tomé and Príncipe Dobra (old, now STN)
        currencyToCountryCode.put("SVC", "sv");    // Salvadoran Colón
        currencyToCountryCode.put("VEF", "ve");    // Venezuelan Bolívar Fuerte (old, now VES)
        currencyToCountryCode.put("ZMK", "zm");    // Zambian Kwacha (old, now ZMW)
        currencyToCountryCode.put("ZWD", "zw");    // Zimbabwean Dollar (old, now ZWL)

        //currencies without specific flags ( just created new one ( didn't wanna use logo ) )
        currencyToCountryCode.put("BTC", "btc");         // Bitcoin
        currencyToCountryCode.put("XAG", "flag_generic"); // Silver
        currencyToCountryCode.put("XAU", "flag_generic"); // Gold
    }
    public static int getFlagResourceId(android.content.Context context, String currencyCode) {
        String countryCode = currencyToCountryCode.get(currencyCode);

        if (countryCode != null) {
            int resourceId = context.getResources().getIdentifier(countryCode, "drawable", context.getPackageName());

            if (resourceId != 0) {
                return resourceId;
            }
        }

        return 0; // Return 0 if flag not found
    }
}