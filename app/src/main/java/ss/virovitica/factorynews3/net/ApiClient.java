package ss.virovitica.factorynews3.net;

import org.jetbrains.annotations.NotNull;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import javax.inject.Singleton;
import io.reactivex.Observable;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.http.GET;
import retrofit2.http.Query;
import ss.virovitica.factorynews3.model.ArticlesStorage;

/**
 * singleton class used to handle http communications
 */
@Singleton
public class ApiClient {
    @Inject
    public ApiClient(){}

    //constants
    //private static final String NEWS_URL_STRING = "https://newsapi.org/v1/articles?source=bbc-news&sortBy=top&apiKey=6946d0c07a1c4555a4186bfcade76398";
    private static final String BASE_URL = "https://newsapi.org/";
    private static final String PATH = "v1/articles";
    private static final int TIMEOUT_SECONDS = 10;

    private static final String SOURCE = "source";
    private static final String SORT_BY = "sortBy";
    private static final String API_KEY = "apiKey";

    private static final String SOURCE_VAL = "bbc-news";
    private static final String SORT_BY_VAL = "top";
    private static final String API_KEY_VAL = "6946d0c07a1c4555a4186bfcade76398";

    /**
     * uses retrofit to build a client
     * client settings should be implemented here
     * @return a client used to construct Call objects to be executed
     */
    @NotNull
    private NewsClient buildClient(){
        //set up the logging interceptor
        HttpLoggingInterceptor interceptor = new HttpLoggingInterceptor(); //TODO
        interceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
        //build a client with the interceptor and other settings we want
        OkHttpClient okHttpClient = new OkHttpClient.Builder().addInterceptor(interceptor) //TODO
                .readTimeout(TIMEOUT_SECONDS, TimeUnit.SECONDS).connectTimeout(TIMEOUT_SECONDS, TimeUnit.SECONDS)
                .build();
        //build the retrofit
        Retrofit retrofit = new Retrofit.Builder() //TODO
                .baseUrl(BASE_URL)
                .addCallAdapterFactory(RxJava2CallAdapterFactory.create())
                .client(okHttpClient)
                .addConverterFactory(GsonConverterFactory.create()).build(); //uses Gson to interpret the response
        return retrofit.create(NewsClient.class); //create a custom client
    }

    /**
     * builds a client using retrofit, constructs a call, executes the call, and returns the result body
     * @return the data storage container holding the de-serialized response
     */
    public Observable<ArticlesStorage> getAllArticles(){
        //build a client using retrofit, then get a Call object from it
        return buildClient().getArticlesObservable(SOURCE_VAL, SORT_BY_VAL, API_KEY_VAL);
    }

    /**
     * interface used by Retrofit
     */
    private interface NewsClient {
        @GET(PATH)
        Observable<ArticlesStorage> getArticlesObservable(@Query(SOURCE) String source, @Query(SORT_BY) String sortBy, @Query(API_KEY) String apiKey);
    }
}
