package org.me.gcu.akopyan_rudolf_s2432256;

//
// Rudolf Akopyan
// S2432256
// Mobile development_// Mobile Platform Development - Coursework
// Currency Exchange Application
//
// MainActivity.java
// This is the main activity that handles the UI, data fetching, threading,
// and user interactions for the GBP currency exchange application.


//imports
import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.view.View.OnClickListener;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import android.app.AlertDialog;
import android.view.LayoutInflater;
import android.widget.RadioButton;
import android.widget.RadioGroup;

public class MainActivity extends AppCompatActivity implements OnClickListener {

    //UI components
    private RecyclerView currencyRecyclerView;
    private CurrencyAdapter currencyAdapter;
    private EditText searchEditText;
    private Button refreshButton;
    private TextView lastUpdateText;

    //Filter buttons for currency selection
    private Button showAllButton;
    private Button showMainButton;
    private Button showUSDButton;
    private Button showEURButton;
    private Button showJPYButton;

    //Data storage
    private ArrayList<CurrencyItem> currencyList = new ArrayList<>();

    //Threading Components
    private ExecutorService executorService;
    private Handler mainHandler;
    private Runnable autoUpdateRunnable;
    private static final long AUTO_UPDATE_INTERVAL = 3600000; //1 hour in mileseconds

    //Network and data source (website link)
    private String result = "";
    private String urlSource = "https://www.fx-exchange.com/gbp/rss.xml";

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //Threding initialization , thread pool for background tasks
        executorService = Executors.newSingleThreadExecutor();
        mainHandler = new Handler(Looper.getMainLooper());

        // Initialize all UI components
        currencyRecyclerView = findViewById(R.id.currencyRecyclerView);
        searchEditText = findViewById(R.id.searchEditText);
        refreshButton = findViewById(R.id.refreshButton);
        lastUpdateText  = findViewById(R.id.lastUpdateText);
        showAllButton = findViewById(R.id.showAllButton);
        showMainButton = findViewById(R.id.showMainButton);
        showUSDButton = findViewById(R.id.showUSDButton);
        showEURButton = findViewById(R.id.showEURButton);
        showJPYButton = findViewById(R.id.showJPYButton);

