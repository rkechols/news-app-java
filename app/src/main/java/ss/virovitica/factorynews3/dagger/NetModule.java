package ss.virovitica.factorynews3.dagger;

import dagger.Module;
import dagger.Provides;
import ss.virovitica.factorynews3.net.ApiClient;

@Module
class NetModule {
    @Provides
    ApiClient provideApiClient(){
        return null; //TODO
    }
}
