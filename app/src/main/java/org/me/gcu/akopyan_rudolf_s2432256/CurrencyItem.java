package org.me.gcu.akopyan_rudolf_s2432256;
public class CurrencyItem  {
    private String currencyName;
    private String currencyCode;
    private String exchangeRate;
    private String pubDate;
    private String link;


    public CurrencyItem() {
    }
        public CurrencyItem(String currencyName, String currencyCode, String exchangeRate, String pubDate, String link)
        {
         this.currencyName = currencyName;
         this.currencyCode = currencyCode;
         this.exchangeRate = exchangeRate;
         this.pubDate = pubDate;
         this.link = link;
        }
        public String getCurrencyName() {
        return currencyName;
        }
        public String getCurrencyCode() {
        return  currencyCode;
        }
        public String getExchangeRate() {
        return  exchangeRate;
            }
        public double getEchangeRateAsDouble() {
        try {
            return Double.parseDouble(exchangeRate);
        } catch (NumberFormatException e)
            {
            return 0.0;
            }
        }
        public String getPubDate() {
        return pubDate;
        }
        public String getLink() {
        return link;
        }
        public void setCurrencyName(String currencyName)
        {
            this.currencyName = currencyName;
        }
        public void setCurrencyCode(String currencyCode)
        {
            this.currencyCode = currencyCode;
        }
        public void setExchangeRate(String exchangeRate)
        {
            this.exchangeRate = exchangeRate;
        }
        public void setPubDate(String pubDate)
        {
            this.pubDate = pubDate;
        }
        public void setLink(String link)
        {
            this.link = link;
        }

        @Override
    public String toString() {
        return "GBR/" + currencyCode + ": " + exchangeRate + " - " + currencyName;

        }
    }