        // Setup RecyclerView with LinearLayoutManager for vertical scrolling list
        currencyRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        showAllButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showAllCurrencies();
            }
        });
        showMainButton.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v) {
                showMainCurrencies();
            }
        });
        showUSDButton.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v) {
                filterByCurrency("USD");
            }
        });
        showEURButton.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v) {
                filterByCurrency("EUR");
            }
        });
        showJPYButton.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v) {
                filterByCurrency("JPY");
            }
        });


        currencyAdapter = new CurrencyAdapter(currencyList, new CurrencyAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(CurrencyItem item) {
                showCurrencyConverterDialog(item);
            }
        });
        currencyRecyclerView.setAdapter(currencyAdapter);

        // Setup search functionality
        searchEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (currencyAdapter != null) {
                    currencyAdapter.filter(s.toString());
                }
            }
            @Override
            public void afterTextChanged(Editable s) {}
        });
        // Handle Enter key press on search field: hides keyboard for better UX
        searchEditText.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public boolean onEditorAction(TextView v, int actionId, android.view.KeyEvent event) {
                if (actionId == android.view.inputmethod.EditorInfo.IME_ACTION_SEARCH ||
                        actionId == android.view.inputmethod.EditorInfo.IME_ACTION_DONE ||
                        (event != null && event.getAction() == android.view.KeyEvent.ACTION_DOWN &&
                                event.getKeyCode() == android.view.KeyEvent.KEYCODE_ENTER)) {

                    // Hide keyboard when Enter is pressed
                    android.view.inputmethod.InputMethodManager imm =
                            (android.view.inputmethod.InputMethodManager) getSystemService(android.content.Context.INPUT_METHOD_SERVICE);
                    imm.hideSoftInputFromWindow(searchEditText.getWindowToken(), 0);

                    return true;
                }
                return false;
            }
        });
        // Refresh button click
        refreshButton.setOnClickListener(this);

        //Start initial data fetch
        fetchCurrencyData();

        //setup automatic updates
        setupAutoUpdate();
    }

    private void showCurrencyConverterDialog(final CurrencyItem currency) {
        // Create dialog
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        LayoutInflater inflater = getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.dialog_currency_convertor, null);
        builder.setView(dialogView);

        final AlertDialog dialog = builder.create();
        // Make dialog wider in landscape mode
        if (getResources().getConfiguration().orientation ==
                android.content.res.Configuration.ORIENTATION_LANDSCAPE) {
            dialog.getWindow().setLayout(
                    (int)(getResources().getDisplayMetrics().widthPixels * 0.7),
                    android.view.ViewGroup.LayoutParams.WRAP_CONTENT
            );
        }
        // Get all the views from the dialog
        TextView currencyInfo = dialogView.findViewById(R.id.converterCurrencyInfo);
        TextView exchangeRateText = dialogView.findViewById(R.id.converterExchangeRate);

        final RadioGroup directionGroup = dialogView.findViewById(R.id.conversionDirectionGroup);
        final RadioButton gbpToOtherRadio = dialogView.findViewById(R.id.gbpToOtherRadio);
        final RadioButton otherToGbpRadio = dialogView.findViewById(R.id.otherToGbpRadio);
        final EditText amountInput = dialogView.findViewById(R.id.amountInput);

        Button convertButton = dialogView.findViewById(R.id.convertButton);
        final TextView resultText = dialogView.findViewById(R.id.conversionResult);
        Button closeButton = dialogView.findViewById(R.id.closeButton);

        // Set currency information
        currencyInfo.setText("GBP ↔ " + currency.getCurrencyCode());
        exchangeRateText.setText(String.format("1 GBP = %s %s",
                currency.getExchangeRate(), currency.getCurrencyCode()));

        // Update radio button labels with actual currency code
        gbpToOtherRadio.setText("GBP → " + currency.getCurrencyCode());
        otherToGbpRadio.setText(currency.getCurrencyCode() + " → GBP");

        // Convert button click
        convertButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String amountStr = amountInput.getText().toString().trim();

                if (amountStr.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Please enter an amount", Toast.LENGTH_SHORT).show();
                    return;
                }

                try {
                    double amount = Double.parseDouble(amountStr);
                    double rate = currency.getEchangeRateAsDouble();
                    double result;
                    String resultString;

                    if (gbpToOtherRadio.isChecked()) {
                        // GBP to Other currency
                        result = amount * rate;
                        resultString = String.format("%.2f GBP = %.2f %s",
                                amount, result, currency.getCurrencyCode());
                    } else {
                        // Other currency to GBP
                        result = amount / rate;
                        resultString = String.format("%.2f %s = %.2f GBP",
                                amount, currency.getCurrencyCode(), result);
                    }

                    resultText.setText(resultString);
                    resultText.setVisibility(View.VISIBLE);

                } catch (NumberFormatException e) {
                    Toast.makeText(MainActivity.this, "Invalid amount", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Close button
        closeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });

        dialog.show();
    }
    // Refresh triggered by button click
    // Clears search filter and fetches fresh data
    public void onClick(View aview) {
        if (searchEditText != null) {
            searchEditText.setText("");
        }
        // Show all currencies after refresh
        if (currencyAdapter != null) {
            currencyAdapter.filter("");
        }

        fetchCurrencyData();
    }

    // Threading method initiates background data fetching and handles UI updates safely
    private void fetchCurrencyData() {
        Log.d("MainActivity", "Fetching currency data...");

        executorService.execute(new Runnable() {
            @Override
            public void run() {
                // Download and parse data in background
                final ArrayList<CurrencyItem> fetchedData = downloadAndParseCurrencyData();

                // Post result back to UI thread using Handler (safe for UI updates)
                // This replaces runOnUiThread from starter code
                mainHandler.post(new Runnable() {
                    @Override
                    public void run() {
                        // Safe to update UI here - we're on main thread
                        if (fetchedData != null && !fetchedData.isEmpty()) {
                            currencyList.clear();
                            currencyList.addAll(fetchedData);
                            if(currencyAdapter != null) {
                                currencyAdapter.updateData(currencyList);
                            }
                            // Update timestamp to show when data was last refreshed
                            updateLastUpdateTime();

                            Toast.makeText(MainActivity.this, "Loaded " + currencyList.size() + " currencies", Toast.LENGTH_SHORT).show();
                        } else {
                            Toast.makeText(MainActivity.this, "Failed to load data. Check Internet Connection.", Toast.LENGTH_SHORT).show();
                        }
                    }
                });
            }
        });
    }
    //Setup automatic data updates every hour
    private void setupAutoUpdate() {
        autoUpdateRunnable = new Runnable() {
            @Override
            public void run() {
                Log.d("AutoUpdate", "Running scheduled update");
                fetchCurrencyData();
                mainHandler.postDelayed(this, AUTO_UPDATE_INTERVAL);
            }
        };
        mainHandler.postDelayed(autoUpdateRunnable, AUTO_UPDATE_INTERVAL);
    }
    //Method Downloads XML data from RSS feed and parses it
    private ArrayList<CurrencyItem> downloadAndParseCurrencyData() {
        String result = "";
        URL aurl;
        URLConnection  yc;
        BufferedReader in = null;
        // Setup HTTP connection with timeouts to prevent hanging
     try {
         Log.d("Download", "Connecting to: " + urlSource);
         aurl = new URL(urlSource);
         yc = aurl.openConnection();
         yc.setConnectTimeout(15000);
         yc.setReadTimeout(15000);

         // Read XML data line by line
         in = new BufferedReader(new InputStreamReader(yc.getInputStream()));
         String inputLine;
         while ((inputLine = in.readLine()) != null) {
             result = result + inputLine;
         }
         in.close();

         Log.d("Download" , "Data downloaded! Length: " + result.length());

         // Clean up XML: remove any garbage before <?xml tag
         int i = result.indexOf("<?");
         if (i != -1) {
             result = result.substring(i);
         }

         // Clean up XML: remove any garbage after </rss> tag
         i = result.indexOf("</rss");
         if (i != -1) {
             result = result.substring(0, i + 6);
         }
         // Parse the cleaned XML data
         return parseCurrencyXML(result);
         } catch (IOException e) {
         Log.e("Download", "IOException: " + e.getMessage());
         e.printStackTrace();
         return null; // Return null on failure
        }
    }

   // Parses XML string using PullParser currency code, name, and exchange rate from RSS feed
    private ArrayList<CurrencyItem> parseCurrencyXML(String xmlData) {
        ArrayList<CurrencyItem> currencyList = new ArrayList<>();

        try {
            XmlPullParserFactory factory = XmlPullParserFactory.newInstance();
            factory.setNamespaceAware(true);
            XmlPullParser xpp = factory.newPullParser();
            xpp.setInput(new StringReader(xmlData));

            int eventType = xpp.getEventType();
            String tagName = "";
            String title = "";
            String description = "";
            String link = "";
            String pubDate = "";

            CurrencyItem currentItem = null;

            while (eventType != XmlPullParser.END_DOCUMENT) {
                if (eventType == XmlPullParser.START_TAG) {
                    tagName = xpp.getName();

                    if (tagName.equals("item")) {
                        currentItem = new CurrencyItem();
                    }
                } else if (eventType == XmlPullParser.TEXT) {
                    String text = xpp.getText();

                    if (tagName.equals("title") && currentItem != null) {
                        title = text;
                    } else if (tagName.equals("description") && currentItem != null) {
                        description = text;
                    } else if (tagName.equals("link") && currentItem != null) {
                        link = text;
                    } else if (tagName.equals("pubDate") && currentItem != null) {
                        pubDate = text;
                    }
                } else if (eventType == XmlPullParser.END_TAG) {
                    tagName = xpp.getName();

                    if (tagName.equals("item") && currentItem != null) {
                        //parse title
                        if (title.contains("/")) {
                            String[] parts = title.split("/");
                            if (parts.length == 2) {
                                String secondPart = parts[1];
                                int openParen = secondPart.lastIndexOf("(");
                                int closeParen = secondPart.lastIndexOf(")");

                                if (openParen != -1 && closeParen != -1) {
                                    String currencyName = secondPart.substring(0, openParen).trim();
                                    String currencyCode = secondPart.substring(openParen + 1, closeParen);

                                    currentItem.setCurrencyName(currencyName);
                                    currentItem.setCurrencyCode(currencyCode);
                                }
                            }
                        }
                        if (description.contains("=")) {
                            String[] parts = description.split("=");
                            if (parts.length == 2) {
                                String ratePart = parts[1].trim();
                                String[] rateWords = ratePart.split(" ");
                                if (rateWords.length > 0) {
                                    currentItem.setExchangeRate(rateWords[0].trim());
                                }
                            }
                        }
                        currentItem.setLink(link);
                        currentItem.setPubDate(pubDate);
                        currencyList.add(currentItem);

                        //reset
                        title = "";
                        description = "";
                        link = "";
                        pubDate = "";
                        currentItem = null;
                    }
                }
                eventType = xpp.next();
            }
            Log.d("Parsing", "Seccessfully parsed " + currencyList.size() + " currencies");
        } catch (XmlPullParserException | IOException e) {
            Log.e("Parsing", "Parse error " + e.getMessage());
            e.printStackTrace();
        }
        return currencyList;
    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (autoUpdateRunnable != null && mainHandler != null) {
            mainHandler.removeCallbacks(autoUpdateRunnable);
        }
        if (executorService != null) {
            executorService.shutdown();
        }
    }
    // Display all available currencies (removes any active filters)
    private void showAllCurrencies() {
        searchEditText.setText(""); //clear search
        if (currencyAdapter != null) {
            currencyAdapter.filter("");
        }
        Toast.makeText(this, "Showing all currencies", Toast.LENGTH_SHORT).show();
    }
    private void showMainCurrencies() {
        searchEditText.setText(""); //clear search
        if (currencyAdapter != null) {
            currencyAdapter.filterMainCurrencies();
        }
        Toast.makeText(this, "Showing main currencies: USD, EUR, JPY ", Toast.LENGTH_SHORT).show();
    }
    private void filterByCurrency(String currencyCode) {
        searchEditText.setText(currencyCode); //clear search
        if (currencyAdapter != null) {
            currencyAdapter.filter(currencyCode);
        }
        Toast.makeText(this, "Showing all currencies", Toast.LENGTH_SHORT).show();
    }
    private void updateLastUpdateTime() {
        if(lastUpdateText != null) {
            String currentTime = new java.text.SimpleDateFormat("HH:mm:ss dd/MM/yyyy", java.util.Locale.UK).format(new java.util.Date());  //Local UK time
            lastUpdateText.setText("Last Updated: " + currentTime);
        }
    }
}

