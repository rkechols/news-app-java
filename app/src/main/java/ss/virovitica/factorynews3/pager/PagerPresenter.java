package ss.virovitica.factorynews3.pager;

import javax.inject.Inject;
import ss.virovitica.factorynews3.general.Listener;
import ss.virovitica.factorynews3.model.IArticleDatabase;

public class PagerPresenter implements IPagerPresenter, Listener {
    //members
    private final IPagerView mView;
    private final IPagerInteractor mInteractor;
    private final IArticleDatabase mDatabase;

    //constructor
    @Inject
    PagerPresenter(IPagerView view, IPagerInteractor interactor, IArticleDatabase database){
        mView = view;
        mInteractor = interactor;
        mDatabase = database;
    }

    //functions

    //***IPagerPresenter***//

    @Override
    public void getArticles() {
        mInteractor.getArticles(this);
    }

    @Override
    public void showLoadingDialog() {
        mView.showLoadingDialog();
    }

    @Override
    public void hideLoadingDialog() {
        mView.hideLoadingDialog();
    }

    //***Listener***//

    @Override
    public void onSuccess() {
        mView.setArticles(mDatabase.getArticles());
    }

    @Override
    public void onError() {
        mView.showErrorDialog();
    }
}
