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

    }
    @Provides
    IPagerPresenter providePagerPresenter(){

    }
    @Provides
    IPagerInteractor providePagerInteractor(){

    }
    @Provides
    IPagerModel providePagerModel(){

    }
}
