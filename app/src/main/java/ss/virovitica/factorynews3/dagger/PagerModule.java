package ss.virovitica.factorynews3.dagger;

import dagger.Module;
import dagger.Provides;
import ss.virovitica.factorynews3.pager.IPagerInteractor;
import ss.virovitica.factorynews3.pager.IPagerModel;
import ss.virovitica.factorynews3.pager.IPagerPresenter;
import ss.virovitica.factorynews3.pager.IPagerView;

@Module
class PagerModule {
    @Provides
    IPagerView providePagerView(){
        return null; //TODO
    }
    @Provides
    IPagerPresenter providePagerPresenter(){
        return null; //TODO
    }
    @Provides
    IPagerInteractor providePagerInteractor(){
        return null; //TODO
    }
    @Provides
    IPagerModel providePagerModel(){
        return null; //TODO
    }
}
